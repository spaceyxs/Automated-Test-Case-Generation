# Final Measurements

<!-- AI Use: ChatGPT assisted with execution commands and text revision -->

This directory contains the experimental measurements collected after the test suite improvements.

## 1. Version and Checkpoint

| Version | Git Commit |
|---|---|
| Final measurement checkpoint (tag final-v2) | `28c4e9f` |

The improved test suites and collected experimental measurements are available on the `main` branch.

The same measurement methodology and tool configurations are used for baseline and final experiments.

## 2. Experimental Results

Branch coverage values refer to the corresponding system under test and exclude the generator package.

Execution counts represent total SUT calls, including repeated inputs and calls resulting in expected exceptions.

Coverage and mutation score percentages are reported as displayed by the measurement tools.

### Table 1. Quadratic Equation Solver — Final

| Technique | SUT Executions | Branch Coverage (%) | Mutation Score (%) | Killed Mutants |
|---|---:|---:|---:|---:|
| Combinatorial | 74 | 100 | 98 | 41/42 |
| Category-Partition | 10 | 100 | 98 | 41/42 |
| Metamorphic | 56 | 100 | 93 | 39/42 |
| Combined | 140 | 100 | 98 | 41/42 |

### Table 2. Date Format Converter — Final

| Technique | SUT Executions | Branch Coverage (%) | Mutation Score (%) | Killed Mutants |
|---|---:|---:|---:|---:|
| Combinatorial | 1119 | 100 | 100 | 3/3 |
| Category-Partition | 22 | 100 | 100 | 3/3 |
| Metamorphic | 44 | 100 | 100 | 3/3 |
| Combined | 1185 | 100 | 100 | 3/3 |

### Table 3. Final Execution Time Statistics

| Test Configuration | Runs | Mean (ms) | Std. Dev. (ms) | Min (ms) | Max (ms) |
|---|---:|---:|---:|---:|---:|
| Quadratic Combinatorial | 5 | 112.40 | 17.11 | 104 | 143 |
| Quadratic Category-Partition | 5 | 65.20 | 2.86 | 61 | 69 |
| Quadratic Metamorphic | 5 | 58.40 | 3.13 | 55 | 63 |
| Date Combinatorial | 5 | 674.80 | 85.11 | 586 | 759 |
| Date Category-Partition | 5 | 90.40 | 13.89 | 82 | 115 |
| Date Metamorphic | 5 | 64.80 | 5.76 | 59 | 71 |
| Quadratic Combined | 5 | 134.20 | 3.35 | 130 | 138 |
| Date Combined | 5 | 705.20 | 147.01 | 633 | 968 |
| All Combined | 5 | 757.60 | 57.37 | 684 | 823 |

Each of the nine configurations was executed five times, resulting in 45 individual timing measurements.

Timing statistics are rounded to two decimal places for readability. The original precision is preserved in the CSV files.

Combined execution times were measured independently rather than calculated by adding the individual mean execution times.

### Table 4. Overall Combined Final Results

| Metric | Result |
|---|---:|
| Total SUT executions | 1325 |
| Covered branches | 18/18 |
| Branch coverage reported by JaCoCo (%) | 100 |
| Total generated mutants | 45 |
| Killed mutants | 44 |
| Mutation score (%) | 98 |
| Mean execution time (ms) | 757.60 |
| Sample standard deviation (ms) | 57.37 |
| Timing repetitions | 5 |

The individual branch coverage percentages refer to each corresponding SUT. The combined branch coverage of 18/18 refers to both SUTs together.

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

## 5. Reproducing Final Measurements

Run the following commands from the repository root in a separate working copy.

### Select the Final Version

```bash
git switch main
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
python3 scripts/measure_execution_time.py final
```

For individual test suite measurements, use the class-specific commands provided in the main project README.

Save each generated report before running another measurement configuration.

Do not overwrite the original experimental data when reproducing the measurements.

## 6. Related Documentation

- [Main Project README](../../README.md)
- [Raw Data Documentation](../README.md)
- [Baseline Measurements](../baseline/README.md)
- [Intermediate Measurements](../intermediate/README.md)