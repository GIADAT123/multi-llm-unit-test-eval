package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.SORT_EVEN;
import org.junit.jupiter.api.Test;

public class SORT_EVENTest {

    @Test
    public void testSortEvenNormalCase() {
        int[] input = {5, 3, 2, 8};
        // Even indices: l[0]=5, l[2]=2. Sorted evens: 2, 5.
        // Odd indices: l[1]=3, l[3]=8 remain unchanged.
        // Result: {2, 3, 5, 8}
        int[] expected = {2, 3, 5, 8};
        int[] actual = SORT_EVEN.sort_even(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testSortEvenBoundaryValues() {
        // Input: {10, 2, 8, 4, 6}
        // Even indices values: l[0]=10, l[2]=8, l[4]=6. Sorted: 6, 8, 10.
        // Odd indices: l[1]=2, l[3]=4.
        // Result: {6, 2, 8, 4, 10}
        int[] input = {10, 2, 8, 4, 6};
        int[] expected = {6, 2, 8, 4, 10};
        int[] actual = SORT_EVEN.sort_even(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testSortEvenEdgeCaseSingleElement() {
        int[] input = {42};
        int[] expected = {42};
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
        // Input: {-1, 5, -5, 3, -3}
        // Even indices values: l[0]=-1, l[2]=-5, l[4]=-3. Sorted: -5, -3, -1.
        // Odd indices: l[1]=5, l[3]=3.
        // Result: {-5, 5, -3, 3, -1}
        int[] input = {-1, 5, -5, 3, -3};
        int[] expected = {-5, 5, -3, 3, -1};
        int[] actual = SORT_EVEN.sort_even(input);
        assertArrayEquals(expected, actual);
    }
}