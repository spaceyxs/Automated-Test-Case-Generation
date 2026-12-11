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
                List.of("-2", "0", "2"),
                List.of("-4", "0", "4"),
                List.of("-3", "0", "2"));
    }

    private static String expectedString(double real, double imag) {
        if (imag == 0) {
            return String.valueOf(real);
        }
        return real + (imag > 0 ? " + " : " - ") + Math.abs(imag) + "i";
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
                assertEquals(-c / b, roots[0].getReal(), 1e-9);
                assertEquals(0.0, roots[0].getImaginary(), 1e-9);
                assertEquals(expectedString(-c / b, 0.0), roots[0].toString());
            } else {
                double discriminant = b * b - 4 * a * c;
                Complex[] roots = solver.solve(a, b, c);
                if (discriminant > 0) {
                    double expectedRoot1 = (-b + Math.sqrt(discriminant)) / (2 * a);
                    double expectedRoot2 = (-b - Math.sqrt(discriminant)) / (2 * a);
                    assertEquals(2, roots.length);
                    assertEquals(expectedRoot1, roots[0].getReal(), 1e-9);
                    assertEquals(expectedRoot2, roots[1].getReal(), 1e-9);
                    assertEquals(expectedString(expectedRoot1, 0.0), roots[0].toString());
                    assertEquals(expectedString(expectedRoot2, 0.0), roots[1].toString());
                    assertEquals(0.0, roots[0].getImaginary(), 1e-9);
                    assertEquals(0.0, roots[1].getImaginary(), 1e-9);
                } else if (discriminant == 0) {
                    assertEquals(1, roots.length);
                    assertEquals(-b / (2 * a), roots[0].getReal(), 1e-9);
                    assertEquals(expectedString(-b / (2 * a), 0.0), roots[0].toString());
                    assertEquals(0.0, roots[0].getImaginary(), 1e-9);
                } else {
                    double expectedReal = -b / (2 * a);
                    double expectedImag = Math.sqrt(-discriminant) / (2 * a);
                    assertEquals(2, roots.length);
                    assertEquals(expectedReal, roots[0].getReal(), 1e-9);
                    assertEquals(expectedImag, roots[0].getImaginary(), 1e-9);
                    assertEquals(expectedReal, roots[1].getReal(), 1e-9);
                    assertEquals(-expectedImag, roots[1].getImaginary(), 1e-9);
                    assertEquals(expectedString(expectedReal, expectedImag), roots[0].toString());
                    assertEquals(expectedString(expectedReal, -expectedImag), roots[1].toString());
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
        List<List<String>> tests = generator.baseChoice(quadraticParams, List.of("2", "4", "-3"));
        assertEquals(7, tests.size());
        verifyTests(tests);
    }

    @Test
    void testTWise3() {
        List<List<String>> tests = generator.tWise(quadraticParams, 3);
        assertEquals(27, tests.size());
        verifyTests(tests);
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