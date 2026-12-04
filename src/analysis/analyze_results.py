import warnings
from pathlib import Path
import matplotlib.pyplot as plt
import numpy as np
import pandas as pd
from scipy.stats import wilcoxon

warnings.filterwarnings("ignore", category=UserWarning)

ROOT_DIR = Path(__file__).resolve().parent.parent.parent
CSV_PATH = ROOT_DIR / "results" / "experiment_results.csv"
OUT_DIR = ROOT_DIR / "results" / "analysis"
FIG_DIR = ROOT_DIR / "paper" / "figures"

CONFIG_ORDER = [
    "B1_cohere",
    "B1_openai",
    "B1_gemini",
    "B2_self_repair_gemini",
    "B3_multisample_gemini_k3",
    "S1_parallel_gemini_openai_cohere",
    "S2_cohere_to_gemini",
    "S2_openai_to_gemini",
    "S3_consensus_gemini_openai_cohere",
]

SHORT_LABELS = {
    "B1_cohere": "B1 (Cohere)",
    "B1_openai": "B1 (OpenAI)",
    "B1_gemini": "B1 (Gemini)",
    "B2_self_repair_gemini": "B2 (Self-Repair)",
    "B3_multisample_gemini_k3": "B3 (Multi-Sample)",
    "S1_parallel_gemini_openai_cohere": "S1 (Parallel-Merge)",
    "S2_cohere_to_gemini": "S2 (Cohere->Gemini)",
    "S2_openai_to_gemini": "S2 (OpenAI->Gemini)",
    "S3_consensus_gemini_openai_cohere": "S3 (Consensus)",
}


def load_and_clean(csv_path: Path) -> pd.DataFrame:
    df = pd.read_csv(csv_path)
    df = df.drop_duplicates(subset=["config", "problem"], keep="last").copy()

    for col in ["compile_ok", "test_pass", "bug_detected"]:
        df[col] = df[col].astype(str).str.lower().map({"true": True, "false": False}).fillna(False)

    for col in ["line_cov", "mutation_score", "input_tokens", "output_tokens", "total_tokens", "llm_calls", "latency_s"]:
        df[col] = pd.to_numeric(df[col], errors="coerce").fillna(0.0)

    df["branch_cov_raw"] = pd.to_numeric(df["branch_cov"], errors="coerce")

    counts = df.groupby("problem")["config"].nunique()
    complete_problems = sorted(counts[counts == len(CONFIG_ORDER)].index.tolist())
    df = df[df["problem"].isin(complete_problems)].copy()

    problems_with_branches = set(df[df["branch_cov_raw"].notna()]["problem"].unique())

    def fix_branch(row):
        if row["problem"] not in problems_with_branches:
            return np.nan
        if not row["test_pass"]:
            return 0.0
        return row["branch_cov_raw"] if pd.notna(row["branch_cov_raw"]) else 0.0

    df["branch_cov_eff"] = df.apply(fix_branch, axis=1)
    return df


def cliffs_delta(x: np.ndarray, y: np.ndarray) -> float:
    n_x, n_y = len(x), len(y)
    more = sum(1 for a in x for b in y if a > b)
    less = sum(1 for a in x for b in y if a < b)
    return (more - less) / (n_x * n_y)


def holm_correction(p_values: list[float]) -> list[float]:
    m = len(p_values)
    indexed = sorted(enumerate(p_values), key=lambda t: t[1])
    adjusted = [0.0] * m
    prev_max = 0.0
    for rank, (orig_idx, p) in enumerate(indexed):
        val = min(1.0, p * (m - rank))
        val = max(val, prev_max)
        prev_max = val
        adjusted[orig_idx] = val
    return adjusted


def compute_summary_table(df: pd.DataFrame) -> pd.DataFrame:
    rows = []
    for cfg in CONFIG_ORDER:
        sub = df[df["config"] == cfg]
        pass_sub = sub[sub["test_pass"]]
        rows.append({
            "config": cfg,
            "label": SHORT_LABELS[cfg],
            "N": len(sub),
            "compile_pct": round(sub["compile_ok"].mean() * 100, 2),
            "pass_pct": round(sub["test_pass"].mean() * 100, 2),
            "line_pct": round(sub["line_cov"].mean(), 2),
            "branch_pct": round(sub["branch_cov_eff"].mean(), 2),
            "mutation_pct": round(sub["mutation_score"].mean(), 2),
            "bug_detect_pct": round(sub["bug_detected"].mean() * 100, 2),
            "mut_on_pass_pct": round(pass_sub["mutation_score"].mean(), 2) if len(pass_sub) > 0 else 0.0,
            "avg_tokens": round(sub["total_tokens"].mean(), 1),
            "median_tokens": round(sub["total_tokens"].median(), 1),
            "avg_latency_s": round(sub["latency_s"].mean(), 2),
        })
    return pd.DataFrame(rows)


def run_statistical_tests(df: pd.DataFrame) -> pd.DataFrame:
    comparisons = [
        ("S1_parallel_gemini_openai_cohere", "B1_gemini"),
        ("S1_parallel_gemini_openai_cohere", "B2_self_repair_gemini"),
        ("S1_parallel_gemini_openai_cohere", "B3_multisample_gemini_k3"),
        ("S2_openai_to_gemini", "B1_openai"),
        ("S2_openai_to_gemini", "B1_gemini"),
        ("S2_openai_to_gemini", "B2_self_repair_gemini"),
        ("S2_cohere_to_gemini", "B1_cohere"),
        ("S2_cohere_to_gemini", "B2_self_repair_gemini"),
        ("S3_consensus_gemini_openai_cohere", "B1_gemini"),
        ("S3_consensus_gemini_openai_cohere", "B3_multisample_gemini_k3"),
    ]

    piv_mut = df.pivot(index="problem", columns="config", values="mutation_score")
    piv_bug = df.pivot(index="problem", columns="config", values="bug_detected").astype(float)
    piv_tok = df.pivot(index="problem", columns="config", values="total_tokens")

    test_rows = []
    for metric_name, piv in [("Mutation Score", piv_mut), ("Bug Detection", piv_bug), ("Total Tokens", piv_tok)]:
        raw_p = []
        temp_rows = []
        for a, b in comparisons:
            xa = piv[a].to_numpy(dtype=float)
            xb = piv[b].to_numpy(dtype=float)
            diff = xa - xb
            wins = int(np.sum(diff > 0))
            ties = int(np.sum(diff == 0))
            losses = int(np.sum(diff < 0))
            if np.all(diff == 0):
                p_val = 1.0
            else:
                _, p_val = wilcoxon(xa, xb, zero_method="wilcox", alternative="two-sided")
            cd = cliffs_delta(xa, xb)
            raw_p.append(float(p_val))
            temp_rows.append({
                "metric": metric_name,
                "strategy_A": SHORT_LABELS[a],
                "baseline_B": SHORT_LABELS[b],
                "mean_A": round(float(np.mean(xa)), 2),
                "mean_B": round(float(np.mean(xb)), 2),
                "diff_A_minus_B": round(float(np.mean(diff)), 2),
                "win_tie_loss": f"{wins}/{ties}/{losses}",
                "p_raw": round(float(p_val), 5),
                "cliffs_delta": round(cd, 3),
            })

        adj_p = holm_correction(raw_p)
        for row, pa in zip(temp_rows, adj_p):
            row["p_holm"] = round(pa, 5)
            row["sig_0.05"] = pa < 0.05
            test_rows.append(row)

    return pd.DataFrame(test_rows)


def generate_latex_table(summary_df: pd.DataFrame, out_path: Path):
    lines = [
        r"\begin{table*}[htbp]",
        r"\centering",
        rf"\caption{{Empirical Evaluation Results Across All Configurations on HumanEval-Java ($N={int(summary_df['N'].iloc[0])}$ Subjects)}}",
        r"\label{tab:results_matrix}",
        r"\begin{tabularx}{\textwidth}{@{}l *{8}{>{\centering\arraybackslash}X}@{}}",
        r"\toprule",
        r"\textbf{Configuration} & \textbf{Compile (\%)} & \textbf{Pass (\%)} & \textbf{Line (\%)} & \textbf{Branch (\%)} & \textbf{Mutation (\%)} & \textbf{Bug Det.\ (\%)} & \textbf{Avg Tokens} & \textbf{Latency (s)} \\",
        r"\midrule",
    ]
    for _, r in summary_df.iterrows():
        lbl_tex = r["label"].replace("->", r"$\rightarrow$")
        lines.append(
            f"{lbl_tex} & "
            f"{r['compile_pct']:.2f} & {r['pass_pct']:.2f} & {r['line_pct']:.2f} & "
            f"{r['branch_pct']:.2f} & {r['mutation_pct']:.2f} & {r['bug_detect_pct']:.2f} & "
            f"{r['avg_tokens']:.0f} & {r['avg_latency_s']:.2f} \\\\"
        )
    lines.extend([r"\bottomrule", r"\end{tabularx}", r"\end{table*}"])
    out_path.write_text("\n".join(lines), encoding="utf-8")


def plot_figures(summary_df: pd.DataFrame, fig_dir: Path):
    fig_dir.mkdir(parents=True, exist_ok=True)
    plt.rcParams.update({"font.size": 9, "font.family": "serif"})

    # --- Figure 2: Grouped Bar Chart (Pass, Mutation, Bug Detection) ---
    fig, ax = plt.subplots(figsize=(9.5, 4.3))
    x = np.arange(len(summary_df))
    w = 0.26

    b1 = ax.bar(x - w, summary_df["pass_pct"], width=w, label="Pass Rate (%)", color="#4C72B0")
    b2 = ax.bar(x, summary_df["mutation_pct"], width=w, label="Mutation Score (%)", color="#55A868")
    b3 = ax.bar(x + w, summary_df["bug_detect_pct"], width=w, label="Bug Detection (%)", color="#C44E52")

    ax.set_ylabel("Percentage (%)")
    ax.set_title(f"Effectiveness Comparison Across Baselines and Multi-LLM Strategies (N={int(summary_df['N'].iloc[0])})")
    ax.set_xticks(x)
    ax.set_xticklabels(summary_df["label"], rotation=22, ha="right")
    ax.set_ylim(0, 112)
    ax.grid(axis="y", linestyle="--", alpha=0.4)
    ax.legend(loc="upper left", ncol=3, frameon=True)

    for bars in [b1, b2, b3]:
        for bar in bars:
            h = bar.get_height()
            ax.annotate(f"{h:.1f}", xy=(bar.get_x() + bar.get_width() / 2, h),
                        xytext=(0, 2), textcoords="offset points", ha="center", va="bottom", fontsize=6.5)

    plt.tight_layout()
    fig.savefig(fig_dir / "fig2_metrics_comparison.pdf", dpi=300)
    fig.savefig(fig_dir / "fig2_metrics_comparison.png", dpi=300)
    plt.close(fig)

    # --- Figure 3: Pareto Frontier (Avg Tokens vs Mutation Score) ---
    fig, ax = plt.subplots(figsize=(7.6, 4.5))
    xs = summary_df["avg_tokens"].to_numpy()
    ys = summary_df["mutation_pct"].to_numpy()
    labels = summary_df["label"].tolist()

    custom_offsets = {
        "B1 (OpenAI)": (6, -12),
        "B1 (Cohere)": (6, 5),
        "B1 (Gemini)": (6, -13),
        "B2 (Self-Repair)": (-45, 8),
        "B3 (Multi-Sample)": (-95, 8),
        "S1 (Parallel-Merge)": (-55, -14),
        "S2 (OpenAI->Gemini)": (-50, -14),
        "S2 (Cohere->Gemini)": (8, 4),
        "S3 (Consensus)": (-55, -15),
    }

    for xv, yv, lbl in zip(xs, ys, labels):
        is_multi = lbl.startswith("S")
        marker = "D" if is_multi else "o"
        color = "#D95F02" if is_multi else "#1B9E77"
        ax.scatter(xv, yv, s=75, marker=marker, color=color, zorder=4)
        dx, dy = custom_offsets.get(lbl, (5, 5))
        ax.annotate(lbl, (xv, yv), xytext=(dx, dy), textcoords="offset points", fontsize=8)

    pts = sorted(zip(xs, ys), key=lambda p: (p[0], -p[1]))
    pareto = []
    max_y = -1.0
    for xv, yv in pts:
        if yv > max_y:
            pareto.append((xv, yv))
            max_y = yv
    if len(pareto) >= 2:
        px, py = zip(*pareto)
        ax.plot(px, py, linestyle="--", color="black", linewidth=1.2, label="Pareto Frontier", zorder=3)

    ax.scatter([], [], marker="o", color="#1B9E77", s=65, label="Single-LLM Baselines (B1-B3)")
    ax.scatter([], [], marker="D", color="#D95F02", s=65, label="Multi-LLM Strategies (S1-S3)")
    ax.set_xlabel("Average Total Tokens per Subject")
    ax.set_ylabel("Mean Mutation Score (%)")
    ax.set_title("Cost-Quality Trade-off and Pareto Frontier")
    ax.grid(True, linestyle="--", alpha=0.4)
    ax.set_xlim(680, 3600)
    ax.set_ylim(0, 108)
    ax.legend(loc="lower right", frameon=True)

    plt.tight_layout()
    fig.savefig(fig_dir / "fig3_pareto_frontier.pdf", dpi=300)
    fig.savefig(fig_dir / "fig3_pareto_frontier.png", dpi=300)
    plt.close(fig)


def find_case_studies(df: pd.DataFrame) -> str:
    piv_pass = df.pivot(index="problem", columns="config", values="test_pass")
    piv_mut = df.pivot(index="problem", columns="config", values="mutation_score")
    piv_bug = df.pivot(index="problem", columns="config", values="bug_detected")

    lines = []
    s1_wins = piv_mut[
        (piv_mut["S1_parallel_gemini_openai_cohere"] > piv_mut["B1_gemini"]) &
        (piv_mut["S1_parallel_gemini_openai_cohere"] > piv_mut["B2_self_repair_gemini"]) &
        (piv_mut["S1_parallel_gemini_openai_cohere"] > piv_mut["B3_multisample_gemini_k3"])
    ]
    lines.append(f"1) Bai S1 thang ca B1, B2, B3 ve Mutation Score ({len(s1_wins)} bai): {list(s1_wins.index)}")

    s2_wins = piv_mut[piv_mut["S2_openai_to_gemini"] > piv_mut["B2_self_repair_gemini"]]
    lines.append(f"2) Bai S2(OpenAI->Gemini) thang B2(Gemini Self-repair) ve Mutation ({len(s2_wins)} bai): {list(s2_wins.index)}")

    bug_wins = piv_bug[
        ((piv_bug["S1_parallel_gemini_openai_cohere"] == True) | (piv_bug["S2_openai_to_gemini"] == True)) &
        (piv_bug["B2_self_repair_gemini"] == False)
    ]
    lines.append(f"3) Bai S1/S2 bat duoc Bug ma B2 bo lot ({len(bug_wins)} bai): {list(bug_wins.index)}")

    s1_fails = piv_pass[(piv_pass["S1_parallel_gemini_openai_cohere"] == False) & (piv_pass["B1_gemini"] == True)]
    lines.append(f"4) Bai S1 bi fail du B1_gemini pass ({len(s1_fails)} bai): {list(s1_fails.index)}")

    s3_rescues = piv_pass[(piv_pass["S3_consensus_gemini_openai_cohere"] == True) & (piv_pass["B1_gemini"] == False)]
    lines.append(f"5) Bai S3 pass trong khi B1_gemini fail ({len(s3_rescues)} bai): {list(s3_rescues.index)}")

    return "\n".join(lines)


def main():
    OUT_DIR.mkdir(parents=True, exist_ok=True)
    df = load_and_clean(CSV_PATH)
    n_probs = df["problem"].nunique()
    print(f"Da nap sach {len(df)} dong du lieu cho N = {n_probs} bai hoan chinh (du 9/9 cau hinh).\n")

    summary_df = compute_summary_table(df)
    summary_df.to_csv(OUT_DIR / "summary_table.csv", index=False)
    print("=== BANG TONG HOP KET QUA (TABLE III) ===")
    print(summary_df.to_string(index=False))

    stats_df = run_statistical_tests(df)
    stats_df.to_csv(OUT_DIR / "wilcoxon_tests.csv", index=False)
    print("\n=== KIEM DINH THONG KE WILCOXON + HOLM-BONFERRONI ===")
    print(stats_df.to_string(index=False))

    generate_latex_table(summary_df, OUT_DIR / "table3_latex.txt")
    plot_figures(summary_df, FIG_DIR)

    cases_txt = find_case_studies(df)
    (OUT_DIR / "case_studies.txt").write_text(cases_txt, encoding="utf-8")
    print("\n=== CAC CASE STUDY NOI BAT ===")
    print(cases_txt)
    print(f"\nDa xuat bieu do tai: {FIG_DIR} va bang LaTeX tai: {OUT_DIR / 'table3_latex.txt'}")


if __name__ == "__main__":
    main()