package humaneval;

import humaneval.correct.GREATEST_COMMON_DIVISOR;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GREATEST_COMMON_DIVISORTest {

    @Test
    void computesGreatestCommonDivisorForPositiveNumbers() {
        assertEquals(6, GREATEST_COMMON_DIVISOR.greatest_common_divisor(54, 24));
        assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(17, 13));
        assertEquals(12, GREATEST_COMMON_DIVISOR.greatest_common_divisor(12, 36));
    }

    @Test
    void handlesZeroArguments() {
        assertEquals(7, GREATEST_COMMON_DIVISOR.greatest_common_divisor(7, 0));
        assertEquals(0, GREATEST_COMMON_DIVISOR.greatest_common_divisor(0, 0));
        assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(0, 5));
    }

    @Test
    void handlesNegativeNumbersAccordingToImplementation() {
        assertEquals(-7, GREATEST_COMMON_DIVISOR.greatest_common_divisor(-7, 0));
        assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(-5, 5));
        assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(5, -5));
        assertEquals(-5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(-5, -5));
    }

    @Test
    void handlesIntegerBoundaries() {
        assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(Integer.MAX_VALUE, 1));
        assertEquals(Integer.MAX_VALUE,
                GREATEST_COMMON_DIVISOR.greatest_common_divisor(Integer.MAX_VALUE, 0));
        assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(Integer.MIN_VALUE, 1));
        assertEquals(Integer.MIN_VALUE,
                GREATEST_COMMON_DIVISOR.greatest_common_divisor(Integer.MIN_VALUE, 0));
    }
}