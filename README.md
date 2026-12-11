# Automated Test Case Generation

<!-- AI Use: ChatGPT assisted with text revision, tool configuration, execution commands and debugging -->

## 1. Project Overview

This project evaluates and compares the effectiveness of three automated test case generation techniques as part of the SYSC 5105 (Software Testing) course.

The objective is to investigate how different test generation techniques perform in terms of structural coverage, fault detection, test execution counts, and execution time.

Baseline measurements were collected before improving the test suites. An intermediate version (final-v1) was then reviewed and replaced by the final version, in which every combinatorial test is generated from the input model. Final measurements were collected using the same measurement configurations to evaluate the effects of the improvements.

### Systems Under Test (SUTs)

- **Quadratic Equation Solver:** Solves quadratic equations of the form ax² + bx + c = 0, including real roots, complex roots, and degenerate cases.
- **Date Format Converter:** Converts dates from YYYY-MM-DD to DD/MM/YYYY and handles invalid date inputs.

### Testing Techniques

- Combinatorial Testing
- Category-Partition Testing
- Metamorphic Testing

### Evaluation Metrics

- Number of SUT executions
- Branch coverage
- Mutation score
- Execution time
- Mean and sample standard deviation of execution time
- Minimum and maximum execution time

Measurements are available for each technique individually and for the combined test suites.

## 2. Requirements and Tools

| Tool | Version |
|---|---|
| Java | OpenJDK 11.0.33.1 |
| Gradle | 8.14.4 |
| JUnit Jupiter | 5.11.4 |
| JaCoCo | 0.8.13 |
| PIT Gradle Plugin | 1.15.0 |
| PIT Mutation Testing Engine | 1.18.2 |
| PIT JUnit 5 Plugin | 1.2.2 |
| Python | 3.12.3 |
| Operating System | Ubuntu 24.04 (WSL2) |

The Gradle Wrapper is included in the repository. A separate Gradle installation is not required.

Git, Java, Python, and an internet connection for downloading the Gradle dependencies are required to reproduce the experiments.

The commands in this document are intended for a Linux or WSL terminal.

## 3. Project Structure

```text
Automated-Test-Case-Generation/
├── src/
│   ├── main/java/
│   │   ├── quadratic/
│   │   │   └── QuadraticEquationSolver.java
│   │   ├── dateconverter/
│   │   │   └── DateFormatConverter.java
│   │   └── generator/
│   │       ├── CombinatorialGenerator.java
│   │       ├── CategoryPartitionGenerator.java
│   │       └── Main.java
│   └── test/java/
│       ├── combinatorial/
│       │   ├── QuadraticCombinatorialTest.java
│       │   └── DateCombinatorialTest.java
│       ├── categorypartition/
│       │   ├── QuadraticCategoryPartitionTest.java
│       │   └── DateCategoryPartitionTest.java
│       └── metamorphic/
│           ├── QuadraticMetamorphicTest.java
│           └── DateMetamorphicTest.java
├── measurements/
│   ├── README.md
│   ├── baseline/
│   │   ├── README.md
│   │   ├── jacoco/
│   │   ├── jacoco-sut-only/
│   │   ├── pit/
│   │   ├── counts/
│   │   └── timing/
│   ├── intermediate/
|   |   ├── README.md
│   │   ├── final-v1
│   │   ├── jacoco/
│   │   └── pit/
│   ├── final/
│   │   ├── README.md
│   │   ├── jacoco/
│   │   ├── jacoco-sut-only/
│   │   ├── pit/
│   │   ├── counts/
│   │   └── timing/
│   └── reproducibility/
│       ├── README.md
│       ├── baseline/
│       ├── final/
|       └── final-v1
├── scripts/
│   └── measure_execution_time.py
├── gradle/
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
└── README.md
```

## 4. Getting Started

### Clone the Repository

```bash
git clone https://github.com/spaceyxs/Automated-Test-Case-Generation.git
cd Automated-Test-Case-Generation
```

The `main` branch contains the final submission.

### Verify Tool Versions

```bash
java -version
./gradlew --version
python3 --version
```

### Build the Project

```bash
./gradlew clean build --no-configuration-cache
```

The build configuration and project dependencies are defined in `build.gradle`.

### Selecting the Measurement Version

For experiments before the test suite improvements:

```bash
git switch baseline
```

For experiments after the test suite improvements:

```bash
git switch main
```

The selected branch determines which version of the test suites is executed.

Make sure the working tree is clean before switching branches.

## 5. Test Generation Techniques

### 5.1 Combinatorial Testing

The combinatorial generator is implemented in:

[CombinatorialGenerator.java](src/main/java/generator/CombinatorialGenerator.java)

The following combination criteria are supported:

| Criterion | Abbreviation | Applied to |
|---|---|---|
| All Combinations Coverage | ACoC | Both SUTs |
| Each Choice Coverage | ECC | Both SUTs |
| Pairwise Coverage (2-way) | PWC | Both SUTs |
| Base Choice Coverage | BCC | Both SUTs |
| 3-way Coverage | TWC (t = 3) | Both SUTs |
| 4-way Coverage | TWC (t = 4) | Date Format Converter |

Input models:

| SUT | Characteristic | Values |
|---|---|---|
| Quadratic | a | -2, 0, 2 |
| Quadratic | b | -4, 0, 4 |
| Quadratic | c | -3, 0, 2 |
| Date | year | 2023, 2024, 1900, 2000, abcd |
| Date | month | 00, 01, 02, 04, 12, 13 |
| Date | day | 00, 01, 28, 29, 30, 31, 32 |
| Date | separator | -, / |

When t equals the number of characteristics, t-wise coverage equals ACoC
(3-wise for the quadratic solver, 4-wise for the date converter).

The quadratic input model contains three parameters, while the date converter input model contains four parameters.

The combination criteria operate on the defined input models rather than the entire domain of possible program inputs.

Test implementations:

- [Quadratic Combinatorial Tests](src/test/java/combinatorial/QuadraticCombinatorialTest.java)
- [Date Combinatorial Tests](src/test/java/combinatorial/DateCombinatorialTest.java)

### 5.2 Category-Partition Testing

The category-partition generator is implemented in:

[CategoryPartitionGenerator.java](src/main/java/generator/CategoryPartitionGenerator.java)

The generator supports:

- Categories
- Choices
- Properties
- Constraints
- Error choices
- Single choices
- Test frames

Test implementations:

- [Quadratic Category-Partition Tests](src/test/java/categorypartition/QuadraticCategoryPartitionTest.java)
- [Date Category-Partition Tests](src/test/java/categorypartition/DateCategoryPartitionTest.java)

### 5.3 Metamorphic Testing

The metamorphic test suites contain metamorphic relations, seed inputs, follow-up inputs, and assertions for validating the corresponding output relationships.

Test implementations:

- [Quadratic Metamorphic Tests](src/test/java/metamorphic/QuadraticMetamorphicTest.java)
- [Date Metamorphic Tests](src/test/java/metamorphic/DateMetamorphicTest.java)

### 5.4 Input Models and Test Traceability

The input models and test generation configuration can be accessed through:

[Main.java](src/main/java/generator/Main.java)

The corresponding test implementations are organized under:

| Technique | Source Directory |
|---|---|
| Combinatorial | [combinatorial/](src/test/java/combinatorial/) |
| Category-Partition | [categorypartition/](src/test/java/categorypartition/) |
| Metamorphic | [metamorphic/](src/test/java/metamorphic/) |

The source files contain the input parameters, selected values, generated combinations, test frames, metamorphic relations, and associated test implementations.

### 5.5 Running the Generation Program

Compile the Java source files:

```bash
./gradlew classes
```

Run the generation program:

```bash
java -cp build/classes/java/main generator.Main
```

The generation program can be executed separately to inspect the generated combinations and test frames.

## 6. Running the Tests

Select the appropriate measurement branch before executing the tests:

- `baseline` for the original test suites.
- `main` for the improved test suites.

### Run All Tests

```bash
./gradlew clean test --no-configuration-cache
```

### Run Individual Test Suites

| Technique | SUT | Test Class |
|---|---|---|
| Combinatorial | Quadratic | `combinatorial.QuadraticCombinatorialTest` |
| Combinatorial | Date | `combinatorial.DateCombinatorialTest` |
| Category-Partition | Quadratic | `categorypartition.QuadraticCategoryPartitionTest` |
| Category-Partition | Date | `categorypartition.DateCategoryPartitionTest` |
| Metamorphic | Quadratic | `metamorphic.QuadraticMetamorphicTest` |
| Metamorphic | Date | `metamorphic.DateMetamorphicTest` |

For example, run the quadratic combinatorial test suite:

```bash
./gradlew test \
  --tests "combinatorial.QuadraticCombinatorialTest" \
  --rerun-tasks --no-configuration-cache
```

Replace the class name to execute another test suite.

### Run Combined Quadratic Tests

```bash
./gradlew test \
  --tests "combinatorial.QuadraticCombinatorialTest" \
  --tests "categorypartition.QuadraticCategoryPartitionTest" \
  --tests "metamorphic.QuadraticMetamorphicTest" \
  --rerun-tasks --no-configuration-cache
```

### Run Combined Date Converter Tests

```bash
./gradlew test \
  --tests "combinatorial.DateCombinatorialTest" \
  --tests "categorypartition.DateCategoryPartitionTest" \
  --tests "metamorphic.DateMetamorphicTest" \
  --rerun-tasks --no-configuration-cache
```

### JUnit Reports

HTML report:

```text
build/reports/tests/test/index.html
```

XML results:

```text
build/test-results/test/
```

## 7. Structural Coverage Measurement

Structural coverage is measured using JaCoCo.

The generated reports contain:

- Branch coverage
- Instruction coverage
- Line coverage
- Method coverage
- Class coverage

Branch coverage is used as the primary structural coverage metric.

### 7.1 Selecting the Measurement Version

For baseline measurements:

```bash
git switch baseline
```

For final measurements:

```bash
git switch main
```

Both branches support full coverage and SUT-only coverage reporting.

The same coverage measurement commands are used for both versions.

### 7.2 Full Coverage

Full coverage reports include both SUT packages and the generator package.

To measure coverage for all six test suites combined:

```bash
./gradlew clean test jacocoTestReport \
  --rerun-tasks --no-configuration-cache
```

To measure coverage for an individual test suite:

```bash
./gradlew test \
  --tests "combinatorial.QuadraticCombinatorialTest" \
  --rerun-tasks --no-configuration-cache
```

Replace the test class name with the desired test suite from Section 6.

The JaCoCo report is generated automatically after test execution.

### 7.3 SUT-only Coverage

The optional `sutOnly` property restricts coverage reporting to:

- `quadratic`
- `dateconverter`

This property changes the reporting scope without changing the test execution process or the generator implementation.

To measure SUT-only coverage for all six test suites combined:

```bash
./gradlew clean test jacocoTestReport \
  -PsutOnly --rerun-tasks --no-configuration-cache
```

To measure SUT-only coverage for an individual test suite:

```bash
./gradlew test \
  --tests "combinatorial.QuadraticCombinatorialTest" \
  -PsutOnly --rerun-tasks --no-configuration-cache
```

When measuring an individual test suite, use the coverage values of the corresponding SUT package rather than the overall report total.

Switching between full coverage and SUT-only coverage does not require changing branches.

### 7.4 Measurement Configurations

Both reporting configurations are measured for the following test suites:

| Configuration | Test Class |
|---|---|
| Quadratic Combinatorial | `combinatorial.QuadraticCombinatorialTest` |
| Quadratic Category-Partition | `categorypartition.QuadraticCategoryPartitionTest` |
| Quadratic Metamorphic | `metamorphic.QuadraticMetamorphicTest` |
| Date Combinatorial | `combinatorial.DateCombinatorialTest` |
| Date Category-Partition | `categorypartition.DateCategoryPartitionTest` |
| Date Metamorphic | `metamorphic.DateMetamorphicTest` |
| Combined | All six test suites |

For each measurement version, seven full coverage reports and seven SUT-only coverage reports are collected.

| Version | Full Coverage | SUT-only Coverage | Total Reports |
|---|---:|---:|---:|
| Baseline | 7 | 7 | 14 |
| Final | 7 | 7 | 14 |
| Total | 14 | 14 | 28 |

### 7.5 Coverage Report Files

JaCoCo generates the following files:

```text
build/reports/jacoco/test/
├── html/
│   └── index.html
├── jacocoTestReport.csv
└── jacocoTestReport.xml
```

On Windows using WSL, open the HTML report with:

```bash
explorer.exe "$(wslpath -w build/reports/jacoco/test/html/index.html)"
```

The HTML report provides a detailed view of covered and uncovered branches, instructions, and source lines.

The CSV and XML reports contain machine-readable coverage measurements.

Each new coverage measurement may overwrite the previous report in the build directory.

For example, preserve a reproduced report outside the repository using:

```bash
mkdir -p /tmp/reproduced-measurements/jacoco-example

cp -r build/reports/jacoco/test/. \
  /tmp/reproduced-measurements/jacoco-example/
```

Use a different destination for each measurement configuration.

### 7.6 Original Coverage Measurements

| Version | Full Coverage | SUT-only Coverage |
|---|---|---|
| Baseline | [Reports](measurements/baseline/jacoco/) | [Reports](measurements/baseline/jacoco-sut-only/) |
| Final | [Reports](measurements/final/jacoco/) | [Reports](measurements/final/jacoco-sut-only/) |

The original experimental reports should not be overwritten when reproducing the measurements.

## 8. Mutation Testing

Mutation testing is performed using PIT to evaluate the fault detection capabilities of the test suites.

### 8.1 Selecting the Measurement Version

For baseline measurements:

```bash
git switch baseline
```

For final measurements:

```bash
git switch main
```

The same PIT configuration is used for both versions.

### 8.2 PIT Configuration

| Setting | Value |
|---|---|
| PIT Engine | 1.18.2 |
| PIT Gradle Plugin | 1.15.0 |
| PIT JUnit 5 Plugin | 1.2.2 |
| Mutation operator set | DEFAULTS |
| Threads | 1 |
| Target classes | `quadratic.*`, `dateconverter.*` |
| Target test packages | `combinatorial.*`, `categorypartition.*`, `metamorphic.*` |
| Output formats | HTML, XML, CSV |
| Timestamped reports | Disabled |

Mutation testing targets the systems under test rather than the generator package.

### 8.3 Combined Mutation Testing

Run mutation testing with all six test suites:

```bash
./gradlew pitest \
  --rerun-tasks --no-configuration-cache
```

### 8.4 Individual Mutation Testing

For example, run mutation testing for the quadratic combinatorial suite:

```bash
./gradlew pitest \
  -PpitTargetClasses="quadratic.*" \
  -PpitTargetTests="combinatorial.QuadraticCombinatorialTest" \
  --rerun-tasks --no-configuration-cache
```

For date converter measurements:

```bash
./gradlew pitest \
  -PpitTargetClasses="dateconverter.*" \
  -PpitTargetTests="combinatorial.DateCombinatorialTest" \
  --rerun-tasks --no-configuration-cache
```

Replace the target test class with the desired test suite from Section 6.

Repeat the process for all six individual test suites and the combined configuration.

### 8.5 Mutation Report Files

```text
build/reports/pitest/
├── index.html
├── mutations.csv
└── mutations.xml
```

On Windows using WSL, open the HTML report with:

```bash
explorer.exe "$(wslpath -w build/reports/pitest/index.html)"
```

The reports contain mutation information, detection status, mutation scores, test strength, and mutated source locations.

Preserve the generated reports before running another mutation testing configuration.

### 8.6 Original Mutation Measurements

- [Baseline PIT Reports](measurements/baseline/pit/)
- [Final PIT Reports](measurements/final/pit/)

## 9. Test Execution Counts

The test suites contain counters that record the number of calls to the systems under test.

The metamorphic test suites also record seed executions, follow-up executions, and skipped follow-up cases where applicable.

### 9.1 Selecting the Measurement Version

For baseline measurements:

```bash
git switch baseline
```

For final measurements:

```bash
git switch main
```

### 9.2 Enable Execution Counting

```bash
COUNT_CASES=1 ./gradlew test \
  -PtimingOnly --rerun-tasks --no-configuration-cache
```

JaCoCo instrumentation is disabled during this measurement.

### 9.3 Extract Execution Counts

```bash
grep -H -E "SEED_COUNT|FOLLOW_UP_COUNT|SKIPPED_COUNT|CASE_COUNT" \
  build/test-results/test/TEST-*.xml
```

### 9.4 Calculate Total SUT Executions

```bash
grep "CASE_COUNT:" build/test-results/test/TEST-*.xml \
  | awk '{sum += $NF} END {print sum}'
```

### 9.5 Calculate Executions per Test Suite

```bash
awk '/CASE_COUNT:/ {
    suite = FILENAME
    sub(/^.*TEST-/, "", suite)
    sub(/\.xml$/, "", suite)
    counts[suite] += $NF
}
END {
    for (suite in counts)
        print suite, counts[suite]
}' build/test-results/test/TEST-*.xml | sort
```

The execution count represents the number of SUT calls, including repeated calls and calls that result in expected exceptions.

It does not represent the number of unique inputs or the number of JUnit test methods.

### 9.6 Original Execution Count Measurements

- [Baseline Execution Counts](measurements/baseline/counts/raw_counts.txt)
- [Final Execution Counts](measurements/final/counts/raw_counts.txt)

The corresponding JUnit XML files are preserved in the `counts` directories.

## 10. Execution Time Measurement

Execution time measurements are automated using:

[measure_execution_time.py](scripts/measure_execution_time.py)

### 10.1 Measurement Configurations

| Configuration | Repetitions |
|---|---:|
| Quadratic Combinatorial | 5 |
| Quadratic Category-Partition | 5 |
| Quadratic Metamorphic | 5 |
| Date Combinatorial | 5 |
| Date Category-Partition | 5 |
| Date Metamorphic | 5 |
| Quadratic Combined | 5 |
| Date Combined | 5 |
| All Combined | 5 |

Nine test configurations are measured five times per phase.

| Phase | Total Runs |
|---|---:|
| Baseline | 45 |
| Final | 45 |
| Total | 90 |

### 10.2 Measurement Procedure

The script repeatedly executes the selected JUnit test configurations using Gradle.

Execution times are extracted from the JUnit XML reports and converted from seconds to milliseconds.

For combined configurations, the execution times reported for the corresponding JUnit test suites are summed.

The measured execution time does not represent the total Gradle build time or the execution time of individual SUT calls alone.

- JaCoCo instrumentation is disabled using the `timingOnly` property.
- PIT mutation testing is not performed during timing measurements.
- Generator operations executed within JUnit tests are included.
- Separately running `generator.Main` is not included.

The same measurement procedure is used for both baseline and final versions.

### 10.3 Timing Statistics

| Statistic | Description |
|---|---|
| Mean | Average execution time across five runs |
| Sample standard deviation | Variation in execution times |
| Minimum | Shortest recorded execution time |
| Maximum | Longest recorded execution time |

Statistics are calculated using Python's standard library:

- `statistics.mean()`
- `statistics.stdev()`
- `min()`
- `max()`

All reported execution times are in milliseconds (ms).

### 10.4 Running Baseline Timing Measurements

```bash
git switch baseline
python3 scripts/measure_execution_time.py baseline
```

Output location:

```text
measurements/baseline/timing/
```

### 10.5 Running Final Timing Measurements

```bash
git switch main
python3 scripts/measure_execution_time.py final
```

Output location:

```text
measurements/final/timing/
```

### 10.6 Viewing Timing Statistics

The original timing files can be viewed on the final submission branch:

```bash
git switch main

column -s, -t measurements/baseline/timing/summary.csv
column -s, -t measurements/final/timing/summary.csv
```

Each timing directory contains:

| File | Description |
|---|---|
| raw_times.csv | Individual execution time measurements |
| summary.csv | Mean, standard deviation, minimum, and maximum |

**Important:** Running the measurement script again may overwrite the existing CSV files. Reproduce timing measurements in a separate working copy or preserve the original files before execution.

## 11. Experimental Results Summary

Branch coverage values refer to the systems under test and exclude the generator package.

Execution counts refer to SUT calls rather than JUnit test methods.

### Table 1. Overall Combined Measurements

| Metric | Baseline | Final |
|---|---:|---:|
| Total SUT executions | 861 | 1325 |
| Covered branches | 14/18 | 18/18 |
| Branch coverage reported by JaCoCo (%) | 77 | 100 |
| Total mutants | 45 | 45 |
| Killed mutants | 39 | 44 |
| Mutation score (%) | 87 | 98 |
| Mean execution time (ms) | 644.00 | 757.60 |
| Standard deviation (ms) | 22.95 | 57.37 |
| Timing repetitions | 5 | 5 |

Table 1 summarizes the measurements obtained from the combined execution of all six test suites.

Combined execution times are obtained from independently measured combined test configurations rather than by adding the individual mean execution times.

Detailed per-technique measurements are available in:

- [Baseline Experimental Results](measurements/baseline/README.md)
- [Final Experimental Results](measurements/final/README.md)

## 12. Raw Experimental Data

All original experimental measurements are preserved in the `measurements` directory.

The measurement documentation describes the data sources, file formats, measurement configurations, and corresponding Git versions.

- [Raw Data Documentation](measurements/README.md)
- [Baseline Measurements](measurements/baseline/README.md)
- [Intermediate Measurements](measurements/intermediate/README.md)
- [Final Measurements](measurements/final/README.md)
- [Reproducibility Verification](measurements/reproducibility/README.md)

### Direct Data Links

| Measurement | Baseline | Final |
|---|---|---|
| Full coverage | [Reports](measurements/baseline/jacoco/) | [Reports](measurements/final/jacoco/) |
| SUT-only coverage | [Reports](measurements/baseline/jacoco-sut-only/) | [Reports](measurements/final/jacoco-sut-only/) |
| Mutation testing | [Reports](measurements/baseline/pit/) | [Reports](measurements/final/pit/) |
| SUT execution counts | [Raw data](measurements/baseline/counts/raw_counts.txt) | [Raw data](measurements/final/counts/raw_counts.txt) |
| JUnit XML results | [Files](measurements/baseline/counts/) | [Files](measurements/final/counts/) |
| Individual execution times | [CSV](measurements/baseline/timing/raw_times.csv) | [CSV](measurements/final/timing/raw_times.csv) |
| Timing statistics | [CSV](measurements/baseline/timing/summary.csv) | [CSV](measurements/final/timing/summary.csv) |

The original tool-generated files are preserved separately from the summarized experimental results.

## 13. Git Branches and Version Checkpoints

Separate Git branches are maintained to preserve the original and improved versions of the test suites.

| Branch | Description |
|---|---|
| `main` | Final submission, improved test suites, and experimental data |
| `baseline` | Original test suites before improvements |
| `develop` | Development branch |

### Measurement Checkpoints

| Version | Git Commit |
|---|---|
| Original baseline checkpoint | `57bf5d2` |
| Baseline with SUT-only coverage configuration | `f06ebcd` |
| Previous final version (tag final-v1, kept as intermediate) | `de3d4e0` |
| Final measurement checkpoint (tag final-v2) | `28c4e9f` |

The original baseline checkpoint preserves the test suites and measurement configuration before improvements.

The later baseline checkpoint adds the optional SUT-only coverage configuration without changing the baseline test suites.

The final measurement checkpoint identifies the improved test suites and collected experimental measurements.

The previous final version (final-v1) is kept as an intermediate checkpoint; its
quadratic combinatorial suite relied on five hand-written tests, which final-v2
replaces with generated tests only.

## 14. Reproducing the Experiments

1. Clone the repository and enter the project directory.
2. Select the appropriate measurement branch.
3. Verify the Java, Gradle, and Python versions.
4. Build the project.
5. Execute the test generation program.
6. Run each of the six individual test suites and the combined configuration.
7. Generate full and SUT-only JaCoCo coverage reports using Section 7.
8. Run PIT mutation testing using Section 8.
9. Collect SUT execution counts using Section 9.
10. Run the execution time measurement script using Section 10.
11. Compare the reproduced measurements with the original data.

Use the same tool versions, measurement settings, coverage reporting scope, and mutation operators for both versions.

### Reproducibility Verification

The baseline and final measurements were reproduced using a separate clone of the repository.

The verification procedure, comparison results, and reproduced measurement files are available in:

[Reproducibility Verification](measurements/reproducibility/README.md)

### Reproduction Requirements

The following measurements should match the original results when using the same code and configuration:

- Number of SUT executions
- Covered and missed branch counts
- Total generated mutants
- Killed mutant counts
- Mutation scores

Execution times are re-measured using the provided script and may differ depending on hardware, operating system, JVM behavior, and background processes.

### Preserving Original Experimental Data

Reports generated in the `build` directory may be overwritten by subsequent executions.

Save each generated report before running another measurement configuration.

The timing script may overwrite the corresponding measurement CSV files.

Use a separate working copy when reproducing the experiments to preserve the original experimental data.