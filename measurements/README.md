# Experimental Measurements and Raw Data

<!-- AI Use: ChatGPT assisted with text revision and execution commands. -->

This directory contains the experimental measurements collected during the Automated Test Case Generation project.

The measurements are organized into baseline, intermediate, and final phases. Reproduced baseline and final measurements are stored separately in the `reproducibility` directory.

The original measurement files are preserved separately from the summarized experimental results.

## 1. Measurement Phases

| Phase | Description | Documentation |
|---|---|---|
| Baseline | Measurements collected before test suite improvements | [Baseline README](baseline/README.md) |
| Intermediate | Selected measurements collected during the improvement process | [Intermediate README](intermediate/README.md) |
| Final | Measurements collected after test suite improvements | [Final README](final/README.md) |
| Reproducibility | Reproduced baseline and final measurements | [Reproducibility README](reproducibility/README.md) |

## 2. Directory Structure

```text
measurements/
├── README.md
├── baseline/
│   ├── README.md
│   ├── jacoco/
│   ├── jacoco-sut-only/
│   ├── pit/
│   ├── counts/
│   └── timing/
├── intermediate/
|   ├── README.md
│   ├── final-v1
│   ├── jacoco/
│   └── pit/
|── final/
|    ├── README.md
|    ├── jacoco/
|    ├── jacoco-sut-only/
|    ├── pit/
|    ├── counts/
|    └── timing/
└── reproducibility/
    ├── README.md
    ├── baseline/
    │   ├── jacoco/
    │   ├── jacoco-sut-only/
    │   ├── pit/
    │   ├── counts/
    │   └── timing/
    └── final/
    |    ├── jacoco/
    |    ├── jacoco-sut-only/
    |    ├── pit/
    |    ├── counts/
    |    └── timing/
    └── final-v1/
    |    ├── jacoco/
    |    ├── jacoco-sut-only/
    |    ├── pit/
    |    ├── counts/
    |    └── timing/
```

## 3. Experimental Data Sources

| Measurement | Data Source | File Format |
|---|---|---|
| Structural coverage | JaCoCo | HTML, CSV, XML |
| Mutation testing | PIT | HTML, CSV, XML |
| SUT execution counts | JUnit output and execution counters | TXT, XML |
| Individual execution times | Python measurement script and JUnit XML reports | CSV |
| Execution time statistics | Python measurement script | CSV |

The measurement files were generated through automated test execution and measurement tools.

## 4. Structural Coverage Data

### 4.1 Full Coverage

The `jacoco` directories contain coverage reports including:

- `quadratic`
- `dateconverter`
- `generator`

### 4.2 SUT-only Coverage

The `jacoco-sut-only` directories contain coverage reports restricted to:

- `quadratic`
- `dateconverter`

The optional `sutOnly` Gradle property changes the coverage reporting scope without changing the test execution process.

### 4.3 JaCoCo Report Files

| File | Description |
|---|---|
| `html/index.html` | Main HTML coverage report |
| `jacocoTestReport.csv` | Coverage counts organized by package and class |
| `jacocoTestReport.xml` | Detailed structural coverage information |

### 4.4 JaCoCo CSV Fields

| Column | Description |
|---|---|
| GROUP | Name of the project or Jacoco report group |
| PACKAGE | Java package |
| CLASS | Java class |
| INSTRUCTION_MISSED | Number of missed instructions |
| INSTRUCTION_COVERED | Number of covered instructions |
| BRANCH_MISSED | Number of missed branches |
| BRANCH_COVERED | Number of covered branches |
| LINE_MISSED | Number of missed lines |
| LINE_COVERED | Number of covered lines |
| COMPLEXITY_MISSED | Missed cyclomatic complexity |
| COMPLEXITY_COVERED | Covered cyclomatic complexity |
| METHOD_MISSED | Number of missed methods |
| METHOD_COVERED | Number of covered methods |

Branch coverage is calculated as:

```text
Branch coverage (%) =
    Covered branches / (Covered branches + Missed branches) × 100
```

For individual test configurations, use the branch counts of the corresponding SUT package.

For combined measurements, use the total covered and missed branch counts of both SUT packages.

JaCoCo displays integer percentages in its HTML reports. The underlying CSV and XML files preserve the original coverage counts.

## 5. Mutation Testing Data

The `pit` directories contain mutation testing reports generated using PIT.

Mutation testing targets the two SUT packages rather than the generator package.

### 5.1 PIT Report Files

| File | Description |
|---|---|
| `index.html` | Main HTML mutation testing report |
| `mutations.csv` | Individual mutation records and detection statuses |
| `mutations.xml` | Detailed mutation records, source locations, mutation operators, and associated test information |

### 5.2 Mutation Detection Statuses

| Status | Description |
|---|---|
| KILLED | A test detected the mutation |
| SURVIVED | The mutated code was covered, but the mutation was not detected |
| NO_COVERAGE | The mutated code was not covered by the test suite |

Other PIT statuses may appear depending on the mutation execution outcome.

### 5.3 Mutation Score

For the recorded experiments, mutation score is calculated as:

```text
Mutation score (%) =
    Killed mutants / Total generated mutants × 100
```

The reports also contain mutation test strength, which is a separate metric from mutation score.

The original PIT reports preserve the information needed to inspect individual mutants and their detection statuses.

## 6. Test Execution Count Data

The `counts` directories contain the recorded execution counts and corresponding JUnit XML results.

```text
counts/
├── raw_counts.txt
└── TEST-*.xml
```

### 6.1 Execution Count Fields

| Field | Description |
|---|---|
| CASE_COUNT | Number of SUT executions |
| SEED_COUNT | Number of metamorphic seed executions |
| FOLLOW_UP_COUNT | Number of executed metamorphic follow-up cases |
| SKIPPED_COUNT | Number of skipped metamorphic follow-up cases |

The `CASE_COUNT` values are used to determine the total number of SUT executions.

The seed and follow-up counters provide additional information about metamorphic testing and should not be added again to the total `CASE_COUNT`.

Skipped follow-up cases are not counted as executed SUT calls.

Execution counts include repeated calls and calls resulting in expected exceptions.

The execution count does not represent the number of unique inputs or the number of JUnit test methods.

## 7. Execution Time Data

The `timing` directories contain two CSV files:

```text
timing/
├── raw_times.csv
└── summary.csv
```

### 7.1 Raw Execution Time Measurements

The `raw_times.csv` file contains individual execution time measurements.

| Column | Description | Unit |
|---|---|---|
| suite | Test configuration name | — |
| run | Repetition number | — |
| time_ms | Recorded execution time | ms |
| junit_tests | Number of executed JUnit tests | count |

Each measurement phase contains nine configurations with five repetitions per configuration.

Each `raw_times.csv` file contains 45 measurement records, excluding the header.

### 7.2 Execution Time Statistics

The `summary.csv` file contains statistics calculated from the individual execution time measurements.

| Column | Description | Unit |
|---|---|---|
| suite | Test configuration name | — |
| repetitions | Number of measurement repetitions | count |
| mean_ms | Average execution time | ms |
| std_dev_ms | Sample standard deviation | ms |
| min_ms | Minimum recorded execution time | ms |
| max_ms | Maximum recorded execution time | ms |

The statistics are calculated using Python's standard library:

- `statistics.mean()`
- `statistics.stdev()`
- `min()`
- `max()`

### 7.3 Timing Measurement Scope

Execution times are obtained from the JUnit XML reports and converted from seconds to milliseconds.

For combined configurations, the execution times reported for the corresponding JUnit test suites are summed.

The measurements include generator operations executed within the tests.

The measurements do not include:

- Total Gradle build execution time
- Separately executed generation programs
- JaCoCo instrumentation
- PIT mutation testing

The same timing procedure is used for baseline and final experiments.

### 7.4 Timing Measurement Script

The timing measurement script is available at:

[measure_execution_time.py](../scripts/measure_execution_time.py)

## 8. Measurement Configurations

The baseline and final coverage and mutation testing directories contain seven measurement configurations.

| Configuration | Test Suite |
|---|---|
| quadratic-combinatorial | Quadratic Combinatorial Testing |
| quadratic-category-partition | Quadratic Category-Partition Testing |
| quadratic-metamorphic | Quadratic Metamorphic Testing |
| date-combinatorial | Date Combinatorial Testing |
| date-category-partition | Date Category-Partition Testing |
| date-metamorphic | Date Metamorphic Testing |
| combined | All six test suites |

The timing measurements include two additional configurations:

| Configuration | Test Suites |
|---|---|
| quadratic-combined | All three quadratic test suites |
| date-combined | All three date converter test suites |

Combined timing configurations are measured independently rather than calculated by adding the individual mean execution times.

## 9. Measurement Inventory

| Measurement | Baseline | Final |
|---|---:|---:|
| Full coverage report sets | 7 | 7 |
| SUT-only coverage report sets | 7 | 7 |
| Mutation testing report sets | 7 | 7 |
| Timing configurations | 9 | 9 |
| Repetitions per timing configuration | 5 | 5 |
| Individual timing measurements | 45 | 45 |

Selected intermediate coverage and mutation testing reports are preserved separately.

## 10. Original Data Links

| Measurement | Baseline | Final |
|---|---|---|
| Full coverage | [Reports](baseline/jacoco/) | [Reports](final/jacoco/) |
| SUT-only coverage | [Reports](baseline/jacoco-sut-only/) | [Reports](final/jacoco-sut-only/) |
| Mutation testing | [Reports](baseline/pit/) | [Reports](final/pit/) |
| SUT execution counts | [TXT](baseline/counts/raw_counts.txt) | [TXT](final/counts/raw_counts.txt) |
| JUnit XML results | [Files](baseline/counts/) | [Files](final/counts/) |
| Individual execution times | [CSV](baseline/timing/raw_times.csv) | [CSV](final/timing/raw_times.csv) |
| Execution time statistics | [CSV](baseline/timing/summary.csv) | [CSV](final/timing/summary.csv) |

## 11. Opening the HTML Reports

The JaCoCo and PIT HTML reports can be opened locally using a web browser.

For example, run the following commands from the repository root on Windows using WSL.

### Baseline Combined Coverage

```bash
explorer.exe "$(wslpath -w measurements/baseline/jacoco-sut-only/combined/html/index.html)"
```

### Final Combined Coverage

```bash
explorer.exe "$(wslpath -w measurements/final/jacoco-sut-only/combined/html/index.html)"
```

### Baseline Combined Mutation Testing

```bash
explorer.exe "$(wslpath -w measurements/baseline/pit/combined/index.html)"
```

### Final Combined Mutation Testing

```bash
explorer.exe "$(wslpath -w measurements/final/pit/combined/index.html)"
```

The complete HTML report directories should remain intact because the reports depend on associated stylesheets, resources, and linked pages.

## 12. Version Control

| Measurement Version | Branch | Checkpoint |
|---|---|---|
| Baseline | `baseline` | `f06ebcd` |
| Intermediate (final-v1) | tag `final-v1` | `de3d4e0` |
| Final (final-v2) | `main` | `28c4e9f` |
| Final reproducibility checkpoint | `<bu commit'in kodu>` |

The baseline branch preserves the original test suites.

The final submission branch contains the improved test suites and collected experimental measurements.

## 13. Reproducing the Measurements

The complete tool configurations and reproduction commands are available in the [main project README](../README.md).

Reproduction should use the same source code versions, coverage scope, PIT configuration, and measurement settings.

The following values are expected to match the original measurements:

- SUT execution counts
- Covered and missed branch counts
- Total generated mutant counts
- Killed mutant counts
- Mutation scores

Execution times are measured again using the provided script and may vary depending on the execution environment.

Use a separate working copy to avoid overwriting the original experimental data.

### Reproducibility Verification

The baseline and final measurements were reproduced using a separate repository clone.

The verification procedure, comparison results, and reproduced measurement files are available in the [Reproducibility README](reproducibility/README.md).