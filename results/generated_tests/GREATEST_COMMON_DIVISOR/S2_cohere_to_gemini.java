package humaneval;

import humaneval.correct.GREATEST_COMMON_DIVISOR;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GREATEST_COMMON_DIVISORTest {

    @Test
    public void testGreatestCommonDivisor() {
        // Normal cases
        assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(10, 5));
        assertEquals(15, GREATEST_COMMON_DIVISOR.greatest_common_divisor(30, 15));
        assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(1, 1));
        assertEquals(3, GREATEST_COMMON_DIVISOR.greatest_common_divisor(3, 7));
        assertEquals(3, GREATEST_COMMON_DIVISOR.greatest_common_divisor(7, 3));

        // Boundary values & Large numbers
        assertEquals(Integer.MAX_VALUE, GREATEST_COMMON_DIVISOR.greatest_common_divisor(Integer.MAX_VALUE, Integer.MAX_VALUE));

        // Edge cases where b is 0 (loop doesn't run)
        assertEquals(10, GREATEST_COMMON_DIVISOR.greatest_common_divisor(10, 0));
        assertEquals(0, GREATEST_COMMON_DIVISOR.greatest_common_divisor(0, 0));
    }
}