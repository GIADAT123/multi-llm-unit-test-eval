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
        assertEquals("YES", INTERSECTION.intersection(new int[]{0, 5}, new int[]{0, 5}));
        assertEquals("YES", INTERSECTION.intersection(new int[]{-4, 3}, new int[]{-2, 5}));
        assertEquals("NO", INTERSECTION.intersection(new int[]{0, 6}, new int[]{0, 6}));
        assertEquals("NO", INTERSECTION.intersection(new int[]{-5, 5}, new int[]{-5, 5}));
    }

    @Test
    void handlesNegativeIntervalsAndMixedSigns() {
        assertEquals("YES", INTERSECTION.intersection(new int[]{-10, -3}, new int[]{-8, 2}));
        assertEquals("NO", INTERSECTION.intersection(new int[]{-8, -4}, new int[]{-3, 1}));
        assertEquals("YES", INTERSECTION.intersection(new int[]{-2, 4}, new int[]{0, 5}));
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
}