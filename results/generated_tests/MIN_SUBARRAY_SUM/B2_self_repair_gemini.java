package humaneval;

import humaneval.correct.MIN_SUBARRAY_SUM;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MIN_SUBARRAY_SUMTest {

    @Test
    public void testExample1() {
        // minSubArraySum([2, 3, 4, 1, 2, 4]) == 1
        ArrayList<Long> nums = new ArrayList<>(Arrays.asList(2L, 3L, 4L, 1L, 2L, 4L));
        assertEquals(1L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
    }

    @Test
    public void testExample2() {
        // minSubArraySum([-1, -2, -3]) == -6
        ArrayList<Long> nums = new ArrayList<>(Arrays.asList(-1L, -2L, -3L));
        assertEquals(-6L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
    }

    @Test
    public void testSinglePositiveElement() {
        ArrayList<Long> nums = new ArrayList<>(Arrays.asList(5L));
        assertEquals(5L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
    }

    @Test
    public void testSingleNegativeElement() {
        ArrayList<Long> nums = new ArrayList<>(Arrays.asList(-5L));
        assertEquals(-5L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
    }

    @Test
    public void testMixedElements() {
        // Subarray [ -3, 4, -1, 2, 1 ] or similar, let's test a known sequence
        // [1, -3, 2, -3, 4] -> min sub array sum should be -3 (e.g. [-3] or [2, -3])
        ArrayList<Long> nums = new ArrayList<>(Arrays.asList(1L, -3L, 2L, -3L, 4L));
        assertEquals(-3L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
    }

    @Test
    public void testAllPositiveElements() {
        ArrayList<Long> nums = new ArrayList<>(Arrays.asList(10L, 20L, 30L, 5L));
        assertEquals(5L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
    }

    @Test
    public void testZerosAndNegatives() {
        ArrayList<Long> nums = new ArrayList<>(Arrays.asList(0L, -1L, 0L));
        assertEquals(-1L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
    }
}