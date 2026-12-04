package humaneval;

import humaneval.correct.MEDIAN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MEDIANTest {
    @Test
        public void test_gemini_0() {
            int[] input = {3, 1, 2, 4, 5};
            assertEquals(3.0, MEDIAN.median(input), 0.0001);
        }

    @Test
        public void test_gemini_2() {
            int[] input = {42};
            assertEquals(42.0, MEDIAN.median(input), 0.0001);
        }

    @Test
        public void test_gemini_3() {
            int[] input = {10, 20};
            assertEquals(15.0, MEDIAN.median(input), 0.0001);
        }

    @Test
        public void test_gemini_4() {
            int[] input = {1, 2, 3, 4, 5, 6};
            assertEquals(3.5, MEDIAN.median(input), 0.0001);
        }

    @Test
        public void test_gemini_5() {
            int[] input = {6, 5, 4, 3, 2, 1};
            assertEquals(3.5, MEDIAN.median(input), 0.0001);
        }

    @Test
        public void test_gemini_6() {
            int[] input = {-5, -1, -3, -4, -2};
            assertEquals(-3.0, MEDIAN.median(input), 0.0001);
        }

    @Test
        void test_openai_0() {
            assertEquals(3.0, MEDIAN.median(new int[]{3, 1, 2, 4, 5}));
        }

    @Test
        void test_openai_2() {
            assertEquals(7.0, MEDIAN.median(new int[]{7}));
        }

    @Test
        void test_openai_3() {
            assertEquals(2.5, MEDIAN.median(new int[]{5, 0}));
        }

    @Test
        void test_openai_5() {
            assertEquals(4.0, MEDIAN.median(new int[]{4, 4, 4, 4, 4}));
            assertEquals(2.0, MEDIAN.median(new int[]{1, 2, 2, 3}));
        }

    @Test
        void test_openai_6() {
            assertEquals(-0.5, MEDIAN.median(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
        }

    @Test
        void test_openai_7() {
            assertThrows(IndexOutOfBoundsException.class, () -> MEDIAN.median(new int[]{}));
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class, () -> MEDIAN.median(null));
        }

    @Test
        public void test_cohere_0() {
            int[] list = {3, 1, 2, 4, 5};
            double expected = 3;
            double actual = MEDIAN.median(list);
            assertEquals(expected, actual);
        }
}
