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

    @Test
    public void testBoundaryConditionsAndEdgeCases() {
        // Targets ConditionalsBoundaryMutator on length checks (e.g. length >= 2, length > 0)
        // A single-character string representing a number
        assertEquals(5, CLOSEST_INTEGER.closest_integer("5"));
        
        // A string with length < 2 containing no decimal point
        assertEquals(7, CLOSEST_INTEGER.closest_integer("7"));

        // A string ending with .5 but with length == 2 (e.g., ".5") to test length >= 2 boundary
        // Note: according to the logic, ".5" -> num = 0.5, num > 0 ? ceil(0.5) (1) : floor(0.5) (0) -> 1
        assertEquals(1, CLOSEST_INTEGER.closest_integer(".5"));

        // A string with length < 2 where length > 0 condition is explicitly exercised
        assertEquals(3, CLOSEST_INTEGER.closest_integer("3"));
    }
}