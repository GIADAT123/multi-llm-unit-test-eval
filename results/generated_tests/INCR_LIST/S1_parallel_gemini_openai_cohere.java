package humaneval;

import humaneval.correct.INCR_LIST;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class INCR_LISTTest {
    @Test
        public void test_gemini_0() {
            List<Integer> input = Arrays.asList(1, 2, 3);
            List<Integer> expected = Arrays.asList(2, 3, 4);
            List<Integer> actual = INCR_LIST.incr_list(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            List<Integer> input = Arrays.asList(5, 3, 5, 2, 3, 3, 9, 0, 123);
            List<Integer> expected = Arrays.asList(6, 4, 6, 3, 4, 4, 10, 1, 124);
            List<Integer> actual = INCR_LIST.incr_list(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            List<Integer> input = Collections.emptyList();
            List<Integer> expected = Collections.emptyList();
            List<Integer> actual = INCR_LIST.incr_list(input);
            assertEquals(expected, actual);
            assertTrue(actual.isEmpty());
        }

    @Test
        public void test_gemini_3() {
            List<Integer> input = Arrays.asList(-5, -1, 0, 1, 5);
            List<Integer> expected = Arrays.asList(-4, 0, 1, 2, 6);
            List<Integer> actual = INCR_LIST.incr_list(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            List<Integer> input = Collections.singletonList(41);
            List<Integer> expected = Collections.singletonList(42);
            List<Integer> actual = INCR_LIST.incr_list(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            List<Integer> input = Arrays.asList(Integer.MAX_VALUE - 1, Integer.MIN_VALUE);
            List<Integer> expected = Arrays.asList(Integer.MAX_VALUE, Integer.MIN_VALUE + 1);
            List<Integer> actual = INCR_LIST.incr_list(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(
                    Arrays.asList(2, 3, 4),
                    INCR_LIST.incr_list(Arrays.asList(1, 2, 3))
            );
            assertEquals(
                    Arrays.asList(6, 4, 6, 3, 4, 4, 10, 1, 124),
                    INCR_LIST.incr_list(Arrays.asList(5, 3, 5, 2, 3, 3, 9, 0, 123))
            );
        }

    @Test
        void test_openai_1() {
            assertEquals(
                    Arrays.asList(-4, -1, 0, 1),
                    INCR_LIST.incr_list(Arrays.asList(-5, -2, -1, 0))
            );
            assertEquals(
                    Collections.singletonList(Integer.MIN_VALUE + 1),
                    INCR_LIST.incr_list(Collections.singletonList(Integer.MIN_VALUE))
            );
            assertEquals(
                    Collections.singletonList(Integer.MIN_VALUE),
                    INCR_LIST.incr_list(Collections.singletonList(Integer.MAX_VALUE))
            );
        }

    @Test
        void test_openai_2() {
            List<Integer> result = INCR_LIST.incr_list(Collections.emptyList());
    
            assertNotNull(result);
            assertTrue(result.isEmpty());
        }

    @Test
        void test_openai_3() {
            assertEquals(
                    Arrays.asList(8, 3, 8, 3),
                    INCR_LIST.incr_list(Arrays.asList(7, 2, 7, 2))
            );
        }

    @Test
        void test_openai_4() {
            List<Integer> input = Arrays.asList(1, -1, 1);
            List<Integer> original = Arrays.asList(1, -1, 1);
    
            INCR_LIST.incr_list(input);
    
            assertEquals(original, input);
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> INCR_LIST.incr_list(null));
        }

    @Test
        public void test_cohere_0() {
            List<Integer> input = new ArrayList<>();
            input.add(1);
            input.add(2);
            input.add(3);
            List<Integer> expected = new ArrayList<>();
            expected.add(2);
            expected.add(3);
            expected.add(4);
            assertEquals(expected, INCR_LIST.incr_list(input));
        }

    @Test
        public void test_cohere_2() {
            List<Integer> input = new ArrayList<>();
            input.add(0);
            input.add(-1);
            List<Integer> expected = new ArrayList<>();
            expected.add(1);
            expected.add(0);
            assertEquals(expected, INCR_LIST.incr_list(input));
        }

    @Test
        public void test_cohere_3() {
            List<Integer> input = new ArrayList<>();
            assertEquals(input, INCR_LIST.incr_list(input));
        }
}
