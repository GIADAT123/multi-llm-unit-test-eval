package humaneval;

import humaneval.correct.SORT_THIRD;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SORT_THIRDTest {
    @Test
        public void test_gemini_0() {
            // Elements at indices 0, 3, 6 (the thirds) are 5, 2, 9. Sorted: 2, 5, 9.
            // Other elements remain in their original positions.
            List<Integer> input = Arrays.asList(5, 6, 3, 2, 8, 1, 9);
            List<Integer> expected = Arrays.asList(2, 6, 3, 5, 8, 1, 9);
            List<Integer> actual = SORT_THIRD.sort_third(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            List<Integer> input = Collections.emptyList();
            List<Integer> expected = Collections.emptyList();
            List<Integer> actual = SORT_THIRD.sort_third(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            List<Integer> input = Collections.singletonList(42);
            List<Integer> expected = Collections.singletonList(42);
            List<Integer> actual = SORT_THIRD.sort_third(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            List<Integer> input = Arrays.asList(10, 20);
            // Index 0 is 10 (the only third), others unchanged.
            List<Integer> expected = Arrays.asList(10, 20);
            List<Integer> actual = SORT_THIRD.sort_third(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            List<Integer> input = Arrays.asList(3, 2, 1);
            // Thirds at indices 0 (3). Only one element at a third position, so it stays 3.
            List<Integer> expected = Arrays.asList(3, 2, 1);
            List<Integer> actual = SORT_THIRD.sort_third(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            // Thirds at indices 0, 3, 6, 9 are: 9, 6, 3, 0. Sorted: 0, 3, 6, 9.
            List<Integer> input = Arrays.asList(9, 1, 1, 6, 2, 2, 3, 3, 3, 0);
            List<Integer> expected = Arrays.asList(0, 1, 1, 3, 2, 2, 6, 3, 3, 9);
            List<Integer> actual = SORT_THIRD.sort_third(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            // Thirds at indices 0, 3, 6 are: -1, -5, -3. Sorted: -5, -3, -1.
            List<Integer> input = Arrays.asList(-1, 10, 20, -5, 30, 40, -3);
            List<Integer> expected = Arrays.asList(-5, 10, 20, -3, 30, 40, -1);
            List<Integer> actual = SORT_THIRD.sort_third(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_7() {
            // Thirds at indices 0, 3, 6 are: 1, 2, 3 (already sorted).
            List<Integer> input = Arrays.asList(1, 9, 9, 2, 8, 8, 3);
            List<Integer> expected = Arrays.asList(1, 9, 9, 2, 8, 8, 3);
            List<Integer> actual = SORT_THIRD.sort_third(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            List<Integer> input = Arrays.asList(9, 8, 7, 3, 6, 5, 1, 4, 2);
    
            assertEquals(
                    Arrays.asList(1, 8, 7, 3, 6, 5, 9, 4, 2),
                    SORT_THIRD.sort_third(input)
            );
        }

    @Test
        void test_openai_1() {
            List<Integer> input = Arrays.asList(5, -1, 10, -3, 2, 0, 4, 7, -8);
    
            assertEquals(
                    Arrays.asList(-3, -1, 10, 4, 2, 0, 5, 7, -8),
                    SORT_THIRD.sort_third(input)
            );
        }

    @Test
        void test_openai_2() {
            List<Integer> input = Arrays.asList(4, 99, -7, 1, 99, -7, 3);
    
            assertEquals(
                    Arrays.asList(1, 99, -7, 3, 99, -7, 4),
                    SORT_THIRD.sort_third(input)
            );
        }

    @Test
        void test_openai_3() {
            assertEquals(Collections.emptyList(), SORT_THIRD.sort_third(Collections.emptyList()));
        }

    @Test
        void test_openai_4() {
            assertEquals(Collections.singletonList(-5),
                    SORT_THIRD.sort_third(Collections.singletonList(-5)));
        }

    @Test
        void test_openai_5() {
            assertEquals(Arrays.asList(2, 1),
                    SORT_THIRD.sort_third(Arrays.asList(2, 1)));
            assertEquals(Arrays.asList(3, 2, 1),
                    SORT_THIRD.sort_third(Arrays.asList(3, 2, 1)));
        }

    @Test
        void test_openai_6() {
            assertEquals(Arrays.asList(1, 20, 30, 4),
                    SORT_THIRD.sort_third(Arrays.asList(4, 20, 30, 1)));
            assertEquals(Arrays.asList(1, 20, 30, 4, 50),
                    SORT_THIRD.sort_third(Arrays.asList(4, 20, 30, 1, 50)));
            assertEquals(Arrays.asList(1, 20, 30, 4, 50, 60),
                    SORT_THIRD.sort_third(Arrays.asList(4, 20, 30, 1, 50, 60)));
        }

    @Test
        void test_openai_7() {
            List<Integer> input = Arrays.asList(9, 8, 7, 3, 6, 5);
            List<Integer> original = Arrays.asList(9, 8, 7, 3, 6, 5);
    
            SORT_THIRD.sort_third(input);
    
            assertEquals(original, input);
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class, () -> SORT_THIRD.sort_third(null));
        }
}
