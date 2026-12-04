import re
import xml.etree.ElementTree as ET
from pathlib import Path

from src.baselines.single_llm import GEN_PROMPT_TEMPLATE, safe_query
from src.evaluation.llm_client import extract_java_code, query_llm
from src.evaluation.runner import (
    evaluate_problem,
    prepare_sandbox,
    run_maven_cmd,
)


def extract_imports(java_code: str) -> set[str]:
    imports = set()
    for line in java_code.splitlines():
        s = line.strip()
        if s.startswith("import ") and s.endswith(";"):
            imports.add(s)
    return imports


def extract_test_methods(java_code: str) -> list[str]:
    """Tach tung ham @Test doc lap bang cach dem cap ngoac nhon {...}."""
    methods = []
    # Tim tat ca vi tri bat dau bang @Test
    for match in re.finditer(r"@(?:org\.junit\.(?:jupiter\.api\.)?)?Test\b[^\n]*", java_code):
        start = match.start()
        brace_open = java_code.find("{", match.end())
        if brace_open == -1:
            continue

        depth = 0
        in_str = False
        in_char = False
        escape = False
        end = -1

        for i in range(brace_open, len(java_code)):
            ch = java_code[i]
            if escape:
                escape = False
                continue
            if ch == "\\":
                escape = True
                continue
            if ch == '"' and not in_char:
                in_str = not in_str
                continue
            if ch == "'" and not in_str:
                in_char = not in_char
                continue
            if not in_str and not in_char:
                if ch == "{":
                    depth += 1
                elif ch == "}":
                    depth -= 1
                    if depth == 0:
                        end = i + 1
                        break

        if end != -1:
            methods.append(java_code[start:end].strip())
    return methods


def rename_test_method(method_code: str, new_name: str) -> str:
    """Doi ten ham test de tranh trung ten khi gop tu nhieu model."""
    return re.sub(
        r"(\bvoid\s+)\w+(\s*\()",
        rf"\g<1>{new_name}\g<2>",
        method_code,
        count=1,
    )


def normalize_body_for_dedup(method_code: str) -> str:
    """Chuan hoa than ham (bo ten ham & khoang trang) de loai trung lap."""
    body_start = method_code.find("{")
    if body_start == -1:
        return re.sub(r"\s+", "", method_code)
    return re.sub(r"\s+", "", method_code[body_start:])


def build_merged_class(problem_name: str, imports: set[str], named_methods: list[tuple[str, str]]) -> str:
    default_imports = {
        f"import humaneval.correct.{problem_name};",
        "import org.junit.jupiter.api.Test;",
        "import static org.junit.jupiter.api.Assertions.*;",
    }
    all_imports = sorted(default_imports | imports)
    import_block = "\n".join(all_imports)

    body_blocks = []
    for _, m_code in named_methods:
        indented = "\n".join("    " + ln for ln in m_code.splitlines())
        body_blocks.append(indented)

    joined_methods = "\n\n".join(body_blocks)
    return (
        "package humaneval;\n\n"
        f"{import_block}\n\n"
        f"public class {problem_name}Test {{\n"
        f"{joined_methods}\n"
        "}\n"
    )


def get_failing_method_names(surefire_xml: Path) -> set[str]:
    failing = set()
    if not surefire_xml.exists():
        return failing
    root = ET.parse(surefire_xml).getroot()
    for tc in root.findall("testcase"):
        if tc.find("failure") is not None or tc.find("error") is not None:
            name = tc.attrib.get("name", "")
            # JUnit 5 thuong ghi ten dang test_0() -> cat bo ()
            failing.add(name.split("(")[0].strip())
    return failing


def merge_and_evaluate(
    candidate_codes: list[tuple[str, str]],
    problem_name: str,
    correct_file: Path,
    buggy_file: Path,
    sandbox_dir: Path,
) -> dict:
    """
    Gop cac @Test hop le tu danh sach (tag, raw_java_code):
    1) Loc tung file nao compile duoc (hoac gop tat ca neu tat ca compile).
    2) Tach & loai trung tung @Test method.
    3) Chay Maven Surefire -> neu co ham fail le te thi loai rieng ham fail do.
    4) Do JaCoCo, PITest va Bug Detection tren tap test da hop nhat.
    """
    valid_imports: set[str] = set()
    seen_bodies: set[str] = set()
    named_methods: list[tuple[str, str]] = []

    # Kiem tra compile tung ung vien truoc de tranh 1 file loi cu phap lam hong ca nhom
    for tag, code in candidate_codes:
        ev_single = evaluate_problem(
            sandbox_dir, correct_file, buggy_file, code, problem_name,
            run_mutation=False, run_buggy_check=False,
        )
        if not ev_single["compile_ok"]:
            continue

        norm_code = ev_single["normalized_test"]
        valid_imports |= extract_imports(norm_code)
        methods = extract_test_methods(norm_code)

        for i, m in enumerate(methods):
            sig_body = normalize_body_for_dedup(m)
            if sig_body in seen_bodies:
                continue
            seen_bodies.add(sig_body)
            new_name = f"test_{tag}_{i}"
            named_methods.append((new_name, rename_test_method(m, new_name)))

    if not named_methods:
        return {
            "compile_ok": False, "test_pass": False,
            "line_cov": 0.0, "branch_cov": None,
            "mutation_score": 0.0, "bug_detected": False,
            "execution_time": 0.0, "merged_tests_count": 0,
        }

    merged_code = build_merged_class(problem_name, valid_imports, named_methods)

    # Chay thu de loc rieng cac @Test method bi fail (neu co)
    prepare_sandbox(sandbox_dir, correct_file, merged_code, problem_name, is_buggy=False)
    ok_test, _, t_filter = run_maven_cmd(sandbox_dir, ["clean", "test"])

    if not ok_test:
        surefire_xml = sandbox_dir / "target" / "surefire-reports" / f"TEST-humaneval.{problem_name}Test.xml"
        failing_names = get_failing_method_names(surefire_xml)
        if failing_names:
            named_methods = [(n, m) for (n, m) in named_methods if n not in failing_names]

    if not named_methods:
        return {
            "compile_ok": True, "test_pass": False,
            "line_cov": 0.0, "branch_cov": None,
            "mutation_score": 0.0, "bug_detected": False,
            "execution_time": t_filter, "merged_tests_count": 0,
        }

    final_code = build_merged_class(problem_name, valid_imports, named_methods)
    ev_final = evaluate_problem(sandbox_dir, correct_file, buggy_file, final_code, problem_name)
    ev_final["execution_time"] += t_filter
    ev_final["merged_tests_count"] = len(named_methods)
    return ev_final


def run_s1_parallel_merge(
    models: list[str],
    problem_name: str,
    correct_file: Path,
    buggy_file: Path,
    sandbox_dir: Path,
) -> dict:
    source_code = correct_file.read_text(encoding="utf-8")
    prompt = (
        GEN_PROMPT_TEMPLATE
        .replace("{{SOURCE_CODE}}", source_code)
        .replace("{{PROBLEM_NAME}}", problem_name)
    )

    candidates = []
    in_tok = out_tok = 0
    llm_lat = 0.0

    for m in models:
        res = safe_query(m, prompt)
        candidates.append((m, extract_java_code(res["text"])))
        in_tok += res["input_tokens"]
        out_tok += res["output_tokens"]
        llm_lat += res["latency_s"]

    ev = merge_and_evaluate(candidates, problem_name, correct_file, buggy_file, sandbox_dir)

    return {
        "config": "S1_parallel_" + "_".join(models),
        "problem": problem_name,
        "compile_ok": ev["compile_ok"],
        "test_pass": ev["test_pass"],
        "line_cov": ev["line_cov"],
        "branch_cov": ev["branch_cov"],
        "mutation_score": ev["mutation_score"],
        "bug_detected": ev["bug_detected"],
        "merged_tests": ev.get("merged_tests_count", 0),
        "input_tokens": in_tok,
        "output_tokens": out_tok,
        "total_tokens": in_tok + out_tok,
        "llm_calls": len(models),
        "latency_s": round(llm_lat + ev["execution_time"], 2),
    }


def run_b3_multi_sample(
    model_name: str,
    k_samples: int,
    problem_name: str,
    correct_file: Path,
    buggy_file: Path,
    sandbox_dir: Path,
    temperature: float = 0.7,
) -> dict:
    source_code = correct_file.read_text(encoding="utf-8")
    prompt = (
        GEN_PROMPT_TEMPLATE
        .replace("{{SOURCE_CODE}}", source_code)
        .replace("{{PROBLEM_NAME}}", problem_name)
    )

    candidates = []
    in_tok = out_tok = 0
    llm_lat = 0.0

    for idx in range(k_samples):
        # Dung seed va temperature khac nhau de tao k mau da dang tu cung 1 model
        res = safe_query(model_name, prompt, temperature=temperature, seed=42 + idx)
        candidates.append((f"{model_name}{idx+1}", extract_java_code(res["text"])))
        in_tok += res["input_tokens"]
        out_tok += res["output_tokens"]
        llm_lat += res["latency_s"]

    ev = merge_and_evaluate(candidates, problem_name, correct_file, buggy_file, sandbox_dir)

    return {
        "config": f"B3_multisample_{model_name}_k{k_samples}",
        "problem": problem_name,
        "compile_ok": ev["compile_ok"],
        "test_pass": ev["test_pass"],
        "line_cov": ev["line_cov"],
        "branch_cov": ev["branch_cov"],
        "mutation_score": ev["mutation_score"],
        "bug_detected": ev["bug_detected"],
        "merged_tests": ev.get("merged_tests_count", 0),
        "input_tokens": in_tok,
        "output_tokens": out_tok,
        "total_tokens": in_tok + out_tok,
        "llm_calls": k_samples,
        "latency_s": round(llm_lat + ev["execution_time"], 2),
    }