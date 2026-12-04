package humaneval;

import humaneval.correct.CLOSEST_INTEGER;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CLOSEST_INTEGERTest {

    @Test
    void roundsWholeNumbersAndOrdinaryFractions() {
        assertEquals(10, CLOSEST_INTEGER.closest_integer("10"));
        assertEquals(15, CLOSEST_INTEGER.closest_integer("15.3"));
        assertEquals(16, CLOSEST_INTEGER.closest_integer("15.7"));
        assertEquals(0, CLOSEST_INTEGER.closest_integer("0.2"));
        assertEquals(1, CLOSEST_INTEGER.closest_integer("0.8"));
    }

    @Test
    void roundsHalfwayValuesAwayFromZero() {
        assertEquals(15, CLOSEST_INTEGER.closest_integer("14.5"));
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-14.5"));
        assertEquals(1, CLOSEST_INTEGER.closest_integer("0.5"));
        assertEquals(-1, CLOSEST_INTEGER.closest_integer("-0.5"));
        assertEquals(3, CLOSEST_INTEGER.closest_integer("2.5"));
        assertEquals(-3, CLOSEST_INTEGER.closest_integer("-2.5"));
    }

    @Test
    void roundsNegativeFractionsToTheNearestInteger() {
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-15.3"));
        assertEquals(-16, CLOSEST_INTEGER.closest_integer("-15.7"));
        assertEquals(0, CLOSEST_INTEGER.closest_integer("-0.2"));
        assertEquals(-1, CLOSEST_INTEGER.closest_integer("-0.8"));
    }

    @Test
    void handlesTrailingZerosAndDecimalBoundaries() {
        assertEquals(15, CLOSEST_INTEGER.closest_integer("15.0"));
        assertEquals(15, CLOSEST_INTEGER.closest_integer("14.500"));
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-14.500"));
        assertEquals(0, CLOSEST_INTEGER.closest_integer("0.0"));
        assertEquals(1, CLOSEST_INTEGER.closest_integer("0.5000"));
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertEquals(Integer.MAX_VALUE, CLOSEST_INTEGER.closest_integer("2147483647"));
        assertEquals(Integer.MIN_VALUE, CLOSEST_INTEGER.closest_integer("-2147483648"));
    }

    @Test
    void emptyInputThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class,
                () -> CLOSEST_INTEGER.closest_integer(""));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> CLOSEST_INTEGER.closest_integer(null));
    }
}