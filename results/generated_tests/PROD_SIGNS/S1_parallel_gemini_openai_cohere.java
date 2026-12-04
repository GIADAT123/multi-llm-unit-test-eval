package humaneval;

import humaneval.correct.PROD_SIGNS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PROD_SIGNSTest {
    @Test
        public void test_gemini_0() {
            // [1, 2, 2, -4] -> sum of magnitudes = 1 + 2 + 2 + 4 = 9
            // product of signs = 1 * 1 * 1 * (-1) = -1
            // result = -1 * 9 = -9
            int[] arr = {1, 2, 2, -4};
            assertEquals(-9, PROD_SIGNS.prod_signs(arr));
        }

    @Test
        public void test_gemini_1() {
            // [0, 1] -> sum of magnitudes = 0 + 1 = 1
            // product of signs contains 0, so product = 0
            // result = 0 * 1 = 0
            int[] arr = {0, 1};
            assertEquals(0, PROD_SIGNS.prod_signs(arr));
        }

    @Test
        public void test_gemini_2() {
            // Note: return -10 for empty arr.
            int[] arr = {};
            assertEquals(-10, PROD_SIGNS.prod_signs(arr));
        }

    @Test
        public void test_gemini_3() {
            // [1, 3, 5] -> sum of magnitudes = 9, prod of signs = 1 -> 9
            int[] arr = {1, 3, 5};
            assertEquals(9, PROD_SIGNS.prod_signs(arr));
        }

    @Test
        public void test_gemini_4() {
            // [-2, -3] -> sum of magnitudes = 5, prod of signs = (-1) * (-1) = 1 -> 5
            int[] arr = {-2, -3};
            assertEquals(5, PROD_SIGNS.prod_signs(arr));
        }

    @Test
        public void test_gemini_5() {
            // [-1, -2, -3] -> sum of magnitudes = 6, prod of signs = -1 -> -6
            int[] arr = {-1, -2, -3};
            assertEquals(-6, PROD_SIGNS.prod_signs(arr));
        }

    @Test
        public void test_gemini_6() {
            // [0] -> sum = 0, prod = 0 -> 0
            int[] arr = {0};
            assertEquals(0, PROD_SIGNS.prod_signs(arr));
        }

    @Test
        public void test_gemini_7() {
            // [5] -> sum = 5, prod = 1 -> 5
            int[] arr = {5};
            assertEquals(5, PROD_SIGNS.prod_signs(arr));
        }

    @Test
        public void test_gemini_8() {
            // [-5] -> sum = 5, prod = -1 -> -5
            int[] arr = {-5};
            assertEquals(-5, PROD_SIGNS.prod_signs(arr));
        }

    @Test
        void test_openai_0() {
            assertEquals(9, PROD_SIGNS.prod_signs(new int[]{1, 2, 2, 4}));
        }

    @Test
        void test_openai_1() {
            assertEquals(-9, PROD_SIGNS.prod_signs(new int[]{1, 2, 2, -4}));
            assertEquals(-6, PROD_SIGNS.prod_signs(new int[]{-1, -2, -3}));
        }

    @Test
        void test_openai_2() {
            assertEquals(10, PROD_SIGNS.prod_signs(new int[]{-1, -2, 3, 4}));
        }

    @Test
        void test_openai_3() {
            assertEquals(0, PROD_SIGNS.prod_signs(new int[]{0, 1}));
            assertEquals(0, PROD_SIGNS.prod_signs(new int[]{-3, 0, 5}));
            assertEquals(0, PROD_SIGNS.prod_signs(new int[]{0}));
        }

    @Test
        void test_openai_4() {
            assertEquals(7, PROD_SIGNS.prod_signs(new int[]{7}));
            assertEquals(-7, PROD_SIGNS.prod_signs(new int[]{-7}));
        }

    @Test
        void test_openai_5() {
            assertEquals(-10, PROD_SIGNS.prod_signs(new int[]{}));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> PROD_SIGNS.prod_signs(null));
        }
}
