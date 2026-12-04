package humaneval;

import humaneval.correct.CIRCULAR_SHIFT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CIRCULAR_SHIFTTest {

    @Test
    public void testNormalShift1() {
        // Example from docstring: circular_shift(12, 1) -> "21"
        assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 1));
    }

    @Test
    public void testNormalShift2() {
        // Example from docstring: circular_shift(12, 2) -> "12"
        assertEquals("12", CIRCULAR_SHIFT.circular_shift(12, 2));
    }

    @Test
    public void testShiftEqualsLength() {
        // Shift equals number of digits (e.g., length 3, shift 3) -> "123"
        assertEquals("123", CIRCULAR_SHIFT.circular_shift(123, 3));
    }

    @Test
    public void testShiftGreaterThanLength() {
        // If shift > number of digits, return digits reversed.
        // circular_shift(12, 3) where length is 2 -> "21"
        assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 3));
    }

    @Test
    public void testSingleDigitNumberNormalShift() {
        // Single digit, shift 1 -> "5"
        assertEquals("5", CIRCULAR_SHIFT.circular_shift(5, 1));
    }

    @Test
    public void testSingleDigitNumberLargeShift() {
        // Single digit, shift 2 (greater than length 1) -> reversed "5" -> "5"
        assertEquals("5", CIRCULAR_SHIFT.circular_shift(5, 2));
    }

    @Test
    public void testZeroValue() {
        // Zero as input, length 1, shift 1 -> "0"
        assertEquals("0", CIRCULAR_SHIFT.circular_shift(0, 1));
    }

    @Test
    public void testNegativeNumber() {
        // Negative numbers convert to string with '-' (e.g., "-12" has length 3)
        // shift 1: last char '2', followed by "-1" -> "2-1"
        assertEquals("2-1", CIRCULAR_SHIFT.circular_shift(-12, 1));
    }

    @Test
    public void testNegativeNumberLargeShift() {
        // negative number "-12" (length 3), shift 4 -> reversed -> "21-"
        assertEquals("21-", CIRCULAR_SHIFT.circular_shift(-12, 4));
    }

    @Test
    public void testLargerNumberShift() {
        // 12345, shift 2 -> "45" + "123" = "45123"
        assertEquals("45123", CIRCULAR_SHIFT.circular_shift(12345, 2));
    }
}