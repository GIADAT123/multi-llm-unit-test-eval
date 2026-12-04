package humaneval;

import humaneval.correct.IS_SORTED;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IS_SORTEDTest {

    @Test
    void acceptsSingleElementAndEmptyArray() {
        assertTrue(IS_SORTED.is_sorted(new int[]{5}));
        assertTrue(IS_SORTED.is_sorted(new int[]{}));
    }

    @Test
    void acceptsAscendingArrays() {
        assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 3, 4, 5}));
        assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 3, 4, 5, 6, 7}));
    }

    @Test
    void acceptsDuplicatesThatAppearTwice() {
        assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 2, 3, 3, 4}));
        assertTrue(IS_SORTED.is_sorted(new int[]{7, 7}));
    }

    @Test
    void rejectsValuesThatAppearMoreThanTwice() {
        assertFalse(IS_SORTED.is_sorted(new int[]{1, 2, 2, 2, 3, 4}));
        assertFalse(IS_SORTED.is_sorted(new int[]{5, 5, 5}));
    }

    @Test
    void rejectsDescendingOrUnsortedArrays() {
        assertFalse(IS_SORTED.is_sorted(new int[]{1, 3, 2, 4, 5}));
        assertFalse(IS_SORTED.is_sorted(new int[]{1, 3, 2, 4, 5, 6, 7}));
        assertFalse(IS_SORTED.is_sorted(new int[]{3, 2, 1}));
    }

    @Test
    void acceptsEqualAdjacentValuesWhenCountIsAtMostTwo() {
        assertTrue(IS_SORTED.is_sorted(new int[]{1, 1, 2}));
        assertTrue(IS_SORTED.is_sorted(new int[]{2, 2}));
    }

    @Test
    void handlesBoundaryIntegerValues() {
        assertTrue(IS_SORTED.is_sorted(new int[]{0, Integer.MAX_VALUE}));
        assertTrue(IS_SORTED.is_sorted(new int[]{Integer.MIN_VALUE, 0}));
    }

    @Test
    void evaluatesNegativeNumbersByAscendingOrder() {
        assertTrue(IS_SORTED.is_sorted(new int[]{-3, -2, -1, 0}));
        assertFalse(IS_SORTED.is_sorted(new int[]{-1, -3, 0}));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> IS_SORTED.is_sorted(null));
    }
}