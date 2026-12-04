import copy
from pathlib import Path
from src.baselines.single_llm import (
    REPAIR_PROMPT_TEMPLATE,
    is_better_or_equal,
    run_b1_single,
    safe_query,
)
from src.evaluation.llm_client import extract_java_code
from src.evaluation.runner import evaluate_problem


def run_s2_generator_critic(
    generator_model: str,
    critic_model: str,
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
        state = run_b1_single(generator_model, problem_name, correct_file, buggy_file, sandbox_dir)

    source_code = correct_file.read_text(encoding="utf-8")

    for _ in range(max_rounds):
        if state["compile_ok"] and state["test_pass"] and state["mutation_score"] >= 100.0:
            break

        fb = state["last_feedback"] or "Review assertions against the Javadoc specification and add missing edge cases."
        prompt = (
            REPAIR_PROMPT_TEMPLATE
            .replace("{{SOURCE_CODE}}", source_code)
            .replace("{{PROBLEM_NAME}}", problem_name)
            .replace("{{TEST_CODE}}", state["last_test_code"])
            .replace("{{FEEDBACK}}", fb)
        )
        llm_res = safe_query(critic_model, prompt)
        refined_code = extract_java_code(llm_res["text"])
        ev = evaluate_problem(sandbox_dir, correct_file, buggy_file, refined_code, problem_name)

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

    state["config"] = f"S2_{generator_model}_to_{critic_model}"
    return state