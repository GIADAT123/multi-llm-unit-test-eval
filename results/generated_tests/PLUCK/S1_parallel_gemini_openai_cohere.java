package humaneval;

import humaneval.correct.PLUCK;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PLUCKTest {
    @Test
        public void test_gemini_0() {
            int[] input = {4, 2, 3};
            int[] expected = {2, 1};
            assertArrayEquals(expected, PLUCK.pluck(input));
        }

    @Test
        public void test_gemini_1() {
            int[] input = {1, 2, 3};
            int[] expected = {2, 1};
            assertArrayEquals(expected, PLUCK.pluck(input));
        }

    @Test
        public void test_gemini_2() {
            int[] input = {};
            int[] expected = {};
            assertArrayEquals(expected, PLUCK.pluck(input));
        }

    @Test
        public void test_gemini_3() {
            int[] input = {5, 0, 3, 0, 4, 2};
            int[] expected = {0, 1};
            assertArrayEquals(expected, PLUCK.pluck(input));
        }

    @Test
        public void test_gemini_4() {
            int[] input = {1, 3, 5, 7, 9};
            int[] expected = {};
            assertArrayEquals(expected, PLUCK.pluck(input));
        }

    @Test
        public void test_gemini_5() {
            int[] input = {8};
            int[] expected = {8, 0};
            assertArrayEquals(expected, PLUCK.pluck(input));
        }

    @Test
        public void test_gemini_6() {
            int[] input = {7};
            int[] expected = {};
            assertArrayEquals(expected, PLUCK.pluck(input));
        }

    @Test
        public void test_gemini_7() {
            int[] input = {10, 4, 6, 2, 8};
            int[] expected = {2, 3};
            assertArrayEquals(expected, PLUCK.pluck(input));
        }

    @Test
        public void test_gemini_8() {
            int[] input = {4, 0, 2};
            int[] expected = {0, 1};
            assertArrayEquals(expected, PLUCK.pluck(input));
        }

    @Test
        void test_openai_0() {
            assertArrayEquals(new int[]{2, 1}, PLUCK.pluck(new int[]{4, 2, 3}));
        }

    @Test
        void test_openai_1() {
            assertArrayEquals(new int[]{2, 1}, PLUCK.pluck(new int[]{1, 2, 3}));
        }

    @Test
        void test_openai_2() {
            assertArrayEquals(new int[]{}, PLUCK.pluck(new int[]{}));
        }

    @Test
        void test_openai_3() {
            assertArrayEquals(new int[]{}, PLUCK.pluck(new int[]{1, 3, 5, 7}));
        }

    @Test
        void test_openai_4() {
            assertArrayEquals(new int[]{0, 1}, PLUCK.pluck(new int[]{5, 0, 3, 0, 4, 2}));
        }

    @Test
        void test_openai_5() {
            assertArrayEquals(new int[]{8, 0}, PLUCK.pluck(new int[]{8}));
        }

    @Test
        void test_openai_6() {
            assertArrayEquals(new int[]{}, PLUCK.pluck(new int[]{7}));
        }

    @Test
        void test_openai_7() {
            assertArrayEquals(new int[]{0, 0}, PLUCK.pluck(new int[]{0, 2, 4}));
        }

    @Test
        void test_openai_9() {
            assertArrayEquals(new int[]{-4, 1}, PLUCK.pluck(new int[]{-2, -4, 3}));
        }

    @Test
        void test_openai_10() {
            assertArrayEquals(new int[]{-6, 0}, PLUCK.pluck(new int[]{-6, -6, 2}));
        }

    @Test
        void test_openai_11() {
            assertThrows(NullPointerException.class, () -> PLUCK.pluck(null));
        }

    @Test
        void test_openai_12() {
            int[] values = new int[10_000];
            for (int i = 0; i < values.length; i++) {
                values[i] = 2 * i + 1;
            }
            values[7_500] = 2;
            values[9_999] = 0;
    
            assertArrayEquals(new int[]{0, 9_999}, PLUCK.pluck(values));
        }

    @Test
        public void test_cohere_0() {
            int[] input = {4, 2, 3};
            int[] expected = {2, 1};
            int[] actual = PLUCK.pluck(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_1() {
            int[] input = {5, 0, 3, 0, 4, 2};
            int[] expected = {0, 1};
            int[] actual = PLUCK.pluck(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_2() {
            int[] input = {1, 3, 5};
            int[] expected = {};
            int[] actual = PLUCK.pluck(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_3() {
            int[] input = {};
            int[] expected = {};
            int[] actual = PLUCK.pluck(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_4() {
            int[] input = {-2, -4, -6};
            int[] expected = {-6, 2};
            int[] actual = PLUCK.pluck(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_5() {
            int[] input = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
            int[] expected = {2, 1};
            int[] actual = PLUCK.pluck(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_6() {
            int[] input = new int[10000];
            for (int i = 0; i < input.length; i++) {
                input[i] = i % 2 == 0 ? i : i + 1;
            }
            int[] expected = {0, 0};
            int[] actual = PLUCK.pluck(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_7() {
            int[] input = {2};
            int[] expected = {2, 0};
            int[] actual = PLUCK.pluck(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_9() {
            int[] input = {2, 4, 6};
            int[] expected = {2, 0};
            int[] actual = PLUCK.pluck(input);
            assertArrayEquals(expected, actual);
        }
}
