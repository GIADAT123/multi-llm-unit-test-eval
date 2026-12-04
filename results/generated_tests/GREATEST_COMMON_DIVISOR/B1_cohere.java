package humaneval;

import humaneval.correct.GREATEST_COMMON_DIVISOR;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GREATEST_COMMON_DIVISORTest {

    @Test
    public void testGreatestCommonDivisor() {
        GREATEST_COMMON_DIVISOR gcd = new GREATEST_COMMON_DIVISOR();

        // Normal cases
        assertEquals(1, gcd.greatest_common_divisor(10, 5));
        assertEquals(15, gcd.greatest_common_divisor(30, 15));
        assertEquals(1, gcd.greatest_common_divisor(1, 1));

        // Boundary values
        assertEquals(1, gcd.greatest_common_divisor(Integer.MAX_VALUE, Integer.MAX_VALUE));
        assertEquals(1, gcd.greatest_common_divisor(Integer.MIN_VALUE, Integer.MIN_VALUE));

        // Edge cases
        assertEquals(0, gcd.greatest_common_divisor(10, 0));
        assertEquals(0, gcd.greatest_common_divisor(0, 10));
        assertEquals(0, gcd.greatest_common_divisor(0, 0));

        // Negative numbers
        assertEquals(1, gcd.greatest_common_divisor(-10, -5));
        assertEquals(1, gcd.greatest_common_divisor(-10, 5));
        assertEquals(1, gcd.greatest_common_divisor(10, -5));
        assertEquals(1, gcd.greatest_common_divisor(-10, 0));
        assertEquals(0, gcd.greatest_common_divisor(-10, -10));
    }
}