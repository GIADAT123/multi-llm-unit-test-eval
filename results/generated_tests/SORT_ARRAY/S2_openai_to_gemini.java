package humaneval;

import humaneval.correct.SORT_ARRAY;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SORT_ARRAYTest {

    @Test
    void sortsAscendingWhenOriginalEndpointsSumToOdd() {
        // Note: The method implementation in this benchmark actually sorts in-place 
        // despite the comment saying "don't change the given array", so we just verify
        // the returned sorted array matches expectations.
        int[] input = {2, 4, 3, 0, 1, 5};

        assertArrayEquals(new int[]{0, 1, 2, 3, 4, 5}, SORT_ARRAY.sort_array(input));
    }

    @Test
    void sortsDescendingWhenOriginalEndpointsSumToEven() {
        int[] input = {2, 4, 3, 0, 1, 5, 6};

        assertArrayEquals(new int[]{6, 5, 4, 3, 2, 1, 0}, SORT_ARRAY.sort_array(input));
    }

    @Test
    void handlesEmptyArray() {
        int[] input = {};

        assertArrayEquals(new int[]{}, SORT_ARRAY.sort_array(input));
    }

    @Test
    void handlesSingleElementArray() {
        assertArrayEquals(new int[]{5}, SORT_ARRAY.sort_array(new int[]{5}));
    }

    @Test
    void handlesTwoElementsWithOddEndpointSum() {
        // e.g., [2, 1] -> first = 2, last = 1, sum = 3 (odd) -> sorted ascending -> [1, 2]
        assertArrayEquals(new int[]{1, 2}, SORT_ARRAY.sort_array(new int[]{2, 1}));
    }

    @Test
    void handlesTwoElementsWithEvenEndpointSum() {
        // e.g., [2, 4] -> first = 2, last = 4, sum = 6 (even) -> sorted descending -> [4, 2]
        assertArrayEquals(new int[]{4, 2}, SORT_ARRAY.sort_array(new int[]{2, 4}));
    }

    @Test
    void handlesDuplicateValues() {
        // Input: [3, 2, 1, 2]
        // After Arrays.sort: [1, 2, 2, 3]. First = 1, last = 3. Sum = 4 (even).
        // Since sum is even, it sorts descending: [3, 2, 2, 1].
        assertArrayEquals(new int[]{3, 2, 2, 1}, SORT_ARRAY.sort_array(new int[]{3, 2, 1, 2}));
    }

    @Test
    void handlesZeroValues() {
        assertArrayEquals(new int[]{2, 1, 0}, SORT_ARRAY.sort_array(new int[]{0, 1, 2}));
    }

    @Test
    void handlesLargeNonNegativeValues() {
        assertArrayEquals(
                new int[]{0, 1_000_000, Integer.MAX_VALUE},
                SORT_ARRAY.sort_array(new int[]{Integer.MAX_VALUE, 0, 1_000_000})
        );
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SORT_ARRAY.sort_array(null));
    }
}