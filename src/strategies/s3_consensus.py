import json
import re
from collections import Counter
from pathlib import Path

from src.baselines.single_llm import safe_query
from src.evaluation.runner import evaluate_problem

FENCE = "`" * 3

PREFIX_PROMPT_TEMPLATE = (
    "You are an expert Java software testing engineer.\n"
    "Given the Java class `humaneval.correct.{{PROBLEM_NAME}}` below, generate 8 diverse test input call expressions (Test Prefixes ONLY, NO assertions).\n"
    "Cover normal inputs, boundary values, zero/empty/negative cases, and tricky edge cases based on the specification.\n\n"
    f"{FENCE}java\n{{{{SOURCE_CODE}}}}\n{FENCE}\n\n"
    "Output ONLY a valid JSON array of Java method-call strings (each must be a valid Java expression calling `{{PROBLEM_NAME}}.<method>(...)`).\n"
    f"Example format:\n{FENCE}json\n[\n  \"{{PROBLEM_NAME}}.add(2, 3)\",\n  \"{{PROBLEM_NAME}}.add(-1, 1)\"\n]\n{FENCE}\n"
)

ORACLE_PROMPT_TEMPLATE = (
    "You are an expert Java verification engineer acting as an independent oracle.\n"
    "Read the specification and code of `humaneval.correct.{{PROBLEM_NAME}}` carefully, then predict the EXACT expected return value for each test call expression.\n\n"
    "Target Program:\n"
    f"{FENCE}java\n{{{{SOURCE_CODE}}}}\n{FENCE}\n\n"
    "Test Call Expressions:\n"
    "{{PREFIXES_JSON}}\n\n"
    "Rules:\n"
    "1. Return ONLY a JSON array of strings with the EXACT SAME length and order as the input list.\n"
    "2. Each item must be a valid Java literal or expression representing the expected output (e.g., \"5\", \"true\", \"\\\"hello\\\"\", \"Arrays.asList(1, 2)\", \"new int[]{1, 2}\", \"0.5\"), or \"EXCEPTION\" if an exception should be thrown.\n"
    "3. Output ONLY the JSON array inside a single code block.\n"
)


def extract_json_array(text: str) -> list[str]:
    cleaned = text.strip()
    m = re.search(r"```(?:json)?\s*(\[.*?\])\s*```", cleaned, re.DOTALL)
    if m:
        cleaned = m.group(1)
    else:
        m2 = re.search(r"(\[.*\])", cleaned, re.DOTALL)
        if m2:
            cleaned = m2.group(1)
    data = json.loads(cleaned)
    return [str(x).strip() for x in data]


def detect_return_type(source_code: str) -> str:
    m = re.search(r"public\s+static\s+([\w<>\[\],\s\?]+?)\s+\w+\s*\(", source_code)
    if m:
        return m.group(1).strip()
    return "Object"


def normalize_oracle_val(val: str) -> str:
    return re.sub(r"\s+", "", val.strip())


def build_consensus_test_class(
    problem_name: str,
    return_type: str,
    accepted_pairs: list[tuple[str, str]],
) -> str:
    imports = [
        f"import humaneval.correct.{problem_name};",
        "import java.util.*;",
        "import org.junit.jupiter.api.Test;",
        "import static org.junit.jupiter.api.Assertions.*;",
    ]
    methods = []
    for i, (call_expr, expected_expr) in enumerate(accepted_pairs):
        # Dam bao co tien to package hoac class
        if not call_expr.startswith(problem_name) and not call_expr.startswith("humaneval."):
            call_expr = f"{problem_name}.{call_expr}"

        if expected_expr.upper() == "EXCEPTION":
            stmt = f"assertThrows(Exception.class, () -> {call_expr});"
        elif return_type in ("double", "Double", "float", "Float"):
            stmt = f"assertEquals({expected_expr}, {call_expr}, 1e-6);"
        elif return_type.endswith("[]"):
            stmt = f"assertArrayEquals({expected_expr}, {call_expr});"
        else:
            stmt = f"assertEquals({expected_expr}, {call_expr});"

        methods.append(
            f"    @Test\n"
            f"    void test_consensus_{i}() {{\n"
            f"        {stmt}\n"
            f"    }}"
        )

    return (
        "package humaneval;\n\n"
        + "\n".join(imports) + "\n\n"
        + f"public class {problem_name}Test {{\n"
        + "\n\n".join(methods) + "\n"
        + "}\n"
    )


def run_s3_consensus(
    prefix_model: str,
    oracle_models: list[str],
    problem_name: str,
    correct_file: Path,
    buggy_file: Path,
    sandbox_dir: Path,
    min_votes: int = 2,
) -> dict:
    source_code = correct_file.read_text(encoding="utf-8")
    return_type = detect_return_type(source_code)

    in_tok = out_tok = 0
    llm_lat = 0.0
    calls = 0

    # Buoc 1: Sinh tap Test Prefixes
    p_prompt = (
        PREFIX_PROMPT_TEMPLATE
        .replace("{{SOURCE_CODE}}", source_code)
        .replace("{{PROBLEM_NAME}}", problem_name)
    )
    res_p = safe_query(prefix_model, p_prompt)
    in_tok += res_p["input_tokens"]
    out_tok += res_p["output_tokens"]
    llm_lat += res_p["latency_s"]
    calls += 1

    try:
        prefixes = extract_json_array(res_p["text"])
    except Exception:
        prefixes = []

    if not prefixes:
        return {
            "config": "S3_consensus_" + "_".join(oracle_models),
            "problem": problem_name,
            "compile_ok": False, "test_pass": False,
            "line_cov": 0.0, "branch_cov": None,
            "mutation_score": 0.0, "bug_detected": False,
            "consensus_accepted": 0, "disputed": 0, "consensus_rate": 0.0,
            "input_tokens": in_tok, "output_tokens": out_tok,
            "total_tokens": in_tok + out_tok, "llm_calls": calls,
            "latency_s": round(llm_lat, 2),
        }

    # Buoc 2: Cac model doc lap de xuat Oracle cho tung Prefix
    prefixes_json = json.dumps(prefixes, indent=2)
    o_prompt = (
        ORACLE_PROMPT_TEMPLATE
        .replace("{{SOURCE_CODE}}", source_code)
        .replace("{{PROBLEM_NAME}}", problem_name)
        .replace("{{PREFIXES_JSON}}", prefixes_json)
    )

    model_predictions: list[list[str]] = []
    for m in oracle_models:
        res_o = safe_query(m, o_prompt)
        in_tok += res_o["input_tokens"]
        out_tok += res_o["output_tokens"]
        llm_lat += res_o["latency_s"]
        calls += 1
        try:
            preds = extract_json_array(res_o["text"])
        except Exception:
            preds = []
        model_predictions.append(preds)

    # Buoc 3: Dong thuan (Consensus >= min_votes)
    accepted_pairs = []
    disputed_count = 0

    for idx, call_expr in enumerate(prefixes):
        votes = []
        raw_map = {}
        for preds in model_predictions:
            if idx < len(preds):
                raw_v = preds[idx]
                norm_v = normalize_oracle_val(raw_v)
                votes.append(norm_v)
                raw_map.setdefault(norm_v, raw_v)

        if not votes:
            disputed_count += 1
            continue

        top_norm, top_count = Counter(votes).most_common(1)[0]
        if top_count >= min_votes:
            accepted_pairs.append((call_expr, raw_map[top_norm]))
        else:
            disputed_count += 1

    consensus_rate = round(len(accepted_pairs) / len(prefixes) * 100.0, 2) if prefixes else 0.0

    if not accepted_pairs:
        return {
            "config": "S3_consensus_" + "_".join(oracle_models),
            "problem": problem_name,
            "compile_ok": False, "test_pass": False,
            "line_cov": 0.0, "branch_cov": None,
            "mutation_score": 0.0, "bug_detected": False,
            "consensus_accepted": 0, "disputed": disputed_count, "consensus_rate": consensus_rate,
            "input_tokens": in_tok, "output_tokens": out_tok,
            "total_tokens": in_tok + out_tok, "llm_calls": calls,
            "latency_s": round(llm_lat, 2),
        }

    test_code = build_consensus_test_class(problem_name, return_type, accepted_pairs)
    ev = evaluate_problem(sandbox_dir, correct_file, buggy_file, test_code, problem_name)

    return {
        "config": "S3_consensus_" + "_".join(oracle_models),
        "problem": problem_name,
        "compile_ok": ev["compile_ok"],
        "test_pass": ev["test_pass"],
        "line_cov": ev["line_cov"],
        "branch_cov": ev["branch_cov"],
        "mutation_score": ev["mutation_score"],
        "bug_detected": ev["bug_detected"],
        "consensus_accepted": len(accepted_pairs),
        "disputed": disputed_count,
        "consensus_rate": consensus_rate,
        "input_tokens": in_tok,
        "output_tokens": out_tok,
        "total_tokens": in_tok + out_tok,
        "llm_calls": calls,
        "latency_s": round(llm_lat + ev["execution_time"], 2),
    }