package humaneval;

import humaneval.correct.SORT_ARRAY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SORT_ARRAYTest {

    @Test
    void testSortArrayEmpty() {
        int[] input = {};
        int[] expected = {};
        int[] actual = SORT_ARRAY.sort_array(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    void testSortArraySingleElement() {
        int[] input = {5};
        int[] expected = {5};
        int[] actual = SORT_ARRAY.sort_array(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    void testSortArrayOddSum() {
        int[] input = {2, 4, 3, 0, 1, 5};
        int[] expected = {0, 1, 2, 3, 4, 5};
        int[] actual = SORT_ARRAY.sort_array(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    void testSortArrayEvenSum() {
        int[] input = {2, 4, 3, 0, 1, 5, 6};
        int[] expected = {6, 5, 4, 3, 2, 1, 0};
        int[] actual = SORT_ARRAY.sort_array(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    void testSortArrayNegativeNumbers() {
        int[] input = {-5, -2, -3, -1, 0};
        int[] expected = {-5, -3, -2, -1, 0};
        int[] actual = SORT_ARRAY.sort_array(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    void testSortArrayBoundaryValues() {
        int[] input = {Integer.MAX_VALUE, Integer.MIN_VALUE};
        int[] expected = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        int[] actual = SORT_ARRAY.sort_array(input);
        assertArrayEquals(expected, actual);
    }
}