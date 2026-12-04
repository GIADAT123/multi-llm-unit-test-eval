import shutil
from pathlib import Path
import pandas as pd

ROOT_DIR = Path(__file__).resolve().parent.parent.parent
CSV_PATH = ROOT_DIR / "results" / "experiment_results.csv"
BACKUP_PATH = ROOT_DIR / "results" / "experiment_results_raw_backup.csv"

CONFIG_ORDER = [
    "B1_gemini",
    "B1_openai",
    "B1_cohere",
    "B2_self_repair_gemini",
    "B3_multisample_gemini_k3",
    "S1_parallel_gemini_openai_cohere",
    "S2_openai_to_gemini",
    "S2_cohere_to_gemini",
    "S3_consensus_gemini_openai_cohere",
]


def main():
    if not CSV_PATH.exists():
        raise FileNotFoundError(f"Khong tim thay file: {CSV_PATH}")

    # Luu ban backup goc (chi tao 1 lan de khong ghi de ban goc)
    if not BACKUP_PATH.exists():
        shutil.copy(CSV_PATH, BACKUP_PATH)
        print(f"Da sao luu file goc tai: {BACKUP_PATH.name}")

    df = pd.read_csv(CSV_PATH)
    raw_count = len(df)
    dup_count = int(df.duplicated(subset=["config", "problem"]).sum())

    # 1. Xoa trung lap khach quan (giu ban chay hoan chinh sau cung)
    df = df.drop_duplicates(subset=["config", "problem"], keep="last").copy()

    # 2. Chuan hoa cot branch_cov (dong bo o trong va N/A thanh N/A)
    df["branch_cov"] = df["branch_cov"].apply(
        lambda x: "N/A" if pd.isna(x) or str(x).strip() in ("", "nan", "None") else x
    )

    # 3. Sap xep gom nhom theo problem (A-Z) va dung thu tu 9 cau hinh
    df["config"] = pd.Categorical(df["config"], categories=CONFIG_ORDER, ordered=True)
    df = df.sort_values(by=["problem", "config"], ascending=[True, True]).reset_index(drop=True)
    df["config"] = df["config"].astype(str)

    # Ghi de file sach
    df.to_csv(CSV_PATH, index=False, encoding="utf-8")

    # Bao cao ket qua sau khi lam sach
    counts = df.groupby("problem")["config"].nunique()
    complete = int((counts == len(CONFIG_ORDER)).sum())
    incomplete = counts[counts < len(CONFIG_ORDER)]

    print(f"Tong dong truoc khi loc : {raw_count} (so dong trung lap: {dup_count})")
    print(f"Tong dong sau khi don   : {len(df)}")
    print(f"So bai da du 9/9        : {complete}")
    if len(incomplete) > 0:
        print(f"So bai chua du 9/9 ({len(incomplete)} bai):")
        for pname, cnt in incomplete.items():
            print(f"  - {pname}: {cnt}/9")
    else:
        print("Tat ca cac bai trong CSV deu da du 9/9 cau hinh!")


if __name__ == "__main__":
    main()