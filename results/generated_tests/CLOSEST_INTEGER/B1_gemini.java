package humaneval;

import humaneval.correct.CLOSEST_INTEGER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CLOSEST_INTEGERTest {

    @Test
    public void testExactIntegerString() {
        assertEquals(10, CLOSEST_INTEGER.closest_integer("10"));
        assertEquals(0, CLOSEST_INTEGER.closest_integer("0"));
        assertEquals(-5, CLOSEST_INTEGER.closest_integer("-5"));
    }

    @Test
    public void testStandardRoundingDown() {
        assertEquals(15, CLOSEST_INTEGER.closest_integer("15.3"));
        assertEquals(14, CLOSEST_INTEGER.closest_integer("14.4"));
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-15.3"));
    }

    @Test
    public void testStandardRoundingUp() {
        assertEquals(16, CLOSEST_INTEGER.closest_integer("15.7"));
        assertEquals(-14, CLOSEST_INTEGER.closest_integer("-14.2"));
    }

    @Test
    public void testEquidistantAwayFromZeroPositive() {
        // 14.5 is equidistant from 14 and 15, round away from zero -> 15
        assertEquals(15, CLOSEST_INTEGER.closest_integer("14.5"));
    }

    @Test
    public void testEquidistantAwayFromZeroNegative() {
        // -14.5 is equidistant from -14 and -15, round away from zero -> -15
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-14.5"));
    }

    @Test
    public void testTrailingZeros() {
        assertEquals(15, CLOSEST_INTEGER.closest_integer("15.0"));
        assertEquals(15, CLOSEST_INTEGER.closest_integer("15.000"));
        assertEquals(-15, CLOSEST_INTEGER.closest_integer("-15.0"));
    }
}