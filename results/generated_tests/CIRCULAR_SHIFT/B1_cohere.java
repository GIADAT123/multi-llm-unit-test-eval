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
    public void testCircularShiftLargeShift() {
        assertEquals("12", CIRCULAR_SHIFT.circular_shift(12, 2));
    }

    @Test
    public void testCircularShiftBoundary() {
        assertEquals("12", CIRCULAR_SHIFT.circular_shift(12, 12));
    }

    @Test
    public void testCircularShiftEdgeCase() {
        assertEquals("1", CIRCULAR_SHIFT.circular_shift(1, 1));
    }

    @Test
    public void testCircularShiftNegative() {
        assertEquals("21", CIRCULAR_SHIFT.circular_shift(-12, 1));
    }

    @Test
    public void testCircularShiftZero() {
        assertEquals("0", CIRCULAR_SHIFT.circular_shift(0, 1));
    }

    @Test
    public void testCircularShiftLargeNumber() {
        assertEquals("123456789", CIRCULAR_SHIFT.circular_shift(123456789, 9));
    }

    @Test
    public void testCircularShiftEmptyInput() {
        assertEquals("", CIRCULAR_SHIFT.circular_shift(0, 0));
    }
}