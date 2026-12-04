package humaneval;

import humaneval.correct.SMALLEST_CHANGE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SMALLEST_CHANGETest {
    @Test
        public void test_gemini_0() {
            int[] arr = {1, 2, 3, 5, 4, 7, 9, 6};
            assertEquals(4, SMALLEST_CHANGE.smallest_change(arr));
        }

    @Test
        public void test_gemini_1() {
            int[] arr = {1, 2, 3, 4, 3, 2, 2};
            assertEquals(1, SMALLEST_CHANGE.smallest_change(arr));
        }

    @Test
        public void test_gemini_2() {
            int[] arr = {1, 2, 3, 2, 1};
            assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
        }

    @Test
        public void test_gemini_3() {
            int[] arr = {};
            assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
        }

    @Test
        public void test_gemini_4() {
            int[] arr = {42};
            assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
        }

    @Test
        public void test_gemini_5() {
            int[] arr = {5, 5};
            assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
        }

    @Test
        public void test_gemini_6() {
            int[] arr = {5, 6};
            assertEquals(1, SMALLEST_CHANGE.smallest_change(arr));
        }

    @Test
        public void test_gemini_7() {
            int[] arr = {1, 2, 2, 1};
            assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
        }

    @Test
        public void test_gemini_8() {
            int[] arr = {-1, -2, 3, -2, -1};
            assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
        }

    @Test
        void test_openai_0() {
            assertEquals(4, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 5, 4, 7, 9, 6}));
            assertEquals(1, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 4, 3, 2, 2}));
            assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 2, 1}));
        }

    @Test
        void test_openai_1() {
            assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{7}));
            assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{4, 4}));
            assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 2, 1}));
            assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{-5, 0, 8, 0, -5}));
        }

    @Test
        void test_openai_2() {
            assertEquals(1, SMALLEST_CHANGE.smallest_change(new int[]{1, 2}));
            assertEquals(2, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 4}));
            assertEquals(3, SMALLEST_CHANGE.smallest_change(new int[]{1, 2, 3, 4, 5, 6}));
        }

    @Test
        void test_openai_3() {
            assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{}));
            assertEquals(0, SMALLEST_CHANGE.smallest_change(new int[]{42}));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> SMALLEST_CHANGE.smallest_change(null));
        }

    @Test
        public void test_cohere_0() {
            int[] arr = {1, 2, 3, 5, 4, 7, 9, 6};
            int expected = 4;
            int actual = SMALLEST_CHANGE.smallest_change(arr);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_1() {
            int[] arr = {1, 2, 3, 2, 1};
            int expected = 0;
            int actual = SMALLEST_CHANGE.smallest_change(arr);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_2() {
            int[] arr = {1};
            int expected = 0;
            int actual = SMALLEST_CHANGE.smallest_change(arr);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_3() {
            int[] arr = {};
            int expected = 0;
            int actual = SMALLEST_CHANGE.smallest_change(arr);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_4() {
            int[] arr = null;
            assertThrows(NullPointerException.class, () -> SMALLEST_CHANGE.smallest_change(arr));
        }

    @Test
        public void test_cohere_5() {
            int[] arr = {-1, -2, -3, -5, -4, -7, -9, -6};
            int expected = 4;
            int actual = SMALLEST_CHANGE.smallest_change(arr);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_6() {
            int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
            int expected = 4;
            int actual = SMALLEST_CHANGE.smallest_change(arr);
            assertEquals(expected, actual);
        }
}
