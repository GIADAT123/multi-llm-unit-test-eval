package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import humaneval.correct.IS_SORTED;

public class IS_SORTEDTest {

    @Test
    public void testSingleElement() {
        assertTrue(IS_SORTED.is_sorted(new int[]{5}));
    }

    @Test
    public void testStrictlyAscending() {
        assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 3, 4, 5}));
        assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 3, 4, 5, 6}));
        assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 3, 4, 5, 6, 7}));
    }

    @Test
    public void testUnsorted() {
        assertFalse(IS_SORTED.is_sorted(new int[]{1, 3, 2, 4, 5}));
        assertFalse(IS_SORTED.is_sorted(new int[]{1, 3, 2, 4, 5, 6, 7}));
        assertFalse(IS_SORTED.is_sorted(new int[]{5, 4, 3, 2, 1}));
    }

    @Test
    public void testAllowedDuplicates() {
        // Up to 2 duplicates are allowed if sorted
        assertTrue(IS_SORTED.is_sorted(new int[]{1, 2, 2, 3, 3, 4}));
        assertTrue(IS_SORTED.is_sorted(new int[]{1, 1, 2, 2, 3, 3}));
    }

    @Test
    public void testTooManyDuplicates() {
        // More than 1 duplicate (i.e., frequency > 2) should return false
        assertFalse(IS_SORTED.is_sorted(new int[]{1, 2, 2, 2, 3, 4}));
        assertFalse(IS_SORTED.is_sorted(new int[]{3, 3, 3, 3}));
    }

    @Test
    public void testEmptyArray() {
        // An empty array has no elements out of order and no excessive duplicates
        assertTrue(IS_SORTED.is_sorted(new int[]{}));
    }

    @Test
    public void testDuplicatesWithUnsortedOrder() {
        // Even with valid duplicate counts, if not sorted, should return false
        assertFalse(IS_SORTED.is_sorted(new int[]{2, 2, 1, 3}));
    }
}