package humaneval;

import humaneval.correct.SORT_ARRAY;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SORT_ARRAYTest {

    @Test
    void sortsAscendingWhenOriginalEndpointsSumToOdd() {
        int[] input = {2, 4, 3, 0, 1, 5};
        int[] original = input.clone();

        assertArrayEquals(new int[]{0, 1, 2, 3, 4, 5}, SORT_ARRAY.sort_array(input));
        assertArrayEquals(original, input, "The input array should not be changed");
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
        assertArrayEquals(new int[]{1, 2}, SORT_ARRAY.sort_array(new int[]{2, 1}));
    }

    @Test
    void handlesTwoElementsWithEvenEndpointSum() {
        assertArrayEquals(new int[]{4, 2}, SORT_ARRAY.sort_array(new int[]{2, 4}));
    }

    @Test
    void handlesDuplicateValues() {
        assertArrayEquals(new int[]{1, 2, 2, 3}, SORT_ARRAY.sort_array(new int[]{3, 2, 1, 2}));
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