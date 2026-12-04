package humaneval;

import humaneval.correct.LARGEST_SMALLEST_INTEGERS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class LARGEST_SMALLEST_INTEGERSTest {
    @Test
        public void test_gemini_0() {
            int[] input = {-3, -1, -5, 2, 4, 1, 3};
            int[] expected = {-1, 1};
            assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
        }

    @Test
        public void test_gemini_1() {
            int[] input = {2, 4, 1, 3, 5, 7};
            int[] expected = {0, 1};
            assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
        }

    @Test
        public void test_gemini_2() {
            int[] input = {-2, -4, -1, -3, -5, -7};
            int[] expected = {-1, 0};
            assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
        }

    @Test
        public void test_gemini_3() {
            int[] input = {};
            int[] expected = {0, 0};
            assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
        }

    @Test
        public void test_gemini_4() {
            int[] input = {0};
            int[] expected = {0, 0};
            assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
        }

    @Test
        public void test_gemini_5() {
            int[] input = {0, -5, 0, 10, -2};
            int[] expected = {-2, 10};
            assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
        }

    @Test
        public void test_gemini_6() {
            int[] input = {-10};
            int[] expected = {-10, 0};
            assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
        }

    @Test
        public void test_gemini_7() {
            int[] input = {10};
            int[] expected = {0, 10};
            assertArrayEquals(expected, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(input));
        }

    @Test
        void test_openai_0() {
            assertArrayEquals(
                    new int[]{-2, 1},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                            new int[]{-9, -2, 4, 1, 3})
            );
        }

    @Test
        void test_openai_1() {
            assertArrayEquals(
                    new int[]{0, 1},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                            new int[]{2, 4, 1, 3, 5, 7})
            );
            assertArrayEquals(
                    new int[]{-1, 0},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                            new int[]{-5, -1, -3})
            );
        }

    @Test
        void test_openai_2() {
            assertArrayEquals(
                    new int[]{0, 0},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(new int[]{})
            );
            assertArrayEquals(
                    new int[]{0, 0},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(new int[]{0})
            );
            assertArrayEquals(
                    new int[]{0, 0},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                            new int[]{0, 0, 0})
            );
        }

    @Test
        void test_openai_3() {
            assertArrayEquals(
                    new int[]{-3, 2},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                            new int[]{0, -3, 0, 2, 0})
            );
        }

    @Test
        void test_openai_4() {
            assertArrayEquals(
                    new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                            new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE})
            );
            assertArrayEquals(
                    new int[]{-1, 1},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(
                            new int[]{Integer.MIN_VALUE, -1, 1, Integer.MAX_VALUE})
            );
        }

    @Test
        void test_openai_5() {
            assertArrayEquals(
                    new int[]{-7, 0},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(new int[]{-7})
            );
            assertArrayEquals(
                    new int[]{0, 7},
                    LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(new int[]{7})
            );
        }

    @Test
        void test_openai_6() {
            assertThrows(
                    NullPointerException.class,
                    () -> LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(null)
            );
        }

    @Test
        public void test_cohere_0() {
            int[] test1 = {2, 4, 1, 3, 5, 7};
            int[] expected1 = {0, 1};
            assertArrayEquals(expected1, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test1));
    
            int[] test2 = {};
            int[] expected2 = {0, 0};
            assertArrayEquals(expected2, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test2));
    
            int[] test3 = {0};
            int[] expected3 = {0, 0};
            assertArrayEquals(expected3, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test3));
    
            int[] test4 = {-5, -3, -1, 1, 3, 5};
            int[] expected4 = {-1, 1};
            assertArrayEquals(expected4, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test4));
    
            int[] test5 = {-10, -20, -30};
            int[] expected5 = {-10, 0};
            assertArrayEquals(expected5, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test5));
    
            int[] test6 = {10, 20, 30};
            int[] expected6 = {0, 10};
            assertArrayEquals(expected6, LARGEST_SMALLEST_INTEGERS.largest_smallest_integers(test6));
        }
}
