package humaneval;

import humaneval.correct.SORT_ARRAY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SORT_ARRAYTest {
    @Test
        public void test_gemini_0() {
            int[] input = new int[] {};
            int[] result = SORT_ARRAY.sort_array(input);
            assertNotNull(result);
            assertEquals(0, result.length);
        }

    @Test
        public void test_gemini_1() {
            int[] input = new int[] { 5 };
            int[] result = SORT_ARRAY.sort_array(input);
            assertArrayEquals(new int[] { 5 }, result);
        }

    @Test
        public void test_gemini_2() {
            // [2, 4, 3, 0, 1, 5]
            // First sorted would be: min=0, max=5. Sum = 5 (odd) -> Ascending order
            int[] input = new int[] { 2, 4, 3, 0, 1, 5 };
            int[] result = SORT_ARRAY.sort_array(input);
            assertArrayEquals(new int[] { 0, 1, 2, 3, 4, 5 }, result);
        }

    @Test
        public void test_gemini_3() {
            // [2, 4, 3, 0, 1, 5, 6]
            // First sorted would be: min=0, max=6. Sum = 6 (even) -> Descending order
            int[] input = new int[] { 2, 4, 3, 0, 1, 5, 6 };
            int[] result = SORT_ARRAY.sort_array(input);
            assertArrayEquals(new int[] { 6, 5, 4, 3, 2, 1, 0 }, result);
        }

    @Test
        public void test_gemini_4() {
            // min=1, max=4, sum=5 (odd) -> Ascending
            int[] input = new int[] { 4, 1 };
            int[] result = SORT_ARRAY.sort_array(input);
            assertArrayEquals(new int[] { 1, 4 }, result);
        }

    @Test
        public void test_gemini_5() {
            // min=1, max=3, sum=4 (even) -> Descending
            int[] input = new int[] { 1, 3 };
            int[] result = SORT_ARRAY.sort_array(input);
            assertArrayEquals(new int[] { 3, 1 }, result);
        }

    @Test
        void test_openai_1() {
            int[] input = {2, 4, 3, 0, 1, 5, 6};
    
            assertArrayEquals(new int[]{6, 5, 4, 3, 2, 1, 0}, SORT_ARRAY.sort_array(input));
        }

    @Test
        void test_openai_2() {
            int[] input = {};
    
            assertArrayEquals(new int[]{}, SORT_ARRAY.sort_array(input));
        }

    @Test
        void test_openai_3() {
            assertArrayEquals(new int[]{5}, SORT_ARRAY.sort_array(new int[]{5}));
        }

    @Test
        void test_openai_4() {
            assertArrayEquals(new int[]{1, 2}, SORT_ARRAY.sort_array(new int[]{2, 1}));
        }

    @Test
        void test_openai_5() {
            assertArrayEquals(new int[]{4, 2}, SORT_ARRAY.sort_array(new int[]{2, 4}));
        }

    @Test
        void test_openai_7() {
            assertArrayEquals(new int[]{2, 1, 0}, SORT_ARRAY.sort_array(new int[]{0, 1, 2}));
        }

    @Test
        void test_openai_8() {
            assertArrayEquals(
                    new int[]{0, 1_000_000, Integer.MAX_VALUE},
                    SORT_ARRAY.sort_array(new int[]{Integer.MAX_VALUE, 0, 1_000_000})
            );
        }

    @Test
        void test_openai_9() {
            assertThrows(NullPointerException.class, () -> SORT_ARRAY.sort_array(null));
        }

    @Test
        void test_cohere_0() {
            int[] input = {};
            int[] expected = {};
            int[] actual = SORT_ARRAY.sort_array(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        void test_cohere_1() {
            int[] input = {5};
            int[] expected = {5};
            int[] actual = SORT_ARRAY.sort_array(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        void test_cohere_2() {
            int[] input = {2, 4, 3, 0, 1, 5};
            int[] expected = {0, 1, 2, 3, 4, 5};
            int[] actual = SORT_ARRAY.sort_array(input);
            assertArrayEquals(expected, actual);
        }

    @Test
        void test_cohere_3() {
            int[] input = {2, 4, 3, 0, 1, 5, 6};
            int[] expected = {6, 5, 4, 3, 2, 1, 0};
            int[] actual = SORT_ARRAY.sort_array(input);
            assertArrayEquals(expected, actual);
        }
}
