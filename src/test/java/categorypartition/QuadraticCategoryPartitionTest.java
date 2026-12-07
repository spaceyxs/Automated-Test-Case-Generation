package categorypartition;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import quadratic.QuadraticEquationSolver;
import quadratic.QuadraticEquationSolver.Complex;

public class QuadraticCategoryPartitionTest {

    private static final double DELTA = 0.000001;
    private QuadraticEquationSolver solver;

    @BeforeEach
    void setUp() {
        solver = new QuadraticEquationSolver();
    }

    // TF1: Infinite solutions
    @Test
    void testTF1() {
        assertThrows(IllegalArgumentException.class, () -> solver.solve(0, 0, 0));
    }

    // TF2: No solution
    @Test
    void testTF2() {
        Complex[] roots = solver.solve(0, 0, 5);
        assertNotNull(roots);
        assertEquals(0, roots.length);
    }

    // TF3: Linear root = 0.0
    @Test
    void testTF3() {
        Complex[] roots = solver.solve(0, 2, 0);
        assertNotNull(roots);
        assertEquals(1, roots.length);
        assertEquals(0.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
    }

    // TF4: Linear root = 2.0
    @Test
    void testTF4() {
        Complex[] roots = solver.solve(0, 2, -4);
        assertNotNull(roots);
        assertEquals(1, roots.length);
        assertEquals(2.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
    }

    // TF5: 2 distinct real roots (2.0, 1.0)
    @Test
    void testTF5() {
        Complex[] roots = solver.solve(1, -3, 2);
        assertNotNull(roots);
        assertEquals(2, roots.length);
        assertEquals(2.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
        assertEquals(1.0, roots[1].getReal(), DELTA);
        assertEquals(0.0, roots[1].getImaginary(), DELTA);
    }

    // TF6: repeated real root (1.0)
    @Test
    void testTF6() {
        Complex[] roots = solver.solve(1, -2, 1);
        assertNotNull(roots);
        assertEquals(1, roots.length);
        assertEquals(1.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
    }

    // TF7: 2 complex roots (0 +/- 1i)
    @Test
    void testTF7() {
        Complex[] roots = solver.solve(1, 0, 1);
        assertNotNull(roots);
        assertEquals(2, roots.length);
        assertEquals(0.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[1].getReal(), DELTA);
        assertEquals(1.0, Math.abs(roots[0].getImaginary()), DELTA);
        assertEquals(-roots[0].getImaginary(), roots[1].getImaginary(), DELTA);
    }

    // TF8: 2 distinct real roots (-1.0, 3.0)
    @Test
    void testTF8() {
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
        Complex[] roots = solver.solve(-1, 2, -1);
        assertNotNull(roots);
        assertEquals(1, roots.length);
        assertEquals(1.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[0].getImaginary(), DELTA);
    }

    // TF10: complex roots (0 +/- 1i)
    @Test
    void testTF10() {
        Complex[] roots = solver.solve(-1, 0, -1);
        assertNotNull(roots);
        assertEquals(2, roots.length);
        assertEquals(0.0, roots[0].getReal(), DELTA);
        assertEquals(0.0, roots[1].getReal(), DELTA);
        assertEquals(1.0, Math.abs(roots[0].getImaginary()), DELTA);
        assertEquals(-roots[0].getImaginary(), roots[1].getImaginary(), DELTA);
    }
}