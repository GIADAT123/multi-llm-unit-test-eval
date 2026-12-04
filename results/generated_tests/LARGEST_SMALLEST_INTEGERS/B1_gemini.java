package humaneval;

import humaneval.correct.LARGEST_SMALLEST_INTEGERS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LARGEST_SMALLEST_INTEGERSTest {

    @Test
    public void testMixedPositiveAndNegative() {
        int[] input = {-3, -1, -5, 2, 4, 1, 3};
        int[] expected = {-1, 1};
        assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
    }

    @Test
    public void testOnlyPositiveIntegers() {
        int[] input = {2, 4, 1, 3, 5, 7};
        int[] expected = {0, 1};
        assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
    }

    @Test
    public void testOnlyNegativeIntegers() {
        int[] input = {-2, -4, -1, -3, -5, -7};
        int[] expected = {-1, 0};
        assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
    }

    @Test
    public void testEmptyArray() {
        int[] input = {};
        int[] expected = {0, 0};
        assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
    }

    @Test
    public void testOnlyZero() {
        int[] input = {0};
        int[] expected = {0, 0};
        assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
    }

    @Test
    public void testZerosAndMixedNumbers() {
        int[] input = {0, -5, 0, 10, -2};
        int[] expected = {-2, 10};
        assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
    }

    @Test
    public void testSingleNegativeInteger() {
        int[] input = {-10};
        int[] expected = {-10, 0};
        assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
    }

    @Test
    public void testSinglePositiveInteger() {
        int[] input = {10};
        int[] expected = {0, 10};
        assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
    }
}