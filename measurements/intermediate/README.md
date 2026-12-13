# Intermediate Measurements

<!-- AI Use: ChatGPT assisted with text revision. -->

This directory contains selected coverage and mutation testing
reports collected during the test suite improvement process.

## Available Measurements

| Test Suite | Coverage Reports | Mutation Reports |
|---|---|---|
| Quadratic Combinatorial V1 | [JaCoCo](jacoco/quadratic-combinatorial-v1/) | [PIT](pit/quadratic-combinatorial-v1/) |
| Quadratic Metamorphic V1 | [JaCoCo](jacoco/quadratic-metamorphic-v1/) | [PIT](pit/quadratic-metamorphic-v1/) |
| Previous final version (final-v1) | [JaCoCo](final-v1/jacoco/) | [PIT](final-v1/pit/) |

These measurements document selected intermediate stages
between the baseline and final test suite versions.

No separate execution time or execution count measurements
were collected for the V1 suites above. The final-v1 directory
contains the complete measurement set of the previous final version.

## Related Measurements

- [Baseline Measurements](../baseline/README.md)
- [Final Measurements](../final/README.md)
- [Raw Data Documentation](../README.md)

## Previous Final Version (final-v1)

The directory final-v1/ keeps the measurements of the first final version
(Git tag final-v1). In that version the quadratic combinatorial suite reached
41/42 killed mutants only with five hand-written tests; the generated tests
alone killed 29/42. The current final version (tag final-v2) reaches 41/42
with generated tests only.