package humaneval;

import humaneval.correct.STRANGE_SORT_LIST;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class STRANGE_SORT_LISTTest {
    @Test
        public void test_gemini_0() {
            List<Integer> input = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
            List<Integer> expected = Arrays.asList(1, 4, 2, 3);
            assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        public void test_gemini_1() {
            List<Integer> input = new ArrayList<>(Arrays.asList(5, 5, 5, 5));
            List<Integer> expected = Arrays.asList(5, 5, 5, 5);
            assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        public void test_gemini_2() {
            List<Integer> input = new ArrayList<>();
            List<Integer> expected = Collections.emptyList();
            assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        public void test_gemini_3() {
            List<Integer> input = new ArrayList<>(Collections.singletonList(42));
            List<Integer> expected = Collections.singletonList(42);
            assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        public void test_gemini_4() {
            List<Integer> input = new ArrayList<>(Arrays.asList(10, 5));
            List<Integer> expected = Arrays.asList(5, 10);
            assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        public void test_gemini_5() {
            List<Integer> input = new ArrayList<>(Arrays.asList(-3, -1, 0, 2, 5));
            // min: -3, max: 5, min: -1, max: 2, min: 0
            List<Integer> expected = Arrays.asList(-3, 5, -1, 2, 0);
            assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        public void test_gemini_6() {
            List<Integer> input = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6));
            // Initial list: [3, 1, 4, 1, 5, 9, 2, 6]
            // min (1), rem: [3, 4, 1, 5, 9, 2, 6]
            // max (9), rem: [3, 4, 1, 5, 2, 6]
            // min (1), rem: [3, 4, 5, 2, 6]
            // max (6), rem: [3, 4, 5, 2]
            // min (2), rem: [3, 4, 5]
            // max (5), rem: [3, 4]
            // min (3), rem: [4]
            // max (4), rem: []
            List<Integer> expected = Arrays.asList(1, 9, 1, 6, 2, 5, 3, 4);
            assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        void test_openai_0() {
            List<Integer> input = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
    
            assertEquals(Arrays.asList(1, 4, 2, 3),
                    STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        void test_openai_1() {
            List<Integer> input = new ArrayList<>(Arrays.asList(5, 1, 4, 2, 3));
    
            assertEquals(Arrays.asList(1, 5, 2, 4, 3),
                    STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        void test_openai_2() {
            List<Integer> input = new ArrayList<>(Arrays.asList(5, 5, 5, 5));
    
            assertEquals(Arrays.asList(5, 5, 5, 5),
                    STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        void test_openai_3() {
            List<Integer> input = new ArrayList<>(Arrays.asList(-3, 7, -1, 4, 0));
    
            assertEquals(Arrays.asList(-3, 7, -1, 4, 0),
                    STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        void test_openai_4() {
            List<Integer> input = new ArrayList<>(Arrays.asList(-8, -2, -5, -1));
    
            assertEquals(Arrays.asList(-8, -1, -5, -2),
                    STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        void test_openai_5() {
            List<Integer> input = new ArrayList<>(Collections.singletonList(42));
    
            assertEquals(Collections.singletonList(42),
                    STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        void test_openai_6() {
            List<Integer> input = new ArrayList<>();
    
            assertEquals(Collections.emptyList(),
                    STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        void test_openai_7() {
            List<Integer> input = new ArrayList<>(Arrays.asList(
                    Integer.MAX_VALUE, 0, Integer.MIN_VALUE));
    
            assertEquals(Arrays.asList(
                            Integer.MIN_VALUE, Integer.MAX_VALUE, 0),
                    STRANGE_SORT_LIST.strange_sort_list(input));
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class,
                    () -> STRANGE_SORT_LIST.strange_sort_list(null));
        }
}
