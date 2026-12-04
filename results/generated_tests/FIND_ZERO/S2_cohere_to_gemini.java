package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import humaneval.correct.FIND_ZERO;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

public class FIND_ZEROTest {

    @Test
    public void testPoly() {
        // Polynomial: f(x) = 2.0 + 3.0*x + 4.0*x^2
        // For x = 1.5: 2.0 + 3.0*(1.5) + 4.0*(2.25) = 2.0 + 4.5 + 9.0 = 15.5
        List<Double> xs = Arrays.asList(2.0, 3.0, 4.0);
        double x = 1.5;
        double expected = 15.5;
        double actual = FIND_ZERO.poly(xs, x);
        assertEquals(expected, actual, 1e-10);
    }

    @Test
    public void testFindZeroNormalCase() {
        // Polynomial with an actual root: f(x) = -3.0 + 2.0 * x (root at x = 1.5)
        List<Double> xs = Arrays.asList(-3.0, 2.0);
        double actual = FIND_ZERO.find_zero(xs);
        assertEquals(1.5, actual, 1e-4);
        // Verify that the polynomial evaluates close to 0 at the returned zero
        assertEquals(0.0, FIND_ZERO.poly(xs, actual), 1e-4);
    }

    @Test
    public void testFindZeroBoundaryValues() {
        // Polynomial: f(x) = -1.0 + 1.0 * x (root at x = 1.0)
        List<Double> xs = Arrays.asList(-1.0, 1.0);
        double actual = FIND_ZERO.find_zero(xs);
        assertEquals(1.0, actual, 1e-4);
        assertEquals(0.0, FIND_ZERO.poly(xs, actual), 1e-4);
    }

    @Test
    public void testFindZeroEdgeCase() {
        // Polynomial: f(x) = -1.0 + x^2 (root at x = 1.0 or -1.0)
        List<Double> xs = Arrays.asList(-1.0, 0.0, 1.0);
        double actual = FIND_ZERO.find_zero(xs);
        assertEquals(0.0, FIND_ZERO.poly(xs, actual), 1e-4);
    }

    @Test
    public void testFindZeroEmptyInput() {
        // Based on implementation, empty list returns 0.0 because poly(xs, begin) is always 0.0,
        // causing the loop condition (0.0 * 0.0 > 0) to be false immediately, returning begin (-1.0).
        List<Double> xs = Arrays.asList();
        double actual = FIND_ZERO.find_zero(xs);
        assertEquals(-1.0, actual, 1e-10);
    }

    @Test
    public void testFindZeroNullInput() {
        // Passing null will cause a NullPointerException in poly method when xs.size() is called.
        boolean thrown = false;
        try {
            FIND_ZERO.find_zero(null);
        } catch (NullPointerException e) {
            thrown = true;
        }
        assertTrue(thrown);
    }

    @Test
    public void testFindZeroNegativeNumbers() {
        // Polynomial: f(x) = 3.0 - 2.0 * x (root at x = 1.5)
        List<Double> xs = Arrays.asList(3.0, -2.0);
        double actual = FIND_ZERO.find_zero(xs);
        assertEquals(1.5, actual, 1e-4);
        assertEquals(0.0, FIND_ZERO.poly(xs, actual), 1e-4);
    }
}