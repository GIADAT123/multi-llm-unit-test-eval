package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import humaneval.correct.LARGEST_SMALLEST_INTEGERS;
import org.junit.jupiter.api.Test;

public class LARGEST_SMALLEST_INTEGERSTest {

    @Test
    public void testLargestSmallestIntegers() {
        int[] test1 = {2, 4, 1, 3, 5, 7};
        int[] expected1 = {0, 1};
        assertArrayEquals(expected1, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test1));

        int[] test2 = {};
        int[] expected2 = {0, 0};
        assertArrayEquals(expected2, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test2));

        int[] test3 = {0};
        int[] expected3 = {0, 0};
        assertArrayEquals(expected3, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test3));

        int[] test4 = {-5, -3, -1, 1, 3, 5};
        int[] expected4 = {-1, 1};
        assertArrayEquals(expected4, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test4));

        int[] test5 = {-10, -20, -30};
        int[] expected5 = {-10, 0};
        assertArrayEquals(expected5, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test5));

        int[] test6 = {10, 20, 30};
        int[] expected6 = {0, 10};
        assertArrayEquals(expected6, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test6));

        // Additional tests to kill boundary mutants (Lines 20 and 23)
        // Testing explicitly with 0 and negative/positive boundary numbers
        int[] test7 = {-1, 0};
        int[] expected7 = {-1, 0};
        assertArrayEquals(expected7, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test7));

        int[] test8 = {0, 1};
        int[] expected8 = {0, 1};
        assertArrayEquals(expected8, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test8));
    }
}