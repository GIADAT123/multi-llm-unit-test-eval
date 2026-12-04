package humaneval;

import humaneval.correct.UNIQUE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class UNIQUETest {
    @Test
        public void test_gemini_0() {
            List<Integer> input = Arrays.asList(5, 3, 5, 1, 3, 9, 2);
            List<Integer> expected = Arrays.asList(1, 2, 3, 5, 9);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            List<Integer> input = Arrays.asList(1, 2, 3, 4, 5);
            List<Integer> expected = Arrays.asList(1, 2, 3, 4, 5);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            List<Integer> input = Arrays.asList(4, 4, 4, 4);
            List<Integer> expected = Collections.singletonList(4);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            List<Integer> input = Collections.emptyList();
            List<Integer> expected = Collections.emptyList();
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            List<Integer> input = Arrays.asList(-1, -5, -3, -1, 0, 5, -3);
            List<Integer> expected = Arrays.asList(-5, -3, -1, 0, 5);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            List<Integer> input = Collections.singletonList(42);
            List<Integer> expected = Collections.singletonList(42);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(Arrays.asList(1, 2, 3), UNIQUE.unique(Arrays.asList(3, 1, 2, 1, 3)));
        }

    @Test
        void test_openai_1() {
            assertEquals(Arrays.asList(-3, 0, 4), UNIQUE.unique(Arrays.asList(4, -3, 0)));
        }

    @Test
        void test_openai_2() {
            assertEquals(
                    Arrays.asList(Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE),
                    UNIQUE.unique(Arrays.asList(
                            Integer.MAX_VALUE, Integer.MIN_VALUE, -1, 0,
                            Integer.MIN_VALUE, Integer.MAX_VALUE
                    ))
            );
        }

    @Test
        void test_openai_3() {
            assertEquals(Collections.singletonList(7), UNIQUE.unique(Arrays.asList(7, 7, 7, 7)));
        }

    @Test
        void test_openai_4() {
            assertEquals(Collections.emptyList(), UNIQUE.unique(Collections.emptyList()));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> UNIQUE.unique(null));
        }

    @Test
        public void test_cohere_0() {
            List<Integer> input = Arrays.asList(1, 2, 3, 2, 1);
            List<Integer> expected = Arrays.asList(1, 2, 3);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_1() {
            List<Integer> input = Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE);
            List<Integer> expected = Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_2() {
            List<Integer> input = Arrays.asList(1, 1, 1, 1, 1);
            List<Integer> expected = Arrays.asList(1);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_4() {
            List<Integer> input = null;
            assertThrows(NullPointerException.class, () -> UNIQUE.unique(input));
        }

    @Test
        public void test_cohere_5() {
            List<Integer> input = Arrays.asList(-1, -2, -3, -2, -1);
            List<Integer> expected = Arrays.asList(-3, -2, -1);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_6() {
            List<Integer> input = Arrays.asList(1, -2, 3, -2, 1, -3);
            List<Integer> expected = Arrays.asList(-3, -2, 1, 3);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_7() {
            List<Integer> input = Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6);
            List<Integer> expected = Arrays.asList(1, 2, 3, 4, 5, 6, 9);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_8() {
            List<Integer> input = new ArrayList<>();
            for (int i = 0; i < 1000; i++) {
                input.add(i);
            }
            List<Integer> expected = new ArrayList<>(input);
            Collections.sort(expected);
            List<Integer> actual = UNIQUE.unique(input);
            assertEquals(expected, actual);
        }
}
