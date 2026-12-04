package humaneval;

import humaneval.correct.COMPARE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class COMPARETest {
    @Test
        public void test_gemini_0() {
            int[] game = {1, 2, 3, 4, 5};
            int[] guess = {1, 5, 3, 2, 6};
            int[] expected = {0, 3, 0, 2, 1};
            assertArrayEquals(expected, COMPARE.compare(game, guess));
        }

    @Test
        public void test_gemini_1() {
            int[] game = {10, 20, 30};
            int[] guess = {10, 20, 30};
            int[] expected = {0, 0, 0};
            assertArrayEquals(expected, COMPARE.compare(game, guess));
        }

    @Test
        public void test_gemini_2() {
            int[] game = {1, 2, 3};
            int[] guess = {4, 5, 6};
            int[] expected = {3, 3, 3};
            assertArrayEquals(expected, COMPARE.compare(game, guess));
        }

    @Test
        public void test_gemini_3() {
            int[] game = {-1, -5, 10};
            int[] guess = {-3, 5, -10};
            int[] expected = {2, 10, 20};
            assertArrayEquals(expected, COMPARE.compare(game, guess));
        }

    @Test
        public void test_gemini_4() {
            int[] game = {0, 0, -5};
            int[] guess = {5, -5, 0};
            int[] expected = {5, 5, 5};
            assertArrayEquals(expected, COMPARE.compare(game, guess));
        }

    @Test
        public void test_gemini_5() {
            int[] game = {42};
            int[] guess = {40};
            int[] expected = {2};
            assertArrayEquals(expected, COMPARE.compare(game, guess));
        }

    @Test
        public void test_gemini_6() {
            int[] game = {};
            int[] guess = {};
            int[] expected = {};
            assertArrayEquals(expected, COMPARE.compare(game, guess));
        }

    @Test
        void test_openai_0() {
            int[] game = {1, 2, 3, 4};
            int[] guess = {1, 3, 1, 4};
    
            assertArrayEquals(new int[]{0, 1, 2, 0}, COMPARE.compare(game, guess));
        }

    @Test
        void test_openai_1() {
            int[] game = {-5, 4, -2};
            int[] guess = {3, -1, -2};
    
            assertArrayEquals(new int[]{8, 5, 0}, COMPARE.compare(game, guess));
        }

    @Test
        void test_openai_2() {
            int[] game = {Integer.MIN_VALUE};
            int[] guess = {Integer.MAX_VALUE};
    
            // The implementation computes int subtraction and Math.abs, which overflow here.
            assertArrayEquals(new int[]{1}, COMPARE.compare(game, guess));
        }

    @Test
        void test_openai_3() {
            assertArrayEquals(new int[0], COMPARE.compare(new int[0], new int[0]));
        }

    @Test
        void test_openai_4() {
            assertThrows(NullPointerException.class, () -> COMPARE.compare(null, null));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> COMPARE.compare(new int[]{1}, null));
        }

    @Test
        void test_openai_6() {
            assertThrows(ArrayIndexOutOfBoundsException.class,
                    () -> COMPARE.compare(new int[]{1, 2}, new int[]{1}));
        }

    @Test
        void test_openai_7() {
            assertArrayEquals(new int[]{0},
                    COMPARE.compare(new int[]{7}, new int[]{7, 10}));
        }

    @Test
        public void test_cohere_0() {
            int[] game1 = {10, 20, 30};
            int[] guess1 = {10, 20, 30};
            int[] expected1 = {0, 0, 0};
            assertArrayEquals(expected1, COMPARE.compare(game1, guess1));
        }

    @Test
        public void test_cohere_1() {
            int[] game2 = {-5, -10, -20};
            int[] guess2 = {-5, -10, -25};
            int[] expected2 = {0, 0, 5};
            assertArrayEquals(expected2, COMPARE.compare(game2, guess2));
        }

    @Test
        public void test_cohere_2() {
            int[] game3 = {1, 100, 200};
            int[] guess3 = {0, 100, 201};
            int[] expected3 = {1, 0, 1};
            assertArrayEquals(expected3, COMPARE.compare(game3, guess3));
        }

    @Test
        public void test_cohere_3() {
            int[] game4 = {};
            int[] guess4 = {};
            int[] expected4 = {};
            assertArrayEquals(expected4, COMPARE.compare(game4, guess4));
        }
}
