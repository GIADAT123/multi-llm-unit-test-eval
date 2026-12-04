package humaneval;

import humaneval.correct.NEXT_SMALLEST;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NEXT_SMALLESTTest {

    @Test
    void returnsSecondSmallestDistinctValue() {
        assertEquals(Integer.valueOf(2), NEXT_SMALLEST.next_smallest(new int[]{1, 2, 3, 4, 5}));
        assertEquals(Integer.valueOf(2), NEXT_SMALLEST.next_smallest(new int[]{5, 1, 4, 3, 2}));
    }

    @Test
    void ignoresDuplicates() {
        assertEquals(Integer.valueOf(2), NEXT_SMALLEST.next_smallest(new int[]{1, 1, 2, 2, 3}));
        // Sorted distinct values of {7, 4, 4, 7} are {4, 7}, so the 2nd smallest is 7.
        assertEquals(Integer.valueOf(7), NEXT_SMALLEST.next_smallest(new int[]{7, 4, 4, 7}));
    }

    @Test
    void returnsNullWhenThereAreFewerThanTwoDistinctValues() {
        assertNull(NEXT_SMALLEST.next_smallest(new int[]{}));
        assertNull(NEXT_SMALLEST.next_smallest(new int[]{1}));
        assertNull(NEXT_SMALLEST.next_smallest(new int[]{1, 1}));
        assertNull(NEXT_SMALLEST.next_smallest(new int[]{0, 0, 0}));
    }

    @Test
    void handlesNegativeNumbers() {
        assertEquals(Integer.valueOf(-3), NEXT_SMALLEST.next_smallest(new int[]{-5, -3, -1}));
        // Sorted distinct values of {3, -2, 0, -2, 5} are {-2, 0, 3, 5}, so the 2nd smallest is 0.
        assertEquals(Integer.valueOf(0), NEXT_SMALLEST.next_smallest(new int[]{3, -2, 0, -2, 5}));
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertEquals(Integer.valueOf(Integer.MIN_VALUE + 1),
                NEXT_SMALLEST.next_smallest(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE + 1, Integer.MIN_VALUE}));
        assertEquals(Integer.valueOf(Integer.MAX_VALUE),
                NEXT_SMALLEST.next_smallest(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> NEXT_SMALLEST.next_smallest(null));
    }
}