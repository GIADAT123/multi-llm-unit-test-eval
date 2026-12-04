package humaneval;

import humaneval.correct.MIN_SUBARRAY_SUM;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MIN_SUBARRAY_SUMTest {
    @Test
        public void test_gemini_0() {
            // minSubArraySum([2, 3, 4, 1, 2, 4]) == 1
            ArrayList<Long> nums = new ArrayList<>(Arrays.asList(2L, 3L, 4L, 1L, 2L, 4L));
            assertEquals(1L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
        }

    @Test
        public void test_gemini_1() {
            // minSubArraySum([-1, -2, -3]) == -6
            ArrayList<Long> nums = new ArrayList<>(Arrays.asList(-1L, -2L, -3L));
            assertEquals(-6L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
        }

    @Test
        public void test_gemini_2() {
            ArrayList<Long> nums = new ArrayList<>(Arrays.asList(5L));
            assertEquals(5L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
        }

    @Test
        public void test_gemini_3() {
            ArrayList<Long> nums = new ArrayList<>(Arrays.asList(-5L));
            assertEquals(-5L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
        }

    @Test
        public void test_gemini_4() {
            ArrayList<Long> nums = new ArrayList<>(Arrays.asList(10L, 20L, 30L, 5L));
            assertEquals(5L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
        }

    @Test
        public void test_gemini_5() {
            ArrayList<Long> nums = new ArrayList<>(Arrays.asList(0L, -1L, 0L));
            assertEquals(-1L, MIN_SUBARRAY_SUM.min_subarray_sum(nums));
        }

    @Test
        void test_openai_0() {
            assertEquals(1L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(2, 3, 4, 1, 2, 4)));
            assertEquals(-6L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(-1, -2, -3)));
        }

    @Test
        void test_openai_1() {
            assertEquals(-5L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(4, -2, -3, 5)));
            assertEquals(-3L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(-2, 3, -1)));
            assertEquals(-2L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(1, -2, 1)));
        }

    @Test
        void test_openai_2() {
            assertEquals(7L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(7)));
            assertEquals(-7L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(-7)));
            assertEquals(0L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(0)));
        }

    @Test
        void test_openai_3() {
            assertEquals(0L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(0, 0, 0)));
            assertEquals(2L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(5, 2, 8)));
            assertEquals(0L, MIN_SUBARRAY_SUM.min_subarray_sum(nums(5, 0, 8)));
        }

    @Test
        void test_openai_4() {
            assertEquals(Long.MIN_VALUE,
                    MIN_SUBARRAY_SUM.min_subarray_sum(nums(Long.MIN_VALUE)));
            assertEquals(Long.MAX_VALUE,
                    MIN_SUBARRAY_SUM.min_subarray_sum(nums(Long.MAX_VALUE)));
        }

    @Test
        void test_openai_5() {
            assertThrows(IndexOutOfBoundsException.class,
                    () -> MIN_SUBARRAY_SUM.min_subarray_sum(new ArrayList<>()));
            assertThrows(NullPointerException.class,
                    () -> MIN_SUBARRAY_SUM.min_subarray_sum(null));
        }

    @Test
        public void test_cohere_0() {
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
