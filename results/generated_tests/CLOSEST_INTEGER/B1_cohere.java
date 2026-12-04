package humaneval;

import humaneval.correct.CLOSEST_INTEGER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CLOSEST_INTEGERTest {

    @Test
    public void testClosestIntegerPositive() {
        assertEquals(10, CLOSEST_INTEGER.closest_integer("10"));
        assertEquals(15, CLOSEST_INTEGER.closest_integer("15.3"));
        assertEquals(15, CLOSEST_INTEGER.closest_integer("15.5"));
        assertEquals(15, CLOSEST_INTEGER.closest_integer("15.500"));
        assertEquals(16, CLOSEST_INTEGER.closest_integer("15.501"));
    }

    @Test
    public void testClosestIntegerNegative() {
        assertEquals(-10, CLOSEST_INTEGER.closest_integer("-10"));
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-15.3"));
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-15.5"));
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-15.500"));
        assertEquals(-16, CLOSEST_INTEGER.closest_integer("-15.501"));
    }

    @Test
    public void testClosestIntegerBoundary() {
        assertEquals(0, CLOSEST_INTEGER.closest_integer("0"));
        assertEquals(0, CLOSEST_INTEGER.closest_integer("0.0"));
        assertEquals(0, CLOSEST_INTEGER.closest_integer("0.00"));
        assertEquals(0, CLOSEST_INTEGER.closest_integer("0.000"));
    }

    @Test
    public void testClosestIntegerEdgeCases() {
        assertEquals(1, CLOSEST_INTEGER.closest_integer("0.5"));
        assertEquals(-1, CLOSEST_INTEGER.closest_integer("-0.5"));
        assertEquals(1, CLOSEST_INTEGER.closest_integer("1.5"));
        assertEquals(-1, CLOSEST_INTEGER.closest_integer("-1.5"));
    }

    @Test
    public void testClosestIntegerEmptyInput() {
        assertThrows(NumberFormatException.class, () -> CLOSEST_INTEGER.closest_integer(""));
    }

    @Test
    public void testClosestIntegerNullInput() {
        assertThrows(NullPointerException.class, () -> CLOSEST_INTEGER.closest_integer(null));
    }
}