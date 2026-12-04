package humaneval;

import humaneval.correct.CIRCULAR_SHIFT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CIRCULAR_SHIFTTest {

    @Test
    void shiftsDigitsRightByRequestedAmount() {
        assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 1));
        assertEquals("312", CIRCULAR_SHIFT.circular_shift(123, 1));
        assertEquals("231", CIRCULAR_SHIFT.circular_shift(123, 2));
        assertEquals("123", CIRCULAR_SHIFT.circular_shift(123, 3));
    }

    @Test
    void handlesZeroAndSingleDigitValues() {
        assertEquals("0", CIRCULAR_SHIFT.circular_shift(0, 0));
        assertEquals("0", CIRCULAR_SHIFT.circular_shift(0, 1));
        assertEquals("7", CIRCULAR_SHIFT.circular_shift(7, 0));
        assertEquals("7", CIRCULAR_SHIFT.circular_shift(7, 1));
    }

    @Test
    void reversesDigitsWhenShiftExceedsDigitCount() {
        assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 3));
        assertEquals("321", CIRCULAR_SHIFT.circular_shift(123, 4));
        assertEquals("1", CIRCULAR_SHIFT.circular_shift(1, 2));
    }

    @Test
    void handlesNegativeShiftAccordingToStringOperation() {
        assertEquals("12", CIRCULAR_SHIFT.circular_shift(12, -1));
        assertEquals("123", CIRCULAR_SHIFT.circular_shift(123, -1));
    }

    @Test
    void handlesNegativeNumbersAsTheirStringRepresentation() {
        assertEquals("-21", CIRCULAR_SHIFT.circular_shift(-12, 1));
        assertEquals("2-1", CIRCULAR_SHIFT.circular_shift(-12, 2));
        assertEquals("1-2", CIRCULAR_SHIFT.circular_shift(-12, 3));
        assertEquals("21-", CIRCULAR_SHIFT.circular_shift(-12, 4));
    }
}