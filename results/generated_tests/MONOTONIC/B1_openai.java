package humaneval;

import humaneval.correct.MONOTONIC;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MONOTONICTest {

    @Test
    void recognizesIncreasingSequences() {
        assertTrue(MONOTONIC.monotonic(new int[]{1, 2, 4, 20}));
        assertTrue(MONOTONIC.monotonic(new int[]{-10, -3, 0, 7}));
    }

    @Test
    void recognizesDecreasingSequences() {
        assertTrue(MONOTONIC.monotonic(new int[]{4, 1, 0, -10}));
        assertTrue(MONOTONIC.monotonic(new int[]{20, 4, 2, 1}));
    }

    @Test
    void recognizesSequencesWithEqualAdjacentValues() {
        assertTrue(MONOTONIC.monotonic(new int[]{1, 1, 2, 2}));
        assertTrue(MONOTONIC.monotonic(new int[]{5, 5, 3, 3}));
        assertTrue(MONOTONIC.monotonic(new int[]{2, 2, 2}));
    }

    @Test
    void rejectsSequencesThatAreNeitherIncreasingNorDecreasing() {
        assertFalse(MONOTONIC.monotonic(new int[]{1, 20, 4, 10}));
        assertFalse(MONOTONIC.monotonic(new int[]{1, 3, 2}));
        assertFalse(MONOTONIC.monotonic(new int[]{3, 1, 2}));
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        assertTrue(MONOTONIC.monotonic(new int[]{}));
        assertTrue(MONOTONIC.monotonic(new int[]{42}));
        assertTrue(MONOTONIC.monotonic(new int[]{0}));
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertTrue(MONOTONIC.monotonic(new int[]{
                Integer.MIN_VALUE, 0, Integer.MAX_VALUE
        }));
        assertTrue(MONOTONIC.monotonic(new int[]{
                Integer.MAX_VALUE, 0, Integer.MIN_VALUE
        }));
        assertFalse(MONOTONIC.monotonic(new int[]{
                Integer.MIN_VALUE, Integer.MAX_VALUE, 0
        }));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> MONOTONIC.monotonic(null));
    }
}