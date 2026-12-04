package humaneval;

import humaneval.correct.CAN_ARRANGE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CAN_ARRANGETest {
    @Test
        public void test_gemini_0() {
            int[] arr = {1, 2, 4, 3, 5};
            assertEquals(3, CAN_ARRANGE.can_arrange(arr));
        }

    @Test
        public void test_gemini_1() {
            int[] arr = {1, 2, 3};
            assertEquals(-1, CAN_ARRANGE.can_arrange(arr));
        }

    @Test
        public void test_gemini_2() {
            // Violations at index 3 (4 < 5) and index 5 (1 < 3). Largest is 5.
            int[] arr = {1, 5, 4, 3, 6, 1, 9};
            assertEquals(5, CAN_ARRANGE.can_arrange(arr));
        }

    @Test
        public void test_gemini_3() {
            int[] arr = {5, 4, 3, 2, 1};
            assertEquals(4, CAN_ARRANGE.can_arrange(arr));
        }

    @Test
        public void test_gemini_4() {
            int[] arr = {1, 2, 3, 2};
            assertEquals(3, CAN_ARRANGE.can_arrange(arr));
        }

    @Test
        public void test_gemini_5() {
            int[] arr = {2, 1, 3, 4};
            assertEquals(1, CAN_ARRANGE.can_arrange(arr));
        }

    @Test
        public void test_gemini_6() {
            int[] arr = {-1, -2, -3};
            assertEquals(2, CAN_ARRANGE.can_arrange(arr));
        }

    @Test
        public void test_gemini_7() {
            int[] arr = {-5, -2, 0, -1, 3};
            assertEquals(3, CAN_ARRANGE.can_arrange(arr));
        }

    @Test
        public void test_gemini_8() {
            int[] arr = {42};
            assertEquals(-1, CAN_ARRANGE.can_arrange(arr));
        }

    @Test
        public void test_gemini_9() {
            int[] arr = {};
            assertEquals(-1, CAN_ARRANGE.can_arrange(arr));
        }

    @Test
        void test_openai_1() {
            assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{1, 2, 3}));
            assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{-5, -2, 0, 7}));
        }

    @Test
        void test_openai_2() {
            assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{}));
            assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{42}));
        }

    @Test
        void test_openai_3() {
            assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{1, 2}));
            assertEquals(1, CAN_ARRANGE.can_arrange(new int[]{2, 1}));
        }

    @Test
        void test_openai_4() {
            assertEquals(2, CAN_ARRANGE.can_arrange(new int[]{-4, -2, -3, 0}));
            assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{-9, -5, -1}));
        }

    @Test
        void test_openai_5() {
            assertEquals(5, CAN_ARRANGE.can_arrange(new int[]{8, 3, 7, 2, 6, 1}));
        }

    @Test
        void test_openai_6() {
            assertEquals(1, CAN_ARRANGE.can_arrange(
                    new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}));
            assertEquals(-1, CAN_ARRANGE.can_arrange(
                    new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> CAN_ARRANGE.can_arrange(null));
        }
}
