package humaneval;

import humaneval.correct.WILL_IT_FLY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WILL_IT_FLYTest {
    @Test
        void test_gemini_0() {
            // [1, 2] sum=3, w=5. Less than weight but unbalanced.
            int[] q = {1, 2};
            assertFalse(WILL_IT_FLY.will_it_fly(q, 5));
        }

    @Test
        void test_gemini_1() {
            // [3, 2, 3] sum=8, w=1. Balanced, but sum > w.
            int[] q = {3, 2, 3};
            assertFalse(WILL_IT_FLY.will_it_fly(q, 1));
        }

    @Test
        void test_gemini_2() {
            // [3, 2, 3] sum=8, w=9. Balanced, sum <= w.
            int[] q = {3, 2, 3};
            assertTrue(WILL_IT_FLY.will_it_fly(q, 9));
        }

    @Test
        void test_gemini_3() {
            // [3] sum=3, w=5. Balanced, sum <= w.
            int[] q = {3};
            assertTrue(WILL_IT_FLY.will_it_fly(q, 5));
        }

    @Test
        void test_gemini_4() {
            // [2, 2] sum=4, w=4. Balanced and sum equals w.
            int[] q = {2, 2};
            assertTrue(WILL_IT_FLY.will_it_fly(q, 4));
        }

    @Test
        void test_gemini_5() {
            // [1, 2, 2, 1] sum=6, w=10. Balanced and sum <= w.
            int[] q = {1, 2, 2, 1};
            assertTrue(WILL_IT_FLY.will_it_fly(q, 10));
        }

    @Test
        void test_gemini_6() {
            // [1, 2, 3, 1] sum=7, w=10. Unbalanced.
            int[] q = {1, 2, 3, 1};
            assertFalse(WILL_IT_FLY.will_it_fly(q, 10));
        }

    @Test
        void test_gemini_7() {
            // [-1, 2, -1] sum=0, w=5. Balanced (palindromic), sum <= w.
            int[] q = {-1, 2, -1};
            assertTrue(WILL_IT_FLY.will_it_fly(q, 5));
        }

    @Test
        void test_gemini_8() {
            // [-5, -5] sum=-10, w=-15. Balanced, but sum (-10) > w (-15).
            int[] q = {-5, -5};
            assertFalse(WILL_IT_FLY.will_it_fly(q, -15));
        }

    @Test
        void test_gemini_9() {
            // [] sum=0, w=5. Empty array is vacuously palindromic, sum=0 <= 5.
            int[] q = {};
            assertTrue(WILL_IT_FLY.will_it_fly(q, 5));
        }

    @Test
        void test_openai_0() {
            assertTrue(WILL_IT_FLY.will_it_fly(new int[]{3, 2, 3}, 9));
            assertTrue(WILL_IT_FLY.will_it_fly(new int[]{3}, 5));
            assertTrue(WILL_IT_FLY.will_it_fly(new int[]{1, 2, 2, 1}, 6));
        }

    @Test
        void test_openai_1() {
            assertFalse(WILL_IT_FLY.will_it_fly(new int[]{1, 2}, 5));
            assertFalse(WILL_IT_FLY.will_it_fly(new int[]{1, 2, 3}, 100));
        }

    @Test
        void test_openai_2() {
            assertFalse(WILL_IT_FLY.will_it_fly(new int[]{3, 2, 3}, 1));
            assertFalse(WILL_IT_FLY.will_it_fly(new int[]{1, 2, 2, 1}, 5));
        }

    @Test
        void test_openai_3() {
            assertTrue(WILL_IT_FLY.will_it_fly(new int[]{2, 1, 2}, 5));
        }

    @Test
        void test_openai_4() {
            assertTrue(WILL_IT_FLY.will_it_fly(new int[]{}, 0));
            assertFalse(WILL_IT_FLY.will_it_fly(new int[]{}, -1));
            assertTrue(WILL_IT_FLY.will_it_fly(new int[]{0}, 0));
            assertFalse(WILL_IT_FLY.will_it_fly(new int[]{1}, 0));
        }

    @Test
        void test_openai_5() {
            assertTrue(WILL_IT_FLY.will_it_fly(new int[]{-2, 1, -2}, -3));
            assertFalse(WILL_IT_FLY.will_it_fly(new int[]{-2, 1, -2}, -4));
            assertFalse(WILL_IT_FLY.will_it_fly(new int[]{-1, 2, -3}, 100));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> WILL_IT_FLY.will_it_fly(null, 0));
        }
}
