package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import humaneval.correct.CIRCULAR_SHIFT;
import org.junit.jupiter.api.Test;

public class CIRCULAR_SHIFTTest {

    @Test
    public void testCircularShiftPositive() {
        assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 1));
    }

    @Test
    public void testCircularShiftRightByTwo() {
        assertEquals("312", CIRCULAR_SHIFT.circular_shift(123, 2));
    }

    @Test
    public void testCircularShiftLargeShiftReversal() {
        // shift (3) > number of digits (2), so digits should be reversed ("12" -> "21")
        assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 3));
    }

    @Test
    public void testCircularShiftBoundaryEqualShift() {
        // shift (2) == number of digits (2), handled by the else branch: 
        // s.substring(2-2) + s.substring(0, 2-2) -> s.substring(0) + "" -> "12"
        assertEquals("12", CIRCULAR_SHIFT.circular_shift(12, 2));
    }

    @Test
    public void testCircularShiftSingleDigit() {
        assertEquals("1", CIRCULAR_SHIFT.circular_shift(1, 1));
    }

    @Test
    public void testCircularShiftSingleDigitLargeShift() {
        // shift (2) > length (1), returns reversed string ("5" reversed is "5")
        assertEquals("5", CIRCULAR_SHIFT.circular_shift(5, 2));
    }

    @Test
    public void testCircularShiftZero() {
        // input 0 becomes string "0" (length 1), shift 1 equals length -> "0"
        assertEquals("0", CIRCULAR_SHIFT.circular_shift(0, 1));
    }

    @Test
    public void testCircularShiftZeroLargeShift() {
        // shift 2 > length 1 -> reversed "0"
        assertEquals("0", CIRCULAR_SHIFT.circular_shift(0, 2));
    }

    @Test
    public void testCircularShiftLargeNumber() {
        assertEquals("912345678", CIRCULAR_SHIFT.circular_shift(123456789, 1));
    }
}