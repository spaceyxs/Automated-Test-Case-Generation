// AI Use: ChatGPT assisted with SUT execution count instrumentation.
package categorypartition;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.TestInfo;
import static org.junit.jupiter.api.Assertions.*;

import quadratic.QuadraticEquationSolver;
import quadratic.QuadraticEquationSolver.Complex;

public class QuadraticCategoryPartitionTest {

    private static final double DELTA = 0.000001;
    private QuadraticEquationSolver solver;
    private int sutCalls;

    @BeforeEach
    void setUp() {
        sutCalls = 0;
        solver = new QuadraticEquationSolver();
    }

    // TF1: Infinite solutions
    @Test
    void testTF1() {
        sutCalls++;
        assertThrows(IllegalArgumentException.class, () -> solver.solve(0, 0, 0));
    }

    // TF2: No solution
    @Test
    void testTF2() {
        sutCalls++;
        Complex[] roots = solver.solve(0, 0, 5);
        assertNotNull(roots);
        assertEquals(0, roots.length);
    }

    // TF3: Linear root = 0.0
    @Test
    void testTF3() {
        sutCalls++;
        Complex[] roots = solver.solve(0, 2, 0);
        assertNotNull(roots);
        assertEquals(1, roots.length);
        assertEquals(0.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
    }

    // TF4: Linear root = 2.0
    @Test
    void testTF4() {
        sutCalls++;
        Complex[] roots = solver.solve(0, 2, -4);
        assertNotNull(roots);
        assertEquals(1, roots.length);
        assertEquals(2.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
    }

    // TF5: a>0 , delta > 0, -> 2x^2 - 5x +2 = 0 distinct real roots (2.0, 0.5)
    @Test
    void testTF5() {
        sutCalls++;
        Complex[] roots = solver.solve(2, -5, 2);
        assertNotNull(roots);
        assertEquals(2, roots.length);
        assertEquals(2.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
        assertEquals(0.5, roots[1].getReal(), DELTA);
        assertEquals(0.0, roots[1].getImaginary(), DELTA);
        assertEquals("2.0", roots[0].toString());
        assertEquals("0.5", roots[1].toString());
        
    }

    // TF6: a>0, delta = 0, -> 2x^2 - 4x + 2 = 0 repeated real root (1.0)
    @Test
    void testTF6() {
        sutCalls++;
        Complex[] roots = solver.solve(2, -4, 2);
        assertNotNull(roots);
        assertEquals(1, roots.length);
        assertEquals(1.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
    }

    // TF7: a>0, delta < 0, -> 2x^2 + 4x + 10 = 0. 2 complex roots (-1.0 +/-2.0i)
    @Test
    void testTF7() {
        sutCalls++;
        Complex[] roots = solver.solve(2, 4, 10);
        assertNotNull(roots);
        assertEquals(2, roots.length);
        assertEquals(-1.0, roots[0].getReal(), DELTA);
        assertEquals(-1.0, roots[1].getReal(), DELTA);
        assertEquals(2.0, roots[0].getImaginary(), DELTA);
        assertEquals(-2.0, roots[1].getImaginary(), DELTA);
        assertEquals("-1.0 + 2.0i", roots[0].toString());
        assertEquals("-1.0 - 2.0i", roots[1].toString());
    }

    // TF8: 2 distinct real roots (-1.0, 3.0)
    @Test
    void testTF8() {
        sutCalls++;
        Complex[] roots = solver.solve(-1, 2, 3);
        assertNotNull(roots);
        assertEquals(2, roots.length);
        assertEquals(-1.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
        assertEquals(3.0, roots[1].getReal(), DELTA);
        assertEquals(0.0, roots[1].getImaginary(), DELTA);
    }

    // TF9: repeated real root (1.0)
    @Test
    void testTF9() {
        sutCalls++;
        Complex[] roots = solver.solve(-1, 2, -1);
        assertNotNull(roots);
        assertEquals(1, roots.length);
        assertEquals(1.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
    }

    // TF10: complex roots (0 +/- 1i)
    @Test
    void testTF10() {
        sutCalls++;
        Complex[] roots = solver.solve(-1, 0, -1);
        assertNotNull(roots);
        assertEquals(2, roots.length);
        assertEquals(0.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[1].getReal(), DELTA);
        assertEquals(1.0, Math.abs(roots[0].getImaginary()), DELTA);
        assertEquals(-roots[0].getImaginary(), roots[1].getImaginary(), DELTA);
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