package humaneval;

import humaneval.correct.SPECIAL_FILTER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SPECIAL_FILTERTest {
    @Test
        public void test_gemini_0() {
            int[] nums = {15, -73, 14, -15};
            assertEquals(1, SPECIAL_FILTER.special_filter(nums));
        }

    @Test
        public void test_gemini_1() {
            int[] nums = {33, -2, -3, 45, 21, 109};
            assertEquals(2, SPECIAL_FILTER.special_filter(nums));
        }

    @Test
        public void test_gemini_2() {
            int[] nums = {};
            assertEquals(0, SPECIAL_FILTER.special_filter(nums));
        }

    @Test
        public void test_gemini_3() {
            int[] nums = {10, 9, 5, -15, 0};
            assertEquals(0, SPECIAL_FILTER.special_filter(nums));
        }

    @Test
        public void test_gemini_4() {
            // 13: > 10, first digit 1 (odd), last digit 3 (odd) -> valid
            // 579: > 10, first digit 5 (odd), last digit 9 (odd) -> valid
            int[] nums = {13, 579};
            assertEquals(2, SPECIAL_FILTER.special_filter(nums));
        }

    @Test
        public void test_gemini_5() {
            // 12: > 10, first digit 1 (odd), last digit 2 (even) -> invalid
            // 23: > 10, first digit 2 (even), last digit 3 (odd) -> invalid
            // 24: > 10, first digit 2 (even), last digit 4 (even) -> invalid
            int[] nums = {12, 23, 24};
            assertEquals(0, SPECIAL_FILTER.special_filter(nums));
        }

    @Test
        public void test_gemini_6() {
            // 10 is not > 10
            // 11 has odd first (1) and odd last (1) and is > 10 -> valid
            int[] nums = {10, 11};
            assertEquals(1, SPECIAL_FILTER.special_filter(nums));
        }

    @Test
        void test_openai_0() {
            assertEquals(1, SPECIAL_FILTER.special_filter(new int[]{15, -73, 14, -15}));
            assertEquals(2, SPECIAL_FILTER.special_filter(new int[]{33, -2, -3, 45, 21, 109}));
        }

    @Test
        void test_openai_1() {
            assertEquals(0, SPECIAL_FILTER.special_filter(new int[]{-999, -15, -1, 0, 9, 10}));
            assertEquals(1, SPECIAL_FILTER.special_filter(new int[]{11, 10, 9}));
            assertEquals(1, SPECIAL_FILTER.special_filter(new int[]{19, 20, 21}));
        }

    @Test
        void test_openai_5() {
            assertEquals(0, SPECIAL_FILTER.special_filter(new int[]{}));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> SPECIAL_FILTER.special_filter(null));
        }
}
