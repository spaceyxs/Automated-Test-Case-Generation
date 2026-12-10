# Baseline Measurements

<!-- AI Use: ChatGPT assisted with execution commands and text revision -->

This directory contains the experimental measurements collected before the test suite improvements.

## 1. Version and Checkpoints

| Version | Git Commit |
|---|---|
| Original baseline checkpoint | `57bf5d2` |
| Baseline with SUT-only coverage configuration | `f06ebcd` |

The original test suites are preserved on the `baseline` branch.

The SUT-only coverage configuration was added without modifying the baseline test suites.

## 2. Experimental Results

Branch coverage values refer to the corresponding system under test and exclude the generator package.

Execution counts represent total SUT calls, including repeated inputs and calls resulting in expected exceptions.

Coverage and mutation score percentages are reported as displayed by the measurement tools.

### Table 1. Quadratic Equation Solver — Baseline

| Technique | SUT Executions | Branch Coverage (%) | Mutation Score (%) | Killed Mutants |
|---|---:|---:|---:|---:|
| Combinatorial | 76 | 71 | 36 | 15/42 |
| Category-Partition | 10 | 71 | 69 | 29/42 |
| Metamorphic | 48 | 50 | 74 | 31/42 |
| Combined | 134 | 71 | 88 | 37/42 |

### Table 2. Date Format Converter — Baseline

| Technique | SUT Executions | Branch Coverage (%) | Mutation Score (%) | Killed Mutants |
|---|---:|---:|---:|---:|
| Combinatorial | 673 | 100 | 67 | 2/3 |
| Category-Partition | 22 | 100 | 67 | 2/3 |
| Metamorphic | 32 | 50 | 67 | 2/3 |
| Combined | 727 | 100 | 67 | 2/3 |

### Table 3. Baseline Execution Time Statistics

| Test Configuration | Runs | Mean (ms) | Std. Dev. (ms) | Min (ms) | Max (ms) |
|---|---:|---:|---:|---:|---:|
| Quadratic Combinatorial | 5 | 109.40 | 7.64 | 101 | 118 |
| Quadratic Category-Partition | 5 | 53.20 | 2.39 | 50 | 56 |
| Quadratic Metamorphic | 5 | 38.20 | 1.79 | 36 | 40 |
| Date Combinatorial | 5 | 544.80 | 47.52 | 515 | 629 |
| Date Category-Partition | 5 | 99.20 | 4.44 | 95 | 106 |
| Date Metamorphic | 5 | 53.80 | 3.70 | 51 | 60 |
| Quadratic Combined | 5 | 119.80 | 3.11 | 117 | 125 |
| Date Combined | 5 | 579.60 | 26.48 | 541 | 610 |
| All Combined | 5 | 644.00 | 22.95 | 610 | 665 |

Each of the nine configurations was executed five times, resulting in 45 individual timing measurements.

Timing statistics are rounded to two decimal places for readability. The original precision is preserved in the CSV files.

Combined execution times were measured independently rather than calculated by adding the individual mean execution times.

### Table 4. Overall Combined Baseline Results

| Metric | Result |
|---|---:|
| Total SUT executions | 861 |
| Covered branches | 14/18 |
| Branch coverage reported by JaCoCo (%) | 77 |
| Total generated mutants | 45 |
| Killed mutants | 39 |
| Mutation score (%) | 87 |
| Mean execution time (ms) | 644.00 |
| Sample standard deviation (ms) | 22.95 |
| Timing repetitions | 5 |

## 3. Directory Contents

| Directory / File | Description |
|---|---|
| [jacoco/](jacoco/) | Full coverage reports including the SUTs and generator package |
| [jacoco-sut-only/](jacoco-sut-only/) | Coverage reports restricted to the SUT packages |
| [pit/](pit/) | PIT mutation testing reports |
| [counts/raw_counts.txt](counts/raw_counts.txt) | Recorded SUT execution counts |
| [counts/](counts/) | JUnit XML results and recorded test output |
| [timing/raw_times.csv](timing/raw_times.csv) | All 45 individual execution time measurements |
| [timing/summary.csv](timing/summary.csv) | Mean, sample standard deviation, minimum, and maximum execution times |

## 4. Coverage and Mutation Testing Reports

The `jacoco`, `jacoco-sut-only`, and `pit` directories contain the following measurement configurations:

```text
combined/
quadratic-combinatorial/
quadratic-category-partition/
quadratic-metamorphic/
date-combinatorial/
date-category-partition/
date-metamorphic/
```

### Combined Coverage Reports

- [Full Coverage HTML Report](jacoco/combined/html/index.html)
- [Full Coverage CSV Report](jacoco/combined/jacocoTestReport.csv)
- [Full Coverage XML Report](jacoco/combined/jacocoTestReport.xml)
- [SUT-only Coverage HTML Report](jacoco-sut-only/combined/html/index.html)
- [SUT-only Coverage CSV Report](jacoco-sut-only/combined/jacocoTestReport.csv)
- [SUT-only Coverage XML Report](jacoco-sut-only/combined/jacocoTestReport.xml)

### Combined Mutation Testing Reports

- [PIT HTML Report](pit/combined/index.html)
- [PIT CSV Report](pit/combined/mutations.csv)
- [PIT XML Report](pit/combined/mutations.xml)

## 5. Reproducing Baseline Measurements

Run the following commands from the repository root in a separate working copy.

### Select the Baseline Version

```bash
git switch baseline
```

### Build the Project

```bash
./gradlew clean build --no-configuration-cache
```

### Combined Full Coverage

```bash
./gradlew clean test jacocoTestReport \
  --rerun-tasks --no-configuration-cache
```

### Combined SUT-only Coverage

```bash
./gradlew clean test jacocoTestReport \
  -PsutOnly --rerun-tasks --no-configuration-cache
```

### Combined Mutation Testing

```bash
./gradlew pitest \
  --rerun-tasks --no-configuration-cache
```

### Test Execution Counts

```bash
COUNT_CASES=1 ./gradlew test \
  -PtimingOnly --rerun-tasks --no-configuration-cache
```

Extract the recorded execution counts:

```bash
grep -H -E "SEED_COUNT|FOLLOW_UP_COUNT|SKIPPED_COUNT|CASE_COUNT" \
  build/test-results/test/TEST-*.xml
```

### Execution Time Measurements

```bash
python3 scripts/measure_execution_time.py baseline
```

For individual test suite measurements, use the class-specific commands provided in the main project README.

Save each generated report before running another measurement configuration.

Do not overwrite the original experimental data when reproducing the measurements.

## 6. Related Documentation

- [Main Project README](../../README.md)
- [Raw Data Documentation](../README.md)
- [Intermediate Measurements](../intermediate/README.md)
- [Final Measurements](../final/README.md)

The complete measurement documentation is available on the final submission branch.