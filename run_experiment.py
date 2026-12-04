import argparse
import csv
import json
import random
import time
from pathlib import Path

from src.baselines.single_llm import run_b1_single, run_b2_self_repair
from src.strategies.s1_parallel_merge import merge_and_evaluate, run_b3_multi_sample
from src.strategies.s2_critic import run_s2_generator_critic
from src.strategies.s3_consensus import run_s3_consensus

ROOT_DIR = Path(__file__).resolve().parent
BENCHMARK_DIR = ROOT_DIR / "benchmarks" / "humaneval-java" / "src" / "main" / "java" / "humaneval"
SANDBOX_DIR = ROOT_DIR / "benchmarks" / "sandbox_runner"
RESULTS_CSV = ROOT_DIR / "results" / "experiment_results.csv"
CACHE_DIR = ROOT_DIR / "results" / "cache"
GENERATED_DIR = ROOT_DIR / "results" / "generated_tests"p

FIELDNAMES = [
    "config", "problem", "compile_ok", "test_pass",
    "line_cov", "branch_cov", "mutation_score", "bug_detected",
    "extra_info", "input_tokens", "output_tokens", "total_tokens",
    "llm_calls", "latency_s",
]

EXPECTED_CONFIGS = [
    "B1_gemini", "B1_openai", "B1_cohere",
    "B2_self_repair_gemini", "B3_multisample_gemini_k3",
    "S1_parallel_gemini_openai_cohere",
    "S2_openai_to_gemini", "S2_cohere_to_gemini",
    "S3_consensus_gemini_openai_cohere",
]


def load_done_pairs(csv_path: Path) -> set[tuple[str, str]]:
    done = set()
    if not csv_path.exists():
        return done
    with open(csv_path, "r", encoding="utf-8") as f:
        for row in csv.DictReader(f):
            done.add((row["config"], row["problem"]))
    return done


def save_row(res: dict):
    RESULTS_CSV.parent.mkdir(parents=True, exist_ok=True)
    exists = RESULTS_CSV.exists() and RESULTS_CSV.stat().st_size > 0
    row = {k: res.get(k, "") for k in FIELDNAMES}
    if row["branch_cov"] is None:
        row["branch_cov"] = "N/A"
    with open(RESULTS_CSV, "a", newline="", encoding="utf-8") as f:
        w = csv.DictWriter(f, fieldnames=FIELDNAMES)
        if not exists:
            w.writeheader()
        w.writerow(row)


def save_cache(config: str, problem: str, data: dict):
    CACHE_DIR.mkdir(parents=True, exist_ok=True)
    p = CACHE_DIR / f"{problem}__{config}.json"
    p.write_text(json.dumps(data, ensure_ascii=False, indent=2), encoding="utf-8")


def load_cache(config: str, problem: str) -> dict | None:
    p = CACHE_DIR / f"{problem}__{config}.json"
    if p.exists():
        return json.loads(p.read_text(encoding="utf-8"))
    return None


def save_java_artifact(problem: str, config: str, code: str):
    if not code:
        return
    out_dir = GENERATED_DIR / problem
    out_dir.mkdir(parents=True, exist_ok=True)
    (out_dir / f"{config}.java").write_text(code, encoding="utf-8")


def select_stratified_problems(correct_dir: Path, total_target: int = 30) -> list[Path]:
    all_files = sorted(correct_dir.glob("*.java"))
    if len(all_files) <= total_target:
        return all_files

    base_count = min(30, len(all_files))
    step_base = len(all_files) / base_count
    base_idx = [int(i * step_base) for i in range(base_count)]

    base_set = set(base_idx)
    remaining_idx = [idx for idx in range(len(all_files)) if idx not in base_set]
    random.Random(42).shuffle(remaining_idx)

    ordered_idx = base_idx + remaining_idx
    chosen_idx = sorted(ordered_idx[:total_target])
    return [all_files[idx] for idx in chosen_idx]


def main():
    parser = argparse.ArgumentParser(description="Chay thuc nghiem chinh thuc Multi-LLM Test Generation")
    parser.add_argument("--num-problems", type=int, default=30, help="So luong bai lay mau (mac dinh: 30)")
    args = parser.parse_args()

    correct_dir = BENCHMARK_DIR / "correct"
    buggy_dir = BENCHMARK_DIR / "buggy"

    problems = select_stratified_problems(correct_dir, args.num_problems)
    done_pairs = load_done_pairs(RESULTS_CSV)
    print(f"Tong so bai muc tieu: {len(problems)} | Da hoan thanh truoc do: {len(done_pairs)} luot")

    for idx, c_file in enumerate(problems, 1):
        pname = c_file.stem
        b_file = buggy_dir / f"{pname}.java"

        # Bo qua ngay lap tuc neu bai nay da co du 9/9 cau hinh trong CSV (khong can cache)
        if all((cfg, pname) in done_pairs for cfg in EXPECTED_CONFIGS):
            print(f"[{idx}/{len(problems)}] Bo qua bai da xong du 9/9: {pname}")
            continue

        print(f"\n==================== [{idx}/{len(problems)}] BAI: {pname} ====================")

        try:
            # --- 1. B1: Single-LLM 1-shot cho 3 model ---
            b1_states = {}
            for m in ["gemini", "openai", "cohere"]:
                cfg = f"B1_{m}"
                cached = load_cache(cfg, pname)
                if (cfg, pname) in done_pairs and cached:
                    print(f"-> [Bo qua da xong] {cfg}")
                    b1_states[m] = cached
                else:
                    print(f"-> Chay {cfg}...")
                    res = run_b1_single(m, pname, c_file, b_file, SANDBOX_DIR)
                    res["extra_info"] = "single_shot"
                    save_row(res)
                    save_cache(cfg, pname, res)
                    save_java_artifact(pname, cfg, res.get("last_test_code", ""))
                    b1_states[m] = res
                    print(f"   Pass={res['test_pass']}, Branch={res['branch_cov']}, Mut={res['mutation_score']}%, Bug={res['bug_detected']}, Tok={res['total_tokens']}")
                    time.sleep(2)

            # --- 2. B2: Single-LLM Self-repair (Gemini) ---
            cfg_b2 = "B2_self_repair_gemini"
            if (cfg_b2, pname) in done_pairs:
                print(f"-> [Bo qua da xong] {cfg_b2}")
            else:
                print(f"-> Chay {cfg_b2}...")
                r_b2 = run_b2_self_repair("gemini", pname, c_file, b_file, SANDBOX_DIR, max_rounds=1, initial_state=b1_states["gemini"])
                r_b2["extra_info"] = f"regressed={r_b2['regressed']}"
                save_row(r_b2)
                save_java_artifact(pname, cfg_b2, r_b2.get("last_test_code", ""))
                print(f"   Pass={r_b2['test_pass']}, Mut={r_b2['mutation_score']}%, Bug={r_b2['bug_detected']}, Tok={r_b2['total_tokens']}")
                time.sleep(2)

            # --- 3. B3: Homogeneous Multi-sample (Gemini k=3) ---
            cfg_b3 = "B3_multisample_gemini_k3"
            if (cfg_b3, pname) in done_pairs:
                print(f"-> [Bo qua da xong] {cfg_b3}")
            else:
                print(f"-> Chay {cfg_b3}...")
                r_b3 = run_b3_multi_sample("gemini", 3, pname, c_file, b_file, SANDBOX_DIR, temperature=0.7)
                r_b3["extra_info"] = f"merged_tests={r_b3.get('merged_tests', 0)}"
                save_row(r_b3)
                print(f"   Pass={r_b3['test_pass']}, Mut={r_b3['mutation_score']}%, Bug={r_b3['bug_detected']}, Tok={r_b3['total_tokens']}")
                time.sleep(2)

            # --- 4. S1: Parallel-Merge ---
            cfg_s1 = "S1_parallel_gemini_openai_cohere"
            if (cfg_s1, pname) in done_pairs:
                print(f"-> [Bo qua da xong] {cfg_s1}")
            else:
                print(f"-> Chay {cfg_s1} (gop tu B1)...")
                candidates = [(m, b1_states[m]["last_test_code"]) for m in ["gemini", "openai", "cohere"]]
                ev_s1 = merge_and_evaluate(candidates, pname, c_file, b_file, SANDBOX_DIR)
                in_tok = sum(b1_states[m]["input_tokens"] for m in ["gemini", "openai", "cohere"])
                out_tok = sum(b1_states[m]["output_tokens"] for m in ["gemini", "openai", "cohere"])
                lat_s1 = sum(b1_states[m]["latency_s"] for m in ["gemini", "openai", "cohere"]) + ev_s1["execution_time"]
                r_s1 = {
                    "config": cfg_s1,
                    "problem": pname,
                    "compile_ok": ev_s1["compile_ok"],
                    "test_pass": ev_s1["test_pass"],
                    "line_cov": ev_s1["line_cov"],
                    "branch_cov": ev_s1["branch_cov"],
                    "mutation_score": ev_s1["mutation_score"],
                    "bug_detected": ev_s1["bug_detected"],
                    "extra_info": f"merged_tests={ev_s1.get('merged_tests_count', 0)}",
                    "input_tokens": in_tok,
                    "output_tokens": out_tok,
                    "total_tokens": in_tok + out_tok,
                    "llm_calls": 3,
                    "latency_s": round(lat_s1, 2),
                }
                save_row(r_s1)
                if "normalized_test" in ev_s1:
                    save_java_artifact(pname, cfg_s1, ev_s1["normalized_test"])
                print(f"   Pass={r_s1['test_pass']}, Mut={r_s1['mutation_score']}%, Bug={r_s1['bug_detected']}, Tests={ev_s1.get('merged_tests_count', 0)}, Tok={r_s1['total_tokens']}")

            # --- 5. S2: Generator-Critic/Repair ---
            for gen_m, crit_m in [("openai", "gemini"), ("cohere", "gemini")]:
                cfg_s2 = f"S2_{gen_m}_to_{crit_m}"
                if (cfg_s2, pname) in done_pairs:
                    print(f"-> [Bo qua da xong] {cfg_s2}")
                else:
                    print(f"-> Chay {cfg_s2}...")
                    r_s2 = run_s2_generator_critic(gen_m, crit_m, pname, c_file, b_file, SANDBOX_DIR, max_rounds=1, initial_state=b1_states[gen_m])
                    r_s2["extra_info"] = f"regressed={r_s2['regressed']}"
                    save_row(r_s2)
                    save_java_artifact(pname, cfg_s2, r_s2.get("last_test_code", ""))
                    print(f"   Pass={r_s2['test_pass']}, Mut={r_s2['mutation_score']}%, Bug={r_s2['bug_detected']}, Tok={r_s2['total_tokens']}")
                    time.sleep(2)

            # --- 6. S3: Consensus-Selection ---
            cfg_s3 = "S3_consensus_gemini_openai_cohere"
            if (cfg_s3, pname) in done_pairs:
                print(f"-> [Bo qua da xong] {cfg_s3}")
            else:
                print(f"-> Chay {cfg_s3}...")
                r_s3 = run_s3_consensus("gemini", ["gemini", "openai", "cohere"], pname, c_file, b_file, SANDBOX_DIR, min_votes=2)
                r_s3["extra_info"] = f"agreed={r_s3['consensus_accepted']}/{r_s3['consensus_accepted']+r_s3['disputed']}"
                save_row(r_s3)
                print(f"   Pass={r_s3['test_pass']}, Mut={r_s3['mutation_score']}%, Bug={r_s3['bug_detected']}, {r_s3['extra_info']}, Tok={r_s3['total_tokens']}")
                time.sleep(2)

        except Exception as e:
            print(f"   [CANH BAO] Dung tam tai bai {pname} do loi: {e}")
            print("   -> Ban co the chay lai `python run_experiment.py` bat cu luc nao de chay tiep (Resume)!")

    print(f"\nHOAN TAT! Toan bo du lieu da luu tai: {RESULTS_CSV}")


if __name__ == "__main__":
    main()