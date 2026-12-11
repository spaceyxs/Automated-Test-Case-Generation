<!-- AI Use: ChatGPT assisted with execution commands, report comparison prompts and formatting. -->

# Reproducibility Verification

## Overview

The baseline and final measurements were reproduced using a separate clone of the repository. The original measurement files were preserved throughout the verification process.

## Environment

| Tool | Version |
|---|---|
| Operating System | Ubuntu 24.04 (WSL) |
| Java | 11.0.33.1 |
| Gradle | 8.14.4 |
| Python | 3.12.3 |
| JUnit | 5.11.4 |
| JaCoCo | 0.8.13 |
| PIT | 1.18.2 |

## Repository Versions

- Baseline: `baseline` branch, commit `f06ebcd`
- Final: `develop` branch, commit `62e3f8f` (tag final-v2)
- Previous final (final-v1): commit `c9a7b19`, reproduced files in final-v1/

## Directory Structure

```text
reproducibility/
|── README.md
|── baseline/
│   ├── counts/
│   ├── jacoco/
│   ├── jacoco-sut-only/
│   ├── pit/
│   └── timing/
|── final/
|    ├── counts/
|    ├── jacoco-sut-only/
|    ├── jacoco/
|    ├── pit/
|    └── timing/
|── final-v1/
|    ├── counts/
|    ├── jacoco-sut-only/
|    ├── jacoco/
|    ├── pit/
|    └── timing/
```

## Verification Procedure

The following measurements were repeated for both the baseline and final versions:

- Full JaCoCo coverage
- SUT-only JaCoCo coverage
- PIT mutation testing
- SUT execution counts
- Execution time

Coverage and mutation testing were performed for all six individual test suites and the combined configuration.

### Full Coverage

```bash
./gradlew clean test jacocoTestReport --rerun-tasks --no-configuration-cache
```

### SUT-Only Coverage

```bash
./gradlew clean test jacocoTestReport -PsutOnly --rerun-tasks --no-configuration-cache
```

The original and reproduced JaCoCo CSV reports were compared directly using `diff`.

### Mutation Testing

```bash
./gradlew pitest --rerun-tasks --no-configuration-cache
```

The original and reproduced PIT CSV reports were sorted and compared using their first six columns.

The killing-test column was excluded because different tests may kill the same mutant in separate executions. The comparison checks the recorded mutation statuses using the retained CSV fields rather than requiring identical killing-test assignments.

### Execution Counts

```bash
COUNT_CASES=1 ./gradlew test -PtimingOnly --rerun-tasks --no-configuration-cache
```

Total SUT execution counts were obtained from the JUnit XML reports:

```bash
grep "CASE_COUNT:" build/test-results/test/TEST-*.xml \
  | awk '{sum += $NF} END {print sum}'
```

Individual test suite counts were also compared with the original measurements.

### Execution Time

Baseline:

```bash
python3 scripts/measure_execution_time.py baseline
```

Final:

```bash
python3 scripts/measure_execution_time.py final
```

Execution time was measured with five repetitions for each of the nine configurations per version.

The raw measurements, mean, sample standard deviation, minimum and maximum execution times are retained in the corresponding timing CSV files.

## Verification Results

| Verification | Baseline | Final |
|---|---|---|
| Full coverage | 7/7 matched | 7/7 matched |
| SUT-only coverage | 7/7 matched | 7/7 matched |
| Mutation testing | 7/7 matched | 7/7 matched |
| Execution counts | 6/6 matched | 6/6 matched |
| Timing runs | 45/45 completed | 45/45 completed |

All 54 coverage, mutation and execution count comparisons matched under the comparison methods described above.

A total of 90 execution time measurements were completed across the baseline and final versions.

Execution time values were not identical to the original measurements. No predefined numerical tolerance was used to classify timing differences.

## Original and Reproduced Measurements

### Original Measurements

- [Baseline measurements](../baseline/)
- [Final measurements](../final/)

### Reproduced Baseline Measurements

- [Full coverage](baseline/jacoco/)
- [SUT-only coverage](baseline/jacoco-sut-only/)
- [Mutation testing](baseline/pit/)
- [Execution counts](baseline/counts/)
- [Execution time](baseline/timing/)

### Reproduced Final Measurements

- [Full coverage](final/jacoco/)
- [SUT-only coverage](final/jacoco-sut-only/)
- [Mutation testing](final/pit/)
- [Execution counts](final/counts/)
- [Execution time](final/timing/)

### Timing Summaries

| Version | Original | Reproduced |
|---|---|---|
| Baseline | [Summary](../baseline/timing/summary.csv) | [Summary](baseline/timing/summary.csv) |
| Final | [Summary](../final/timing/summary.csv) | [Summary](final/timing/summary.csv) |

## Stored Evidence

The following measurement files are retained in this directory:

| File Type | Number of Files |
|---|---:|
| JaCoCo full coverage CSV | 14 |
| JaCoCo SUT-only coverage CSV | 14 |
| PIT CSV | 14 |
| Timing CSV | 4 |
| JaCoCo XML | 28 |
| PIT XML | 14 |
| JUnit XML | 12 |
| **Total CSV and XML files** | **100** |

Execution count logs and available Gradle execution logs are also included.

Duplicate HTML reports are excluded to reduce repository size.

All reproduced measurements are stored separately from the original experimental results.