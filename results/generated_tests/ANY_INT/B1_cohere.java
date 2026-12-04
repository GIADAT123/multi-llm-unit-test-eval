package humaneval;

import humaneval.correct.ANY_INT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ANY_INTTest {

    @Test
    public void testAnyIntPositive() {
        assertTrue(ANY_INT.any_int(5, 2, 7));
        assertTrue(ANY_INT.any_int(3, -2, 1));
        assertTrue(ANY_INT.any_int(0, 0, 0));
        assertTrue(ANY_INT.any_int(1, 1, 2));
    }

    @Test
    public void testAnyIntNegative() {
        assertFalse(ANY_INT.any_int(3, 2, 2));
        assertFalse(ANY_INT.any_int(3.6, -2.2, 2));
        assertFalse(ANY_INT.any_int(1, 2, 3.5));
        assertFalse(ANY_INT.any_int(1, 2, 0));
    }

    @Test
    public void testBoundaryValues() {
        assertTrue(ANY_INT.any_int(Integer.MAX_VALUE, 0, Integer.MAX_VALUE));
        assertTrue(ANY_INT.any_int(Integer.MIN_VALUE, 0, Integer.MIN_VALUE));
        assertFalse(ANY_INT.any_int(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE));
        assertFalse(ANY_INT.any_int(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE));
    }

    @Test
    public void testEdgeCases() {
        assertTrue(ANY_INT.any_int(1, 1, 2));
        assertTrue(ANY_INT.any_int(2, 1, 1));
        assertTrue(ANY_INT.any_int(1, 2, 1));
    }

    @Test
    public void testEmptyNullInputs() {
        assertFalse(ANY_INT.any_int(0, 0, Double.NaN));
        assertFalse(ANY_INT.any_int(Double.NaN, 0, 0));
        assertFalse(ANY_INT.any_int(Double.POSITIVE_INFINITY, 0, 0));
        assertFalse(ANY_INT.any_int(0, Double.NEGATIVE_INFINITY, 0));
    }
}