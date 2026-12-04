package humaneval;

import humaneval.correct.SORT_EVEN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SORT_EVENTest {

    @Test
    public void testNormalCase() {
        int[] input = {1, 2, 3, 4};
        int[] expected = {1, 2, 3, 4};
        assertArrayEquals(expected, SORT_EVEN.sort_even(input));
    }

    @Test
    public void testUnsortedEvenIndices() {
        int[] input = {5, 3, -5, 2, -3, 3, 9, 0, 123, 1, -10};
        int[] expected = {-10, 3, -5, 2, -3, 3, 5, 0, 9, 1, 123};
        assertArrayEquals(expected, SORT_EVEN.sort_even(input));
    }

    @Test
    public void testSingleElement() {
        int[] input = {42};
        int[] expected = {42};
        assertArrayEquals(expected, SORT_EVEN.sort_even(input));
    }

    @Test
    public void testTwoElements() {
        int[] input = {10, 5};
        int[] expected = {10, 5};
        assertArrayEquals(expected, SORT_EVEN.sort_even(input));
    }

    @Test
    public void testTwoElementsUnsortedEven() {
        int[] input = {20, 5, 10, 15};
        int[] expected = {10, 5, 20, 15};
        assertArrayEquals(expected, SORT_EVEN.sort_even(input));
    }

    @Test
    public void testEmptyArray() {
        int[] input = {};
        int[] expected = {};
        assertArrayEquals(expected, SORT_EVEN.sort_even(input));
    }

    @Test
    public void testAllNegativeNumbers() {
        int[] input = {-2, -5, -1, -3, -4};
        int[] expected = {-4, -5, -2, -3, -1};
        assertArrayEquals(expected, SORT_EVEN.sort_even(input));
    }

    @Test
    public void testDuplicateValuesAtEvenIndices() {
        int[] input = {4, 9, 1, 8, 4, 7};
        int[] expected = {1, 9, 4, 8, 4, 7};
        assertArrayEquals(expected, SORT_EVEN.sort_even(input));
    }
}