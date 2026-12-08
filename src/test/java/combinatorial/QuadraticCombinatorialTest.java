// AI Use: ChatGPT assisted with SUT execution count instrumentation.
package combinatorial;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach; 
import org.junit.jupiter.api.TestInfo; 
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import quadratic.QuadraticEquationSolver.Complex;

import java.util.List;

import generator.CombinatorialGenerator;
import quadratic.QuadraticEquationSolver;

public class QuadraticCombinatorialTest {

    // Shared objects
    private CombinatorialGenerator generator;
    private QuadraticEquationSolver solver;
    private List<List<String>> quadraticParams;
    private int sutCalls;

    @BeforeEach
    void setUp() {
        sutCalls = 0;
        generator = new CombinatorialGenerator();
        solver = new QuadraticEquationSolver();
        quadraticParams = List.of(
                List.of("-1", "0", "1"),
                List.of("-2", "0", "2"),
                List.of("-1", "0", "1"));
    }

    // Helper method
    private void verifyTests(List<List<String>> tests) {
        for (List<String> combo : tests) {
            sutCalls++;
            double a = Double.parseDouble(combo.get(0));
            double b = Double.parseDouble(combo.get(1));
            double c = Double.parseDouble(combo.get(2));

            if (a == 0 && b == 0 && c == 0) {
                assertThrows(IllegalArgumentException.class, () -> solver.solve(a, b, c));
            } else if (a == 0 && b == 0) {
                Complex[] roots = solver.solve(a, b, c);
                assertEquals(0, roots.length);
            } else if (a == 0) {
                Complex[] roots = solver.solve(a, b, c);
                assertEquals(1, roots.length);
                assertEquals(-c/b, roots[0].getReal(), 1e-9);
                assertEquals(0.0, roots[0].getImaginary(), 1e-9);
            } else {
                double discriminant = b * b - 4 * a * c;
                Complex[] roots = solver.solve(a, b, c);
                if (discriminant > 0) {
                    double expectedRoot1 = (-b + Math.sqrt(discriminant)) / (2 * a);
                    double expectedRoot2 = (-b - Math.sqrt(discriminant)) / (2 * a);
                    assertEquals(2, roots.length);
                    assertEquals(expectedRoot1, roots[0].getReal(), 1e-9);
                    assertEquals(expectedRoot2, roots[1].getReal(), 1e-9);
                    assertEquals(0.0, roots[0].getImaginary(), 1e-9);
                    assertEquals(0.0, roots[1].getImaginary(), 1e-9);
                } else if (discriminant == 0) {
                    assertEquals(1, roots.length);
                    assertEquals(-b / (2 * a), roots[0].getReal(), 1e-9);
                    assertEquals(0.0, roots[0].getImaginary(), 1e-9);
                } else {
                    double expectedReal = -b / (2 * a);
                    double expectedImag = Math.sqrt(-discriminant) / (2 * a);
                    assertEquals(2, roots.length);
                    assertEquals(expectedReal, roots[0].getReal(), 1e-9);
                    assertEquals(expectedImag, roots[0].getImaginary(), 1e-9);
                    assertEquals(expectedReal, roots[1].getReal(), 1e-9);
                    assertEquals(-expectedImag, roots[1].getImaginary(), 1e-9);
                }
            }
        }
    }

    @Test
    void testACoC() {
        List<List<String>> tests = generator.allCombinations(quadraticParams);
        assertEquals(27, tests.size());
        verifyTests(tests);
    }

    @Test
    void testECC() {
        List<List<String>> tests = generator.eachChoice(quadraticParams);
        assertEquals(3, tests.size());
        verifyTests(tests);
    }

    @Test
    void testPWC() {
        List<List<String>> tests = generator.pairwise(quadraticParams);
        assertTrue(tests.size() > 0 && tests.size() < 27);
        verifyTests(tests);
    }

    @Test
    void testBCC() {
        List<List<String>> tests = generator.baseChoice(quadraticParams, List.of("1", "2", "-1"));
        assertEquals(7, tests.size());
        verifyTests(tests);
    }

    @Test
    void testTWise3() {
        List<List<String>> tests = generator.tWise(quadraticParams, 3);
        assertEquals(27, tests.size());
        verifyTests(tests);
    }

    // Extra boundary & edge cases
    @Test
    void testLargeCoefficients() {
        sutCalls++;
        Complex[] roots = solver.solve(1000.0, -3000.0, 2000.0);
        assertEquals(2, roots.length);
        assertEquals(2.0, roots[0].getReal(), 1e-9);
        assertEquals(1.0, roots[1].getReal(), 1e-9);

    }

    @Test
    void testDecimalCoefficients() {
        sutCalls++;
        Complex[] roots = solver.solve(0.5, -1.5, 1.0);
        assertEquals(2, roots.length);
        assertEquals(2.0, roots[0].getReal(), 1e-9);
        assertEquals(1.0, roots[1].getReal(), 1e-9);
        
    }

    // Complex root with non-unit a (2x^2 + 4x + 10 = 0 -> -1.0 +/- 2.0i)
    @Test 
    void testComplexRoots1() {
        sutCalls++;
        Complex[] roots = solver.solve(2.0, 4.0, 10.0);
        assertEquals(2, roots.length);
        assertEquals(-1.0, roots[0].getReal(), 1e-9);
        assertEquals(-1.0, roots[1].getReal(), 1e-9);
        assertEquals(2.0, roots[0].getImaginary(), 1e-9);
        assertEquals(-2.0, roots[1].getImaginary(), 1e-9);
    }
    //Double root with non-unit a (2x^2 + 4x + 2 = 0 -> -1.0)
    @Test
    void testDoubleRoot1() {
        sutCalls++;
        Complex[] roots = solver.solve(2.0, 4.0, 2.0);
        assertEquals(1, roots.length);
        assertEquals(-1.0, roots[0].getReal(), 1e-9);
        assertEquals(0.0, roots[0].getImaginary(), 1e-9);
    }
    @Test
    void testComplexToString() {
        sutCalls++;
        Complex[] realRoots = solver.solve(1.0, -3.0, 2.0);
        assertEquals("2.0", realRoots[0].toString());

        sutCalls++;
        Complex[] complexRoots = solver.solve(1.0, -2.0, 5.0);
        assertEquals("1.0 + 2.0i", complexRoots[0].toString());
        assertEquals("1.0 - 2.0i", complexRoots[1].toString());
    }


    @AfterEach
    void reportCount(TestInfo testInfo) {
        if ("1".equals(System.getenv("COUNT_CASES"))) {
            System.out.println(
                    "CASE_COUNT: "
                            + testInfo.getTestMethod().get().getName()
                            + " = " + sutCalls);
        }
    }
}