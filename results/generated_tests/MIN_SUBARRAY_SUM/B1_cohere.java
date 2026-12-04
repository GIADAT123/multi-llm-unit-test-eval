package humaneval;

import humaneval.correct.MIN_SUBARRAY_SUM;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MIN_SUBARRAY_SUMTest {

    @Test
    public void testMinSubArraySum() {
        // Normal case
        ArrayList<Long> nums = new ArrayList<>();
        nums.add(2L);
        nums.add(3L);
        nums.add(4L);
        nums.add(1L);
        nums.add(2L);
        nums.add(4L);
        assertEquals(1L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Edge case: single element array
        nums = new ArrayList<>();
        nums.add(1L);
        assertEquals(1L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Edge case: negative numbers
        nums = new ArrayList<>();
        nums.add(-1L);
        nums.add(-2L);
        nums.add(-3L);
        assertEquals(-6L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Boundary value: empty array
        nums = new ArrayList<>();
        assertEquals(0L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));

        // Boundary value: array with all zeros
        nums = new ArrayList<>();
        nums.add(0L);
        nums.add(0L);
        nums.add(0L);
        assertEquals(0L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
    }
}