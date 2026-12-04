package humaneval;

import humaneval.correct.BELOW_THRESHOLD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BELOW_THRESHOLDTest {
    @Test
        public void test_gemini_0() {
            int[] l = {1, 2, 4, 10};
            int t = 100;
            assertTrue(BELOW_THRESHOLD.below_threshold(l, t));
        }

    @Test
        public void test_gemini_1() {
            int[] l = {1, 20, 4, 10};
            int t = 5;
            assertFalse(BELOW_THRESHOLD.below_threshold(l, t));
        }

    @Test
        public void test_gemini_2() {
            int[] l = {4};
            int t = 5;
            assertTrue(BELOW_THRESHOLD.below_threshold(l, t));
        }

    @Test
        public void test_gemini_3() {
            int[] l = {};
            int t = 10;
            assertTrue(BELOW_THRESHOLD.below_threshold(l, t));
        }

    @Test
        public void test_gemini_4() {
            int[] l = {-10, -5, -1};
            int t = 0;
            assertTrue(BELOW_THRESHOLD.below_threshold(l, t));
        }

    @Test
        public void test_gemini_5() {
            int[] l = {-10, -5, 0};
            int t = -2;
            assertFalse(BELOW_THRESHOLD.below_threshold(l, t));
        }

    @Test
        void test_openai_0() {
            assertTrue(BELOW_THRESHOLD.below_threshold(new int[]{1, 2, 4, 10}, 100));
        }

    @Test
        void test_openai_1() {
            assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{1, 20, 4, 10}, 5));
            assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{5}, 5));
            assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{6}, 5));
        }

    @Test
        void test_openai_2() {
            assertTrue(BELOW_THRESHOLD.below_threshold(new int[]{4}, 5));
        }

    @Test
        void test_openai_3() {
            assertTrue(BELOW_THRESHOLD.below_threshold(new int[]{-10, -5, -1}, 0));
            assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{-10, 0, -1}, 0));
            assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{-10, 2, -1}, 0));
        }

    @Test
        void test_openai_4() {
            assertTrue(BELOW_THRESHOLD.below_threshold(new int[]{}, 0));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class,
                    () -> BELOW_THRESHOLD.below_threshold(null, 0));
        }

    @Test
        void test_openai_6() {
            assertTrue(BELOW_THRESHOLD.below_threshold(new int[]{Integer.MIN_VALUE}, Integer.MAX_VALUE));
            assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{Integer.MAX_VALUE}, Integer.MAX_VALUE));
        }
}
