package humaneval;

import humaneval.correct.CLOSEST_INTEGER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CLOSEST_INTEGERTest {

    @Test
    public void testClosestIntegerPositive() {
        assertEquals(10, CLOSEST_INTEGER.closest_integer("10"));
        assertEquals(15, CLOSEST_INTEGER.closest_integer("15.3"));
        // The implementation specifically checks for `.5` at the end of the string.
        // Let's align with how the implementation handles "14.5" vs "15.5".
        // Looking at the target implementation:
        // value.substring(value.length() - 2).equals(".5")
        // "14.5" ends with ".5" -> ceil(14.5) = 15
        assertEquals(15, CLOSEST_INTEGER.closest_integer("14.5"));
        assertEquals(16, CLOSEST_INTEGER.closest_integer("15.6"));
        assertEquals(16, CLOSEST_INTEGER.closest_integer("15.501"));
    }

    @Test
    public void testClosestIntegerNegative() {
        assertEquals(-10, CLOSEST_INTEGER.closest_integer("-10"));
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-15.3"));
        // Implementation: num > 0 ? (int)Math.ceil(num) : (int)Math.floor(num)
        // For "-14.5", floor(-14.5) = -15
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-14.5"));
        assertEquals(-16, CLOSEST_INTEGER.closest_integer("-15.6"));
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
        // "0.5" ends with ".5" -> ceil(0.5) = 1
        assertEquals(1, CLOSEST_INTEGER.closest_integer("0.5"));
        // "-0.5" ends with ".5" -> floor(-0.5) = -1
        assertEquals(-1, CLOSEST_INTEGER.closest_integer("-0.5"));
        // "1.5" ends with ".5" -> ceil(1.5) = 2
        assertEquals(2, CLOSEST_INTEGER.closest_integer("1.5"));
        // "-1.5" ends with ".5" -> floor(-1.5) = -2
        assertEquals(-2, CLOSEST_INTEGER.closest_integer("-1.5"));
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