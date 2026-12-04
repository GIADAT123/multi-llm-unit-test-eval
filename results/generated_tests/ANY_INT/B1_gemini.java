package humaneval;

import humaneval.correct.ANY_INT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ANY_INTTest {

    @Test
    public void testExample1() {
        // any_int(5, 2, 7) ➞ True (5 + 2 == 7, all are integers)
        assertTrue(ANY_INT.any_int(5.0, 2.0, 7.0));
    }

    @Test
    public void testExample2() {
        // any_int(3, 2, 2) ➞ False (no number equals sum of other two)
        assertFalse(ANY_INT.any_int(3.0, 2.0, 2.0));
    }

    @Test
    public void testExample3() {
        // any_int(3, -2, 1) ➞ True (3 + (-2) == 1, all are integers)
        assertTrue(ANY_INT.any_int(3.0, -2.0, 1.0));
    }

    @Test
    public void testExample4() {
        // any_int(3.6, -2.2, 2) ➞ False (not all numbers can be converted to integers)
        assertFalse(ANY_INT.any_int(3.6, -2.2, 2.0));
    }

    @Test
    public void testOtherSumCombinations() {
        // Test x + z == y case
        assertTrue(ANY_INT.any_int(2.0, 7.0, 5.0));

        // Test y + z == x case
        assertTrue(ANY_INT.any_int(7.0, 2.0, 5.0));
    }

    @Test
    public void testNonIntegerDoubles() {
        // Numbers with fractional parts that equal sum mathematically, but fail integer conversion check
        assertFalse(ANY_INT.any_int(5.0, 2.5, 7.5));
        assertFalse(ANY_INT.any_int(1.0, 1.0, 2.5));
    }

    @Test
    public void testZeroValues() {
        // Zeros are valid integers
        assertTrue(ANY_INT.any_int(0.0, 0.0, 0.0));
        assertTrue(ANY_INT.any_int(5.0, 0.0, 5.0));
        assertFalse(ANY_INT.any_int(5.0, 1.0, 0.0));
    }

    @Test
    public void testNegativeIntegers() {
        // Negative integers summing up correctly
        assertTrue(ANY_INT.any_int(-5.0, -2.0, -7.0));
        assertTrue(ANY_INT.any_int(-3.0, 5.0, 2.0));
    }
}