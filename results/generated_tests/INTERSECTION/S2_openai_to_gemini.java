package humaneval;

import humaneval.correct.INTERSECTION;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class INTERSECTIONTest {

    @Test
    void returnsNoForSampleCasesWithNonPrimeIntersectionLengths() {
        assertEquals("NO", INTERSECTION.intersection(new int[]{1, 2}, new int[]{2, 3}));
        assertEquals("NO", INTERSECTION.intersection(new int[]{-1, 1}, new int[]{0, 4}));
        assertEquals("NO", INTERSECTION.intersection(new int[]{1, 3}, new int[]{2, 4}));
    }

    @Test
    void returnsYesForSampleCaseWithPrimeIntersectionLength() {
        assertEquals("YES", INTERSECTION.intersection(new int[]{-3, -1}, new int[]{-5, 5}));
    }

    @Test
    void handlesDisjointAndTouchingIntervals() {
        assertEquals("NO", INTERSECTION.intersection(new int[]{1, 2}, new int[]{3, 5}));
        assertEquals("NO", INTERSECTION.intersection(new int[]{1, 2}, new int[]{2, 4}));
        assertEquals("NO", INTERSECTION.intersection(new int[]{3, 5}, new int[]{1, 2}));
    }

    @Test
    void handlesSinglePointAndUnitLengthIntersections() {
        assertEquals("NO", INTERSECTION.intersection(new int[]{4, 4}, new int[]{4, 7}));
        assertEquals("NO", INTERSECTION.intersection(new int[]{1, 3}, new int[]{2, 5}));
    }

    @Test
    void recognizesPrimeAndCompositeIntersectionLengths() {
        // [0, 5] and [0, 5] intersect at [0, 5], length = 5 - 0 = 5 (Prime -> YES)
        assertEquals("YES", INTERSECTION.intersection(new int[]{0, 5}, new int[]{0, 5}));
        // [-4, 3] and [-2, 5] intersect at [-2, 3], length = 3 - (-2) = 5 (Prime -> YES)
        assertEquals("YES", INTERSECTION.intersection(new int[]{-4, 3}, new int[]{-2, 5}));
        // [0, 6] and [0, 6] intersect at [0, 6], length = 6 - 0 = 6 (Composite -> NO)
        assertEquals("NO", INTERSECTION.intersection(new int[]{0, 6}, new int[]{0, 6}));
        // [-5, 5] and [-5, 5] intersect at [-5, 5], length = 5 - (-5) = 10 (Composite -> NO)
        assertEquals("NO", INTERSECTION.intersection(new int[]{-5, 5}, new int[]{-5, 5}));
    }

    @Test
    void handlesNegativeIntervalsAndMixedSigns() {
        // [-10, -3] and [-8, 2] intersect at [-8, -3], length = -3 - (-8) = 5 (Prime -> YES)
        assertEquals("YES", INTERSECTION.intersection(new int[]{-10, -3}, new int[]{-8, 2}));
        assertEquals("NO", INTERSECTION.intersection(new int[]{-8, -4}, new int[]{-3, 1}));
        // [-2, 4] and [0, 5] intersect at [0, 4], length = 4 - 0 = 4 (Composite -> NO)
        assertEquals("NO", INTERSECTION.intersection(new int[]{-2, 4}, new int[]{0, 5}));
    }

    @Test
    void handlesIntervalsWithIntegerEndpoints() {
        assertEquals("NO", INTERSECTION.intersection(
                new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE},
                new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
        assertEquals("NO", INTERSECTION.intersection(
                new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE},
                new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
    }

    @Test
    void rejectsNullAndMalformedInputs() {
        assertThrows(NullPointerException.class,
                () -> INTERSECTION.intersection(null, new int[]{0, 2}));
        assertThrows(NullPointerException.class,
                () -> INTERSECTION.intersection(new int[]{0, 2}, null));
        assertThrows(ArrayIndexOutOfBoundsException.class,
                () -> INTERSECTION.intersection(new int[0], new int[]{0, 2}));
        assertThrows(ArrayIndexOutOfBoundsException.class,
                () -> INTERSECTION.intersection(new int[]{0, 2}, new int[]{1}));
    }

    @Test
    void testIsPrimeDirectly() {
        assertFalse(INTERSECTION.is_prime(0));
        assertFalse(INTERSECTION.is_prime(1));
        assertTrue(INTERSECTION.is_prime(2));
        assertTrue(INTERSECTION.is_prime(3));
        assertFalse(INTERSECTION.is_prime(4));
        assertTrue(INTERSECTION.is_prime(5));
        assertFalse(INTERSECTION.is_prime(9));
    }
}