import os
import re
import shutil
import subprocess
import time
import xml.etree.ElementTree as ET
from pathlib import Path


def find_mvn() -> str:
    mvn = shutil.which("mvn")
    if not mvn:
        raise RuntimeError("Khong tim thay lenh 'mvn' trong PATH.")
    return mvn


def run_maven_cmd(project_dir: Path, args: list[str], timeout: int = 60) -> tuple[bool, str, float]:
    mvn_bin = find_mvn()
    start = time.time()
    proc = subprocess.Popen(
        [mvn_bin, *args],
        cwd=project_dir,
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
        text=True,
        encoding="utf-8",
        errors="replace",
    )
    try:
        stdout, stderr = proc.communicate(timeout=timeout)
        elapsed = time.time() - start
        output = (stdout or "") + "\n" + (stderr or "")
        return proc.returncode == 0, output, elapsed
    except subprocess.TimeoutExpired:
        if os.name == "nt":
            subprocess.run(["taskkill", "/F", "/T", "/PID", str(proc.pid)], capture_output=True)
        else:
            proc.kill()
        try:
            proc.communicate(timeout=5)
        except Exception:
            pass
        return False, "MAVEN_TIMEOUT", float(timeout)


def normalize_test_code(code: str, problem_name: str) -> str:
    test_class_name = f"{problem_name}Test"
    if not re.search(r"^\s*package\s+humaneval\s*;", code, re.MULTILINE):
        code = "package humaneval;\n\n" + code
    code = re.sub(r"\bpublic\s+class\s+\w+", f"public class {test_class_name}", code, count=1)
    return code


def prepare_sandbox(sandbox_dir: Path, source_file: Path, test_code: str, problem_name: str, is_buggy: bool = False):
    main_pkg = sandbox_dir / "src" / "main" / "java" / "humaneval" / "correct"
    test_pkg = sandbox_dir / "src" / "test" / "java" / "humaneval"

    for d in [sandbox_dir / "src" / "main" / "java", sandbox_dir / "src" / "test" / "java"]:
        if d.exists():
            shutil.rmtree(d, ignore_errors=True)

    main_pkg.mkdir(parents=True, exist_ok=True)
    test_pkg.mkdir(parents=True, exist_ok=True)

    src_text = source_file.read_text(encoding="utf-8")
    if is_buggy:
        src_text = re.sub(r"package\s+humaneval\.buggy\s*;", "package humaneval.correct;", src_text)

    (main_pkg / f"{problem_name}.java").write_text(src_text, encoding="utf-8")
    (test_pkg / f"{problem_name}Test.java").write_text(test_code, encoding="utf-8")


def parse_jacoco_details(xml_path: Path, source_lines: list[str]) -> dict:
    if not xml_path.exists():
        return {"line_cov": 0.0, "branch_cov": None, "uncovered_info": ""}

    root = ET.parse(xml_path).getroot()
    stats = {}
    for counter in root.findall("counter"):
        ctype = counter.attrib["type"]
        missed = int(counter.attrib["missed"])
        covered = int(counter.attrib["covered"])
        total = missed + covered
        stats[ctype] = round((covered / total * 100.0), 2) if total > 0 else None

    missed_details = []
    for sf in root.findall(".//sourcefile"):
        for line in sf.findall("line"):
            nr = int(line.attrib["nr"])
            mi = int(line.attrib.get("mi", 0))
            ci = int(line.attrib.get("ci", 0))
            mb = int(line.attrib.get("mb", 0))
            cb = int(line.attrib.get("cb", 0))
            code_line = source_lines[nr - 1].strip() if 0 < nr <= len(source_lines) else ""

            if re.match(r"^(public\s+)?class\s+\w+", code_line):
                continue

            if ci == 0 and mi > 0:
                missed_details.append(f"Line {nr} uncovered: `{code_line}`")
            elif mb > 0:
                missed_details.append(f"Line {nr} partial branch ({cb}/{mb+cb} covered): `{code_line}`")

    return {
        "line_cov": stats.get("LINE", 0.0) if stats.get("LINE") is not None else 0.0,
        "branch_cov": stats.get("BRANCH"),
        "uncovered_info": "\n".join(missed_details[:10]),
    }


def parse_pit_details(xml_path: Path) -> dict:
    if not xml_path.exists():
        return {"mutation_score": 0.0, "killed": 0, "total": 0, "survived_info": ""}

    root = ET.parse(xml_path).getroot()
    muts = root.findall("mutation")
    total = len(muts)
    killed = sum(1 for m in muts if m.attrib.get("status") in ("KILLED", "TIMED_OUT"))
    score = round((killed / total * 100.0), 2) if total > 0 else 0.0

    survived_list = []
    for m in muts:
        status = m.attrib.get("status")
        if status in ("SURVIVED", "NO_COVERAGE"):
            line_no = m.findtext("lineNumber", "?")
            mutator = m.findtext("mutator", "").split(".")[-1]
            desc = m.findtext("description", "")
            survived_list.append(f"Line {line_no} [{status}] ({mutator}): {desc}")

    return {
        "mutation_score": score,
        "killed": killed,
        "total": total,
        "survived_info": "\n".join(survived_list[:8]),
    }


def extract_maven_error(output: str) -> str:
    lines = [ln for ln in output.splitlines() if "[ERROR]" in ln or "AssertionError" in ln or "Exception" in ln]
    if lines:
        return "\n".join(lines[:20])
    return output[-1000:]


def evaluate_problem(
    sandbox_dir: Path,
    correct_file: Path,
    buggy_file: Path,
    raw_test_code: str,
    problem_name: str,
    run_mutation: bool = True,
    run_buggy_check: bool = True,
) -> dict:
    test_code = normalize_test_code(raw_test_code, problem_name)
    source_lines = correct_file.read_text(encoding="utf-8").splitlines()

    res = {
        "compile_ok": False,
        "test_pass": False,
        "line_cov": 0.0,
        "branch_cov": None,
        "mutation_score": 0.0,
        "bug_detected": False,
        "feedback_msg": "",
        "execution_time": 0.0,
        "normalized_test": test_code,
    }

    print("      [1/3] Running Maven test + JaCoCo...", flush=True)
    prepare_sandbox(sandbox_dir, correct_file, test_code, problem_name, is_buggy=False)
    ok_test, out_test, t_test = run_maven_cmd(sandbox_dir, ["clean", "test"], timeout=60)
    res["execution_time"] += t_test

    if "[ERROR] COMPILATION ERROR" in out_test or "cannot find symbol" in out_test or "COMPILATION ERROR" in out_test:
        res["feedback_msg"] = "COMPILATION ERROR:\n" + extract_maven_error(out_test)
        return res

    res["compile_ok"] = True
    res["test_pass"] = ok_test

    if not ok_test:
        res["feedback_msg"] = "TEST FAILURE ON CORRECT CODE:\n" + extract_maven_error(out_test)
        return res

    jac = parse_jacoco_details(sandbox_dir / "target" / "site" / "jacoco" / "jacoco.xml", source_lines)
    res["line_cov"] = jac["line_cov"]
    res["branch_cov"] = jac["branch_cov"]

    fb_parts = []
    if jac["uncovered_info"]:
        fb_parts.append("UNCOVERED LINES/BRANCHES:\n" + jac["uncovered_info"])

    if run_mutation:
        print("      [2/3] Running PITest mutation...", flush=True)
        ok_pit, _, t_pit = run_maven_cmd(sandbox_dir, ["org.pitest:pitest-maven:mutationCoverage"], timeout=60)
        res["execution_time"] += t_pit
        if ok_pit:
            pit = parse_pit_details(sandbox_dir / "target" / "pit-reports" / "mutations.xml")
            res["mutation_score"] = pit["mutation_score"]
            if pit["survived_info"]:
                fb_parts.append("SURVIVING MUTANTS:\n" + pit["survived_info"])

    res["feedback_msg"] = "\n\n".join(fb_parts)

    if run_buggy_check and buggy_file.exists():
        print("      [3/3] Checking Bug Detection on buggy code...", flush=True)
        prepare_sandbox(sandbox_dir, buggy_file, test_code, problem_name, is_buggy=True)
        ok_buggy, out_buggy, t_bug = run_maven_cmd(sandbox_dir, ["test"], timeout=60)
        res["execution_time"] += t_bug
        buggy_compile_err = "[ERROR] COMPILATION ERROR" in out_buggy
        if not buggy_compile_err and not ok_buggy:
            res["bug_detected"] = True

    return res