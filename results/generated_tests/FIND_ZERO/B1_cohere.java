package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.FIND_ZERO;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

public class FIND_ZEROTest {

    @Test
    public void testPoly() {
        List<Double> xs = Arrays.asList(2.0, 3.0, 4.0);
        double x = 1.5;
        double expected = 17.75;
        double actual = FIND_ZERO.poly(xs, x);
        assertEquals(expected, actual, 1e-10);
    }

    @Test
    public void testFindZeroNormalCase() {
        List<Double> xs = Arrays.asList(2.0, 3.0, 4.0);
        double expected = 0.0;
        double actual = FIND_ZERO.find_zero(xs);
        assertEquals(expected, actual, 1e-10);
    }

    @Test
    public void testFindZeroBoundaryValues() {
        List<Double> xs = Arrays.asList(1.0, 0.0, -1.0);
        double expected = 0.0;
        double actual = FIND_ZERO.find_zero(xs);
        assertEquals(expected, actual, 1e-10);
    }

    @Test
    public void testFindZeroEdgeCase() {
        List<Double> xs = Arrays.asList(1.0, 0.0, 0.0, 0.0, 1.0);
        double expected = 0.0;
        double actual = FIND_ZERO.find_zero(xs);
        assertEquals(expected, actual, 1e-10);
    }

    @Test
    public void testFindZeroEmptyInput() {
        List<Double> xs = Arrays.asList();
        assertThrows(ArithmeticException.class, () -> FIND_ZERO.find_zero(xs));
    }

    @Test
    public void testFindZeroNullInput() {
        List<Double> xs = null;
        assertThrows(NullPointerException.class, () -> FIND_ZERO.find_zero(xs));
    }

    @Test
    public void testFindZeroNegativeNumbers() {
        List<Double> xs = Arrays.asList(-2.0, -3.0, -4.0);
        double expected = 0.0;
        double actual = FIND_ZERO.find_zero(xs);
        assertEquals(expected, actual, 1e-10);
    }
}