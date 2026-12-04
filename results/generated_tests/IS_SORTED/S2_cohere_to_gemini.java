package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import humaneval.correct.IS_SORTED;
import org.junit.jupiter.api.Test;

public class IS_SORTEDTest {

    @Test
    public void testIsSortedSingleElement() {
        int[] singleElement = {5};
        assertTrue(IS_SORTED.is_sorted(singleElement));
    }

    @Test
    public void testIsSortedTrue() {
        int[] sortedList = {1, 2, 3, 4, 5};
        assertTrue(IS_SORTED.is_sorted(sortedList));
    }

    @Test
    public void testIsSortedWithAllowedDuplicates() {
        // Up to one duplicate per number is allowed (max frequency = 2)
        int[] listWithAllowedDuplicates = {1, 2, 2, 3, 3, 4};
        assertTrue(IS_SORTED.is_sorted(listWithAllowedDuplicates));
    }

    @Test
    public void testIsSortedFalseDueToExcessiveDuplicates() {
        // More than 1 duplicate of the same number (frequency > 2) should return false
        int[] listWithTooManyDuplicates = {1, 2, 2, 2, 3, 4};
        assertFalse(IS_SORTED.is_sorted(listWithTooManyDuplicates));
    }

    @Test
    public void testIsSortedFalseDueToDescendingOrder() {
        int[] descendingList = {5, 4, 3, 2, 1};
        assertFalse(IS_SORTED.is_sorted(descendingList));
    }

    @Test
    public void testIsSortedFalseDueToUnsorted() {
        int[] unsortedList = {1, 3, 2, 4, 5};
        assertFalse(IS_SORTED.is_sorted(unsortedList));
    }

    @Test
    public void testIsSortedWithBoundaryValues() {
        int[] boundaryValues = {1, 2, 3, 4, 5, 6, 7};
        assertTrue(IS_SORTED.is_sorted(boundaryValues));
    }

    @Test
    public void testIsSortedWithEmptyList() {
        int[] emptyList = {};
        assertTrue(IS_SORTED.is_sorted(emptyList));
    }

    @Test
    public void testIsSortedWithNullInput() {
        int[] nullInput = null;
        assertThrows(NullPointerException.class, () -> {
            IS_SORTED.is_sorted(nullInput);
        });
    }

    @Test
    public void testIsSortedLongerSortedList() {
        int[] longSortedList = {1, 2, 3, 4, 5, 6, 7};
        assertTrue(IS_SORTED.is_sorted(longSortedList));
    }

    @Test
    public void testIsSortedLongerUnsortedList() {
        int[] longUnsortedList = {1, 3, 2, 4, 5, 6, 7};
        assertFalse(IS_SORTED.is_sorted(longUnsortedList));
    }
}