package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import humaneval.correct.IS_SORTED;
import org.junit.jupiter.api.Test;

public class IS_SORTEDTest {

    @Test
    public void testIsSortedTrue() {
        int[] sortedList = {1, 2, 3, 4, 5};
        assertTrue(IS_SORTED.is_sorted(sortedList));
    }

    @Test
    public void testIsSortedFalseDueToDuplicates() {
        int[] listWithDuplicates = {1, 2, 2, 3, 4};
        assertFalse(IS_SORTED.is_sorted(listWithDuplicates));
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
        int[] boundaryValues = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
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
        assertFalse(IS_SORTED.is_sorted(nullInput));
    }

    @Test
    public void testIsSortedWithNegativeNumbers() {
        int[] negativeNumbers = {-5, -4, -3, -2, -1};
        assertFalse(IS_SORTED.is_sorted(negativeNumbers));
    }
}