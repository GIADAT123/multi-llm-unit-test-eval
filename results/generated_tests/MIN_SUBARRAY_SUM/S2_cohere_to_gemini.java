package humaneval;

import humaneval.correct.MIN_SUBARRAY_SUM;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MIN_SUBARRAY_SUMTest {

    @Test
    public void testMinSubArraySum() {
        // Normal case (from Javadoc example 1)
        ArrayList<Long> nums = new ArrayList<>(Arrays.asList(2L, 3L, 4L, 1L, 2L, 4L));
        assertEquals(1L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Edge case: single positive element array
        nums = new ArrayList<>(Arrays.asList(1L));
        assertEquals(1L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Edge case: single negative element array
        nums = new ArrayList<>(Arrays.asList(-5L));
        assertEquals(-5L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Edge case: negative numbers (from Javadoc example 2)
        nums = new ArrayList<>(Arrays.asList(-1L, -2L, -3L));
        assertEquals(-6L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Boundary value: array with mixed positive and negative numbers
        nums = new ArrayList<>(Arrays.asList(1L, -2L, 3L, -2L, 5L));
        assertEquals(-2L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Boundary value: array with all zeros
        nums = new ArrayList<>(Arrays.asList(0L, 0L, 0L));
        assertEquals(0L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Boundary value: array with positive and zero
        nums = new ArrayList<>(Arrays.asList(0L, 5L, 3L));
        assertEquals(0L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Boundary value: array with negative and zero
        nums = new ArrayList<>(Arrays.asList(0L, -5L, -3L));
        assertEquals(-8L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
    }
}