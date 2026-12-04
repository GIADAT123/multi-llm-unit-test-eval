package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.SORT_EVEN;
import org.junit.jupiter.api.Test;

public class SORT_EVENTest {

    @Test
    public void testSortEvenNormalCase() {
        int[] input = {2, 4, 6, 8, 10};
        int[] expected = {2, 4, 6, 8, 10};
        int[] actual = SORT_EVEN.sort_even(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testSortEvenBoundaryValues() {
        int[] input = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] expected = {2, 4, 6, 8, 10, 1, 3, 5, 7, 9};
        int[] actual = SORT_EVEN.sort_even(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testSortEvenEdgeCase() {
        int[] input = {1, 3, 5, 7, 9};
        int[] expected = {2, 4, 6, 8, 10};
        int[] actual = SORT_EVEN.sort_even(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testSortEvenEmptyInput() {
        int[] input = {};
        int[] expected = {};
        int[] actual = SORT_EVEN.sort_even(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testSortEvenNullInput() {
        assertThrows(NullPointerException.class, () -> SORT_EVEN.sort_even(null));
    }

    @Test
    public void testSortEvenNegativeNumbers() {
        int[] input = {-2, -4, -6, -8, -10};
        int[] expected = {-2, -4, -6, -8, -10};
        int[] actual = SORT_EVEN.sort_even(input);
        assertArrayEquals(expected, actual);
    }
}