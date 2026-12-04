package humaneval;

import humaneval.correct.DIGITS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DIGITSTest {

    @Test
    void returnsTheOnlyOddDigit() {
        assertEquals(1, DIGITS.digits(1));
        assertEquals(3, DIGITS.digits(3));
        assertEquals(9, DIGITS.digits(9));
    }

    @Test
    void multipliesAllOddDigits() {
        assertEquals(15, DIGITS.digits(235));
        assertEquals(21, DIGITS.digits(137));
        assertEquals(1, DIGITS.digits(111));
    }

    @Test
    void ignoresEvenDigits() {
        assertEquals(3, DIGITS.digits(203));
        assertEquals(15, DIGITS.digits(2053));
        assertEquals(1, DIGITS.digits(10208));
    }

    @Test
    void returnsZeroWhenAllDigitsAreEven() {
        assertEquals(0, DIGITS.digits(4));
        assertEquals(0, DIGITS.digits(2468));
        assertEquals(0, DIGITS.digits(8));
    }

    @Test
    void handlesZero() {
        assertEquals(0, DIGITS.digits(0));
    }

    @Test
    void handlesPositiveIntegerBoundaryValues() {
        assertEquals(1, DIGITS.digits(1));
        assertEquals(9, DIGITS.digits(9));
        // Integer.MAX_VALUE is 2147483647.
        // Its digits are 2, 1, 4, 7, 4, 8, 3, 6, 4, 7.
        // The odd digits are 1, 7, 3, 7.
        // Product = 1 * 7 * 3 * 7 = 147.
        assertEquals(147, DIGITS.digits(Integer.MAX_VALUE));
    }

    @Test
    void negativeNumbersAreOutsideTheSpecifiedDomain() {
        // The specification only defines behavior for positive integers.
        // The implementation's loop does not execute for negative inputs.
        assertEquals(0, DIGITS.digits(-1));
        assertEquals(0, DIGITS.digits(Integer.MIN_VALUE));
    }
}