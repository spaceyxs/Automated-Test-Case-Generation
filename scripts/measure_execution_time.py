# AI Use: ChatGPT assisted with execution time
# measurement script implementation.

import csv
import subprocess
import statistics
import xml.etree.ElementTree as ET
from pathlib import Path
import argparse

parser = argparse.ArgumentParser()
parser.add_argument("phase", choices=["baseline", "improved"])
args = parser.parse_args()

REPETITIONS = 5

SUITES = {
    "quadratic-combinatorial":
        ["combinatorial.QuadraticCombinatorialTest"],

    "date-combinatorial":
        ["combinatorial.DateCombinatorialTest"],

    "quadratic-category-partition":
        ["categorypartition.QuadraticCategoryPartitionTest"],

    "date-category-partition":
        ["categorypartition.DateCategoryPartitionTest"],

    "quadratic-metamorphic":
        ["metamorphic.QuadraticMetamorphicTest"],

    "date-metamorphic":
        ["metamorphic.DateMetamorphicTest"],

    "quadratic-combined": [
        "combinatorial.QuadraticCombinatorialTest",
        "categorypartition.QuadraticCategoryPartitionTest",
        "metamorphic.QuadraticMetamorphicTest"
    ],

    "date-combined": [
        "combinatorial.DateCombinatorialTest",
        "categorypartition.DateCategoryPartitionTest",
        "metamorphic.DateMetamorphicTest"
    ],

    "combined": []
}

RESULTS = Path("build/test-results/test")
OUTPUT = Path("measurements") / args.phase / "timing"
OUTPUT.mkdir(parents=True, exist_ok=True)


def run_tests(test_classes):
    command = [
        "./gradlew", "test",
        "-PtimingOnly",
        "--rerun-tasks",
        "--no-configuration-cache",
        "--console=plain"
    ]

    for test_class in test_classes:
        command.extend(["--tests", test_class])

    subprocess.run(command, check=True)

    total_time = 0.0
    test_count = 0

    xml_files = list(RESULTS.glob("TEST-*.xml"))

    if not xml_files:
        raise RuntimeError("No JUnit XML reports found.")

    for xml_file in xml_files:
        root = ET.parse(xml_file).getroot()

        total_time += float(root.attrib["time"])
        test_count += int(root.attrib["tests"])

    if test_count == 0:
        raise RuntimeError("No tests executed.")

    return total_time * 1000, test_count


with open(OUTPUT / "raw_times.csv", "w", newline="") as raw_file, \
     open(OUTPUT / "summary.csv", "w", newline="") as summary_file:

    raw_writer = csv.writer(raw_file)
    summary_writer = csv.writer(summary_file)

    raw_writer.writerow([
        "suite", "run", "time_ms", "junit_tests"
    ])

    summary_writer.writerow([
        "suite", "repetitions", "mean_ms",
        "std_dev_ms", "min_ms", "max_ms"
    ])

    for suite, test_classes in SUITES.items():
        times = []

        for run in range(1, REPETITIONS + 1):
            print(f"\nRunning {suite}: {run}/{REPETITIONS}")

            duration, test_count = run_tests(test_classes)
            times.append(duration)

            raw_writer.writerow([
                suite, run, duration, test_count
            ])
            raw_file.flush()

        summary_writer.writerow([
            suite,
            REPETITIONS,
            statistics.mean(times),
            statistics.stdev(times),
            min(times),
            max(times)
        ])
        summary_file.flush()

        print(f"Mean: {statistics.mean(times):.3f} ms")
        print(f"Std dev: {statistics.stdev(times):.3f} ms")

print(f"\nResults saved to {OUTPUT}")