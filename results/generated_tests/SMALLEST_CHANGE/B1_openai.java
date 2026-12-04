package humaneval;

import humaneval.correct.SMALLEST_CHANGE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SMALLEST_CHANGETest {

    @Test
    void countsMismatchedPairs() {
        assertEquals(4, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 5, 4, 7, 9, 6}));
        assertEquals(1, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 4, 3, 2, 2}));
        assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 2, 1}));
    }

    @Test
    void handlesAlreadyPalindromicArrays() {
        assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{7}));
        assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{4, 4}));
        assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 2, 1}));
        assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{-5, 0, 8, 0, -5}));
    }

    @Test
    void handlesArraysWithAllMismatchedPairs() {
        assertEquals(1, SMALLEST_CHANGE.smallest_change(new int[]{1, 2}));
        assertEquals(2, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 4}));
        assertEquals(3, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 4, 5, 6}));
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{}));
        assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{42}));
    }

    @Test
    void handlesNegativeAndExtremeIntegerValues() {
        assertEquals(1, SMALLEST_CHANGE.smallest_change(new int[]{-1, 0, 1}));
        assertEquals(2, SMALLEST_CHANGE.smallest_change(new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE}));
        assertEquals(1, SMALLEST_CHANGE.smallest_change(
                new int[]{Integer.MIN_VALUE, 5, 5, Integer.MAX_VALUE}));
    }

    @Test
    void nullInputIsNotSupported() {
        assertThrows(NullPointerException.class, () -> SMALLEST_CHANGE.smallest_change(null));
    }
}