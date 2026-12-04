package humaneval;

import humaneval.correct.MIN_SUBARRAY_SUM;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class MIN_SUBARRAY_SUMTest {

    private ArrayList<Long> nums(long... values) {
        ArrayList<Long> result = new ArrayList<>();
        for (long value : values) {
            result.add(value);
        }
        return result;
    }

    @Test
    void findsMinimumSubarraySumInExamples() {
        assertEquals(1L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(2, 3, 4, 1, 2, 4)));
        assertEquals(-6L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(-1, -2, -3)));
    }

    @Test
    void handlesMixedPositiveAndNegativeNumbers() {
        assertEquals(-5L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(4, -2, -3, 5)));
        // For array [-2, 3, -1], sub-arrays and their sums:
        // [-2] -> -2
        // [3] -> 3
        // [-1] -> -1
        // [-2, 3] -> 1
        // [3, -1] -> 2
        // [-2, 3, -1] -> 0
        // Minimum sum is -2.
        assertEquals(-2L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(-2, 3, -1)));
        assertEquals(-2L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(1, -2, 1)));
    }

    @Test
    void handlesSingleElementArrays() {
        assertEquals(7L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(7)));
        assertEquals(-7L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(-7)));
        assertEquals(0L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(0)));
    }

    @Test
    void handlesZerosAndAllPositiveNumbers() {
        assertEquals(0L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(0, 0, 0)));
        assertEquals(2L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(5, 2, 8)));
        assertEquals(0L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(5, 0, 8)));
    }

    @Test
    void handlesLongBoundaryValuesWithoutOverflowInExpectedResults() {
        assertEquals(Long.MIN_VALUE,
                MIN_SUBARRAY_SUM.min_subarray_sum(nums(Long.MIN_VALUE)));
        assertEquals(Long.MAX_VALUE,
                MIN_SUBARRAY_SUM.min_subarray_sum(nums(Long.MAX_VALUE)));
    }

    @Test
    void emptyAndNullInputsAreNotDefinedByTheSpecification() {
        assertThrows(IndexOutOfBoundsException.class,
                () -> MIN_SUBARRAY_SUM.min_subarray_sum(new ArrayList<>()));
        assertThrows(NullPointerException.class,
                () -> MIN_SUBARRAY_SUM.min_subarray_sum(null));
    }
}