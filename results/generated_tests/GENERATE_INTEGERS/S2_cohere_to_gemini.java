package humaneval;

import humaneval.correct.GENERATE_INTEGERS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

public class GENERATE_INTEGERSTest {

    @Test
    public void testGenerateIntegersNormalAndReversed() {
        // Normal order: generate_integers(2, 8) => [2, 4, 6, 8]
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 4, 6, 8));
        assertEquals(expected, GENERATE_INTEGERS.generate_integers(2, 8));

        // Reversed order: generate_integers(8, 2) => [2, 4, 6, 8]
        assertEquals(expected, GENERATE_INTEGERS.generate_integers(8, 2));
    }

    @Test
    public void testGenerateIntegersBoundaryValues() {
        // Single element boundaries within [2, 8]
        assertEquals(new ArrayList<>(Arrays.asList(2)), GENERATE_INTEGERS.generate_integers(2, 2));
        assertEquals(new ArrayList<>(Arrays.asList(8)), GENERATE_INTEGERS.generate_integers(8, 8));

        // Range where only one even number is inside [2, 8]
        assertEquals(new ArrayList<>(Arrays.asList(8)), GENERATE_INTEGERS.generate_integers(7, 8));
        assertEquals(new ArrayList<>(Arrays.asList(2)), GENERATE_INTEGERS.generate_integers(2, 3));
    }

    @Test
    public void testGenerateIntegersOutOfRange() {
        // Edge case: a and b are not in the range [2, 8]
        assertTrue(GENERATE_INTEGERS.generate_integers(10, 14).isEmpty());
        assertTrue(GENERATE_INTEGERS.generate_integers(10, 10).isEmpty());
    }

    @Test
    public void testGenerateIntegersNegativeNumbers() {
        // Negative numbers should result in empty list based on implementation logic Math.max(2, ...)
        assertTrue(GENERATE_INTEGERS.generate_integers(-2, -8).isEmpty());
        assertTrue(GENERATE_INTEGERS.generate_integers(-8, -2).isEmpty());
    }

    @Test
    public void testGenerateIntegersZeroAndMixed() {
        // Zero inputs
        assertTrue(GENERATE_INTEGERS.generate_integers(0, 0).isEmpty());

        // Mixed inputs spanning outside and inside [2, 8]
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 4, 6, 8));
        assertEquals(expected, GENERATE_INTEGERS.generate_integers(0, 8));
        assertEquals(expected, GENERATE_INTEGERS.generate_integers(2, 10));
    }
}