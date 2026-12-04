package humaneval;

import humaneval.correct.SKJKASDKD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SKJKASDKDTest {
    @Test
        public void test_gemini_1() {
            int[] lst = {0, 3, 2, 1, 3, 5, 7, 4, 5, 5, 5, 2, 181, 32, 4, 32, 3, 2, 32, 324, 4, 3};
            // Largest prime is 181. Sum of digits = 1 + 8 + 1 = 10.
            assertEquals(10, SKJKASDKD.skjkasdkd(lst));
        }

    @Test
        public void test_gemini_2() {
            int[] lst = {1, 0, 1, 8, 2, 4597, 2, 1, 3, 40, 1, 2, 1, 2, 4, 2, 5, 1};
            // Largest prime is 4597. Sum of digits = 4 + 5 + 9 + 7 = 25.
            assertEquals(25, SKJKASDKD.skjkasdkd(lst));
        }

    @Test
        public void test_gemini_3() {
            int[] lst = {1, 3, 1, 32, 5107, 34, 83278, 109, 163, 23, 2323, 32, 30, 1, 9, 3};
            // Largest prime is 5107. Sum of digits = 5 + 1 + 0 + 7 = 13.
            assertEquals(13, SKJKASDKD.skjkasdkd(lst));
        }

    @Test
        public void test_gemini_4() {
            int[] lst = {0, 724, 32, 71, 99, 32, 6, 0, 5, 91, 83, 0, 5, 6};
            // Largest prime is 83. Sum of digits = 8 + 3 = 11.
            assertEquals(11, SKJKASDKD.skjkasdkd(lst));
        }

    @Test
        public void test_gemini_5() {
            int[] lst = {0, 81, 12, 3, 1, 21};
            // Largest prime is 3. Sum of digits = 3.
            assertEquals(3, SKJKASDKD.skjkasdkd(lst));
        }

    @Test
        public void test_gemini_6() {
            int[] lst = {0, 8, 1, 2, 1, 7};
            // Largest prime is 7. Sum of digits = 7.
            assertEquals(7, SKJKASDKD.skjkasdkd(lst));
        }

    @Test
        public void test_gemini_8() {
            int[] lst = {13};
            // Largest prime is 13. Sum of digits = 1 + 3 = 4.
            assertEquals(4, SKJKASDKD.skjkasdkd(lst));
        }

    @Test
        void test_openai_0() {
            assertEquals(10, SKJKASDKD.skjkasdkd(new int[]{
                    0, 3, 2, 1, 3, 5, 7, 4, 5, 5, 5, 2, 181, 32, 4, 32, 3, 2, 32, 324, 4, 3
            }));
            assertEquals(25, SKJKASDKD.skjkasdkd(new int[]{
                    1, 0, 1, 8, 2, 4597, 2, 1, 3, 40, 1, 2, 1, 2, 4, 2, 5, 1
            }));
            assertEquals(13, SKJKASDKD.skjkasdkd(new int[]{
                    1, 3, 1, 32, 5107, 34, 83278, 109, 163, 23, 2323, 32, 30, 1, 9, 3
            }));
            assertEquals(11, SKJKASDKD.skjkasdkd(new int[]{
                    0, 724, 32, 71, 99, 32, 6, 0, 5, 91, 83, 0, 5, 6
            }));
            assertEquals(3, SKJKASDKD.skjkasdkd(new int[]{0, 81, 12, 3, 1, 21}));
            assertEquals(7, SKJKASDKD.skjkasdkd(new int[]{0, 8, 1, 2, 1, 7}));
        }

    @Test
        void test_openai_1() {
            assertEquals(2, SKJKASDKD.skjkasdkd(new int[]{2}));
            assertEquals(3, SKJKASDKD.skjkasdkd(new int[]{2, 3}));
            assertEquals(7, SKJKASDKD.skjkasdkd(new int[]{2, 3, 5, 7}));
            assertEquals(2, SKJKASDKD.skjkasdkd(new int[]{2, 2, 2}));
        }

    @Test
        void test_openai_4() {
            assertEquals(0, SKJKASDKD.skjkasdkd(new int[]{}));
        }

    @Test
        void test_openai_6() {
            assertTrue(SKJKASDKD.is_prime(2));
            assertTrue(SKJKASDKD.is_prime(3));
            assertTrue(SKJKASDKD.is_prime(5));
            assertFalse(SKJKASDKD.is_prime(4));
            assertFalse(SKJKASDKD.is_prime(9));
            assertFalse(SKJKASDKD.is_prime(25));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> SKJKASDKD.skjkasdkd(null));
        }
}
