package metamorphic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import quadratic.QuadraticEquationSolver;
import quadratic.QuadraticEquationSolver.Complex;

public class QuadraticMetamorphicTest {

    private static final double DELTA = 0.000001;
    private QuadraticEquationSolver solver;

    // Diverse seeds: two distinct real, repeated real, complex, linear
    private static final double[][] SEEDS = {
            { 1, -3, 2 },
            { 1, -2, 1 },
            { 1, 2, 5 },
            { 0, 2, -4 }
    };

    @BeforeEach
    void setUp() {
        solver = new QuadraticEquationSolver();
    }

    // Order-independent comparison for non-empty Complex root arrays
    private void assertRootsMatch(Complex[] expected, Complex[] actual) {
        assertNotNull(expected);
        assertNotNull(actual);
        assertTrue(expected.length > 0, "Seed output should not be empty.");
        assertEquals(expected.length, actual.length);

        boolean[] matched = new boolean[actual.length];
        for (Complex exp : expected) {
            boolean found = false;
            for (int i = 0; i < actual.length; i++) {
                if (!matched[i]
                        && Math.abs(exp.getReal() - actual[i].getReal()) <= DELTA
                        && Math.abs(exp.getImaginary() - actual[i].getImaginary()) <= DELTA) {
                    matched[i] = true;
                    found = true;
                    break;
                }
            }
            assertTrue(found, "Expected root not found in follow-up output.");
        }
    }

    // MR1: leaves roots unchanged
    @Test
    void testMR1_CoefficientScaling() {
        double[] scales = { 2.0, -3.0, 0.5 };

        for (double[] seed : SEEDS) {
            double a = seed[0], b = seed[1], c = seed[2];
            Complex[] seedRoots = solver.solve(a, b, c);

            for (double k : scales) {
                Complex[] followUpRoots = solver.solve(k * a, k * b, k * c);
                assertRootsMatch(seedRoots, followUpRoots);
            }
        }
    }

    // MR2: scales all roots by k
    @Test
    void testMR2_RootScaling() {
        double[] scales = { 2.0, -1.0, 3.0 };

        for (double[] seed : SEEDS) {
            double a = seed[0], b = seed[1], c = seed[2];
            Complex[] seedRoots = solver.solve(a, b, c);

            for (double k : scales) {
                Complex[] followUpRoots = solver.solve(a, k * b, k * k * c);
                Complex[] expectedRoots = new Complex[seedRoots.length];
                for (int i = 0; i < seedRoots.length; i++) {
                    expectedRoots[i] = new Complex(
                            seedRoots[i].getReal() * k,
                            seedRoots[i].getImaginary() * k);
                }
                assertRootsMatch(expectedRoots, followUpRoots);
            }
        }
    }

    // MR3: shifts all roots by +h
    @Test
    void testMR3_RootShifting() {
        double[] shifts = { 1.0, 3.0, -2.0 };

        for (double[] seed : SEEDS) {
            double a = seed[0], b = seed[1], c = seed[2];
            Complex[] seedRoots = solver.solve(a, b, c);

            for (double h : shifts) {
                double bFollow = b - 2 * a * h;
                double cFollow = a * h * h - b * h + c;
                Complex[] followUpRoots = solver.solve(a, bFollow, cFollow);

                Complex[] expectedRoots = new Complex[seedRoots.length];
                for (int i = 0; i < seedRoots.length; i++) {
                    expectedRoots[i] = new Complex(
                            seedRoots[i].getReal() + h,
                            seedRoots[i].getImaginary());
                }
                assertRootsMatch(expectedRoots, followUpRoots);
            }
        }
    }
}