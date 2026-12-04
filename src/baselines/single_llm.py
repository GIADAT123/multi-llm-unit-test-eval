import copy
import re
import time
from pathlib import Path
from src.evaluation.llm_client import extract_java_code, query_llm
from src.evaluation.runner import evaluate_problem

FENCE = "`" * 3

GEN_PROMPT_TEMPLATE = (
    "You are an expert Java software testing engineer.\n"
    "Write a complete, compilable JUnit 5 test class for the following Java program in package `humaneval.correct`:\n\n"
    f"{FENCE}java\n{{{{SOURCE_CODE}}}}\n{FENCE}\n\n"
    "Strict Requirements:\n"
    "1. Place the test class in `package humaneval;` and import `humaneval.correct.{{PROBLEM_NAME}};`.\n"
    "2. Name the public test class exactly `{{PROBLEM_NAME}}Test`.\n"
    "3. Use JUnit 5 (`org.junit.jupiter.api.Test`, `static org.junit.jupiter.api.Assertions.*`).\n"
    "4. Cover normal cases, boundary values, edge cases, empty/null inputs (if applicable), and negative numbers based strictly on the specification in the comments.\n"
    f"5. Output ONLY Java code inside one {FENCE}java ... {FENCE} block.\n"
)

REPAIR_PROMPT_TEMPLATE = (
    "You are an expert Java testing engineer.\n"
    "Review and improve the following JUnit 5 test suite for `humaneval.correct.{{PROBLEM_NAME}}` based on the execution feedback.\n\n"
    "Target Source Code:\n"
    f"{FENCE}java\n{{{{SOURCE_CODE}}}}\n{FENCE}\n\n"
    "Current Test Code:\n"
    f"{FENCE}java\n{{{{TEST_CODE}}}}\n{FENCE}\n\n"
    "Execution & Diagnostic Feedback:\n"
    "{{FEEDBACK}}\n\n"
    "Strict Requirements:\n"
    "1. Fix all compilation errors or runtime failures if any.\n"
    "2. Add or strengthen test cases and assertions to cover any uncovered branches and kill surviving mutants.\n"
    "3. Do NOT weaken or falsify assertions just to make a test pass; follow the specification in the comments strictly.\n"
    "4. Keep `package humaneval;` and class name `{{PROBLEM_NAME}}Test`.\n"
    f"5. Output ONLY the complete, updated Java code inside one {FENCE}java ... {FENCE} block.\n"
)


def safe_query(model_name: str, prompt: str, retries: int = 5, **kwargs) -> dict:
    waits = [5, 10, 20, 30, 45]
    for attempt in range(retries + 1):
        try:
            return query_llm(model_name, prompt, **kwargs)
        except Exception as e:
            err_str = str(e)
            if attempt < retries:
                m = re.search(r"Please wait\s+(\d+)\s+seconds", err_str)
                w = int(m.group(1)) + 2 if m else waits[min(attempt, len(waits) - 1)]
                print(f"   [Retry {attempt + 1}/{retries}] Cho {w}s do gioi han API...")
                time.sleep(w)
            else:
                raise e


def is_better_or_equal(new_ev: dict, old_state: dict) -> bool:
    new_score = (int(new_ev["compile_ok"]), int(new_ev["test_pass"]), new_ev["mutation_score"], new_ev["line_cov"])
    old_score = (int(old_state["compile_ok"]), int(old_state["test_pass"]), old_state["mutation_score"], old_state["line_cov"])
    return new_score >= old_score


def run_b1_single(
    model_name: str,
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

    llm_res = safe_query(model_name, prompt)
    test_code = extract_java_code(llm_res["text"])
    ev = evaluate_problem(sandbox_dir, correct_file, buggy_file, test_code, problem_name)

    return {
        "config": f"B1_{model_name}",
        "problem": problem_name,
        "compile_ok": ev["compile_ok"],
        "test_pass": ev["test_pass"],
        "line_cov": ev["line_cov"],
        "branch_cov": ev["branch_cov"],
        "mutation_score": ev["mutation_score"],
        "bug_detected": ev["bug_detected"],
        "regressed": False,
        "input_tokens": llm_res["input_tokens"],
        "output_tokens": llm_res["output_tokens"],
        "total_tokens": llm_res["input_tokens"] + llm_res["output_tokens"],
        "llm_calls": 1,
        "latency_s": round(llm_res["latency_s"] + ev["execution_time"], 2),
        "last_test_code": ev["normalized_test"],
        "last_feedback": ev["feedback_msg"],
    }


def run_b2_self_repair(
    model_name: str,
    problem_name: str,
    correct_file: Path,
    buggy_file: Path,
    sandbox_dir: Path,
    max_rounds: int = 1,
    initial_state: dict | None = None,
) -> dict:
    if initial_state is not None:
        state = copy.deepcopy(initial_state)
    else:
        state = run_b1_single(model_name, problem_name, correct_file, buggy_file, sandbox_dir)

    source_code = correct_file.read_text(encoding="utf-8")

    for _ in range(max_rounds):
        if state["compile_ok"] and state["test_pass"] and state["mutation_score"] >= 100.0:
            break
        if not state["last_feedback"]:
            break

        prompt = (
            REPAIR_PROMPT_TEMPLATE
            .replace("{{SOURCE_CODE}}", source_code)
            .replace("{{PROBLEM_NAME}}", problem_name)
            .replace("{{TEST_CODE}}", state["last_test_code"])
            .replace("{{FEEDBACK}}", state["last_feedback"])
        )
        llm_res = safe_query(model_name, prompt)
        repaired_code = extract_java_code(llm_res["text"])
        ev = evaluate_problem(sandbox_dir, correct_file, buggy_file, repaired_code, problem_name)

        state["input_tokens"] += llm_res["input_tokens"]
        state["output_tokens"] += llm_res["output_tokens"]
        state["total_tokens"] += llm_res["input_tokens"] + llm_res["output_tokens"]
        state["llm_calls"] += 1
        state["latency_s"] = round(state["latency_s"] + llm_res["latency_s"] + ev["execution_time"], 2)

        if is_better_or_equal(ev, state):
            state["compile_ok"] = ev["compile_ok"]
            state["test_pass"] = ev["test_pass"]
            state["line_cov"] = ev["line_cov"]
            state["branch_cov"] = ev["branch_cov"]
            state["mutation_score"] = ev["mutation_score"]
            state["bug_detected"] = ev["bug_detected"]
            state["last_test_code"] = ev["normalized_test"]
            state["last_feedback"] = ev["feedback_msg"]
        else:
            state["regressed"] = True

    state["config"] = f"B2_self_repair_{model_name}"
    return state