package humaneval;

import humaneval.correct.LARGEST_SMALLEST_INTEGERS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LARGEST_SMALLEST_INTEGERSTest {

    @Test
    void findsLargestNegativeAndSmallestPositive() {
        assertArrayEquals(
                new int[]{-2, 1},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                        new int[]{-9, -2, 4, 1, 3})
        );
    }

    @Test
    void returnsZeroForMissingNegativeOrPositiveValues() {
        assertArrayEquals(
                new int[]{0, 1},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                        new int[]{2, 4, 1, 3, 5, 7})
        );
        assertArrayEquals(
                new int[]{-1, 0},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                        new int[]{-5, -1, -3})
        );
    }

    @Test
    void returnsZerosForEmptyOrZeroOnlyInput() {
        assertArrayEquals(
                new int[]{0, 0},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(new int[]{})
        );
        assertArrayEquals(
                new int[]{0, 0},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(new int[]{0})
        );
        assertArrayEquals(
                new int[]{0, 0},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                        new int[]{0, 0, 0})
        );
    }

    @Test
    void ignoresZerosWhenFindingNegativeAndPositiveValues() {
        assertArrayEquals(
                new int[]{-3, 2},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                        new int[]{0, -3, 0, 2, 0})
        );
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertArrayEquals(
                new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                        new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE})
        );
        assertArrayEquals(
                new int[]{-1, 1},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                        new int[]{Integer.MIN_VALUE, -1, 1, Integer.MAX_VALUE})
        );
    }

    @Test
    void handlesSingleNegativeOrPositiveValue() {
        assertArrayEquals(
                new int[]{-7, 0},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(new int[]{-7})
        );
        assertArrayEquals(
                new int[]{0, 7},
                LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(new int[]{7})
        );
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(null)
        );
    }
}