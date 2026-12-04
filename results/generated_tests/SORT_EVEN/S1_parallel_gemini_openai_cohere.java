package humaneval;

import humaneval.correct.SORT_EVEN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SORT_EVENTest {
    @Test
        public void test_gemini_0() {
            int[] input = {1, 2, 3, 4};
            int[] expected = {1, 2, 3, 4};
            assertArrayEquals(expected, SORT_EVEN.sort_even(input));
        }

    @Test
        public void test_gemini_1() {
            int[] input = {5, 3, -5, 2, -3, 3, 9, 0, 123, 1, -10};
            int[] expected = {-10, 3, -5, 2, -3, 3, 5, 0, 9, 1, 123};
            assertArrayEquals(expected, SORT_EVEN.sort_even(input));
        }

    @Test
        public void test_gemini_2() {
            int[] input = {42};
            int[] expected = {42};
            assertArrayEquals(expected, SORT_EVEN.sort_even(input));
        }

    @Test
        public void test_gemini_3() {
            int[] input = {10, 5};
            int[] expected = {10, 5};
            assertArrayEquals(expected, SORT_EVEN.sort_even(input));
        }

    @Test
        public void test_gemini_4() {
            int[] input = {20, 5, 10, 15};
            int[] expected = {10, 5, 20, 15};
            assertArrayEquals(expected, SORT_EVEN.sort_even(input));
        }

    @Test
        public void test_gemini_5() {
            int[] input = {};
            int[] expected = {};
            assertArrayEquals(expected, SORT_EVEN.sort_even(input));
        }

    @Test
        public void test_gemini_6() {
            int[] input = {-2, -5, -1, -3, -4};
            int[] expected = {-4, -5, -2, -3, -1};
            assertArrayEquals(expected, SORT_EVEN.sort_even(input));
        }

    @Test
        public void test_gemini_7() {
            int[] input = {4, 9, 1, 8, 4, 7};
            int[] expected = {1, 9, 4, 8, 4, 7};
            assertArrayEquals(expected, SORT_EVEN.sort_even(input));
        }

    @Test
        void test_openai_0() {
            assertArrayEquals(
                    new int[]{1, 9, 2, 8, 3, 7},
                    SORT_EVEN.sort_even(new int[]{3, 9, 1, 8, 2, 7})
            );
        }

    @Test
        void test_openai_1() {
            assertArrayEquals(
                    new int[]{-5, 10, 0, 20, 4},
                    SORT_EVEN.sort_even(new int[]{4, 10, -5, 20, 0})
            );
        }

    @Test
        void test_openai_2() {
            assertArrayEquals(new int[]{42}, SORT_EVEN.sort_even(new int[]{42}));
        }

    @Test
        void test_openai_3() {
            assertArrayEquals(new int[]{-3, 8}, SORT_EVEN.sort_even(new int[]{-3, 8}));
        }

    @Test
        void test_openai_4() {
            assertArrayEquals(new int[0], SORT_EVEN.sort_even(new int[0]));
        }

    @Test
        void test_openai_5() {
            assertArrayEquals(
                    new int[]{Integer.MIN_VALUE, 11, -1, 22, Integer.MAX_VALUE},
                    SORT_EVEN.sort_even(new int[]{
                            Integer.MAX_VALUE, 11, Integer.MIN_VALUE, 22, -1
                    })
            );
        }

    @Test
        void test_openai_6() {
            int[] input = {5, 6, 1, 7, 3};
            int[] original = input.clone();
    
            SORT_EVEN.sort_even(input);
    
            assertArrayEquals(original, input);
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class, () -> SORT_EVEN.sort_even(null));
        }

    @Test
        public void test_cohere_0() {
            int[] input = {2, 4, 6, 8, 10};
            int[] expected = {2, 4, 6, 8, 10};
            int[] actual = SORT_EVEN.sort_even(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_3() {
            int[] input = {};
            int[] expected = {};
            int[] actual = SORT_EVEN.sort_even(input);
            assertArrayEquals(expected, actual);
        }
}
