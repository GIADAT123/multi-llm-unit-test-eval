
# Improving Automated Unit Test Generation and Test Quality via Multi-LLM Collaboration

Official replication package and empirical evaluation framework for our research paper in **SE113 – Software Verification** at the **University of Information Technology (UIT), VNU-HCM**.

* **Paper Title:** Improving Automated Unit Test Generation and Test Quality via Multi-LLM Collaboration
* **Target Conferences Reference:** ISSTA, ICST, APSEC
* **Preprint / PDF:** Available under [`paper/SE113_R11_Group5_Research_Paper.pdf`](paper/SE113_R11_Group5_Research_Paper.pdf)

---

## Authors & Acknowledgments

* **Corresponding Author & Instructor:** Truc Nguyen (`trucntt@uit.edu.vn`)
* **Student Researchers (Group 5 - UIT):**
  * Gia-Dat P. Nguyen (`23520259@gm.uit.edu.vn`)
  * Nhat-Hao Duong (`23520445@gm.uit.edu.vn`)
  * Quang-Minh Nguyen (`23520942@gm.uit.edu.vn`)
  * Vinh Tran (`23521797@gm.uit.edu.vn`)

> *This research was supported by The VNUHCM-University of Information Technology's Scientific Research Support Fund.*

---

## Empirical Benchmark & Models

This framework performs **1,467 paired evaluations** across all **163 subjects** of the **HumanEval-Java** benchmark (evaluating both `correct` implementations for coverage/mutation and `buggy` implementations for real defect detection).

### Evaluated Model Families

1. **Google Gemini Flash-Lite** (`gemini-flash-lite-latest` via Google AI Studio)
2. **Cohere Command R** (`command-r-08-2024` via Cohere API v2)
3. **OpenAI Fast** (`openai-fast` via Pollinations Text API)

### Evaluated Configurations (9 Total)

* **Single-LLM Baselines:**
  * `B1`: Single-LLM one-shot generation (`B1_gemini`, `B1_openai`, `B1_cohere`)
  * `B2`: Single-LLM + iterative self-repair (`B2_self_repair_gemini` with regression guard)
  * `B3`: Homogeneous multi-sample merge (`B3_multisample_gemini_k3`, $k=3$ samples, $T=0.7$)
* **Heterogeneous Multi-LLM Strategies:**
  * `S1` (**Parallel-Merge**): Method-level merging across all 3 distinct models with Maven Surefire failure pruning and body deduplication.
  * `S2` (**Generator–Critic/Repair**): Asymmetric cross-model repair (`S2_openai_to_gemini` and `S2_cohere_to_gemini`) guided by compiler, JaCoCo, and PITest feedback.
  * `S3` (**Consensus-Selection**): Specification-guided prefix generation with independent 3-model oracle voting requiring $\ge 2/3$ agreement.

---

## Repository Structure

```text
multi-llm-unit-test-eval/
├── benchmarks/
│   └── sandbox_runner/
│       └── pom.xml             # Isolated Maven sandbox (JUnit 5/4, JaCoCo 0.8.12, PITest 1.17.1)
├── configs/
│   └── experiment_config.json  # Frozen hyperparameter manifests, timeouts, and model metadata
├── paper/
│   ├── SE113_R11_Group5_Research_Paper.pdf  # Final compiled 7-page IEEE research paper
│   └── figures/                # Publication-ready vector figures (fig2 & fig3)
├── prompts/                    # Frozen prompt templates for generation, repair, and consensus
│   ├── b1_generation.txt
│   ├── b2_s2_repair.txt
│   ├── s3_prefix.txt
│   └── s3_oracle.txt
├── results/
│   ├── experiment_results.csv  # Clean raw dataset: 1,467 evaluations (163 problems x 9 configs)
│   ├── analysis/               # Wilcoxon tests, Holm corrections, summary tables, case studies
│   └── generated_tests/        # Concrete generated JUnit 5 test suites per problem and configuration
├── src/
│   ├── analysis/
│   │   ├── clean_csv.py        # Deduplication, sorting, and CSV cleaning pipeline
│   │   └── analyze_results.py  # Statistical engine (Wilcoxon, Cliff's delta, Pareto plots)
│   ├── baselines/
│   │   └── single_llm.py       # Implementation of B1 (1-shot) and B2 (Self-repair)
│   ├── evaluation/
│   │   ├── llm_client.py       # API client with token accounting, latency, and retry backoff
│   │   └── runner.py           # Isolated Maven execution sandbox (JaCoCo, PITest, Buggy check)
│   └── strategies/
│       ├── s1_parallel_merge.py # Implementation of S1 (Parallel-Merge) and B3 (Multi-sample)
│       ├── s2_critic.py        # Implementation of S2 (Generator-Critic)
│       └── s3_consensus.py     # Implementation of S3 (Consensus-Selection)
├── run_experiment.py           # Main orchestrator (supports stratified sampling and auto-resume)
├── requirements.txt
├── .env.example
└── README.md
```

---

## Step-by-Step Setup Guide (Before Running Experiments)

Follow these prerequisites carefully before executing test runs:

### 1. Environment Requirements

Ensure your machine has the following tools installed and added to `PATH`:

* **Python `3.10+`** (tested on `3.12.10`)
* **Java JDK `21`** (Eclipse Temurin LTS recommended)
  * Verify by running: `javac -version` and `java -version`
* **Apache Maven `3.8+`** (tested on `3.10.2`)
  * Verify by running: `mvn -version`
* **Git**

### 2. Install Python Dependencies

In your terminal, navigate to the project root and install the required libraries:

```bash
pip install -r requirements.txt
```

### 3. Clone the Benchmark Repository

The orchestrator reads focal Java methods and fault-injected counterparts directly from `HumanEval-Java`. Clone it into the `benchmarks/` directory:

```bash
git clone https://github.com/ASSERT-KTH/human-eval-java.git benchmarks/humaneval-java
```

### 4. Configure API Keys

Copy `.env.example` to create your own `.env` file in the root directory:

```bash
cp .env.example .env
```

Open `.env` and fill in your free-tier keys:

```env
GEMINI_API_KEY=AIzaSy...
COHERE_API_KEY=...
```

*(Note: OpenAI Fast runs via Pollinations and does not require an additional API key).*

---

## How to Run Experiments & Analysis

### A. Testing the Pipeline (Small Pilot Run)

To verify that your Maven sandbox, compilers, and LLM APIs work end-to-end, you can run a small pilot on 3 or 5 subjects.

> **Important Note on Re-running:**By default, `run_experiment.py` checks `results/experiment_results.csv` and **automatically skips any subject that already has all 9 configurations completed**.Because this repository already contains our complete 163-subject dataset, if you want to perform a **fresh test run**, either:
>
> 1. Temporarily rename our file: `mv results/experiment_results.csv results/experiment_results_original.csv`
> 2. Or let the script generate a fresh file.

To run a small test of 5 subjects:

```bash
python run_experiment.py --num-problems 5
```

### B. Reproducing the Full 163-Subject Experiment

To execute all 163 subjects (1,467 evaluations across 9 configurations):

```bash
python run_experiment.py --num-problems 163
```

* **Auto-Resume:** If interrupted (e.g., rate limits or network timeout), simply re-run the same command. The script will resume exactly where it stopped without repeating completed tasks.

### C. Data Cleaning & Integrity Check

To deduplicate raw logs, group rows by subject in A–Z order, and verify that all 163 subjects have complete 9/9 records:

```bash
python src/analysis/clean_csv.py
```

### D. Generating Statistical Reports, LaTeX Tables, and Plots

To compute the metrics table, execute paired Wilcoxon signed-rank tests with Holm–Bonferroni corrections and Cliff's $\delta$, find illustrative case studies, and generate publication-quality Pareto and bar plots:

```bash
python src/analysis/analyze_results.py
```

Outputs will be stored in:

* `results/analysis/summary_table.csv` & `results/analysis/table3_latex.txt`
* `results/analysis/wilcoxon_tests.csv`
* `results/analysis/case_studies.txt`
* `paper/figures/fig2_metrics_comparison.pdf` & `.png`
* `paper/figures/fig3_pareto_frontier.pdf` & `.png`

---

## Summary of Key Empirical Findings

1. **Trade-off and Pareto Dominance (Outcome B):** Under matched compute budgets, single-model iterative self-repair (**B2: 90.36% mutation**, 92.02% bug detection, 1,986 tokens) and multi-sampling (**B3: 91.68% mutation**, 95.71% bug detection, 3,211 tokens) achieve the highest overall averages and form the global Pareto frontier.
2. **Asymmetric Rescues via S2:** Pairing a weaker generator with a strong critic yields massive improvements ($p_{\text{holm}} < 0.0001$), boosting Cohere by **$+51.69$ pp** and OpenAI by **$+37.83$ pp** in mutation score.
3. **Complementary Fault Detection:** Multi-LLM collaboration breaks single-model blind spots, detecting real bugs missed by single-LLM self-repair on **10 subjects** and outperforming all single-model baselines in mutation score on **7 tasks**.
