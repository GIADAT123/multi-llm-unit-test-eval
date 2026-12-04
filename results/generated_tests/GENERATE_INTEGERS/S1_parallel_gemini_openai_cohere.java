package humaneval;

import humaneval.correct.GENERATE_INTEGERS;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GENERATE_INTEGERSTest {
    @Test
        public void test_gemini_0() {
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 4, 6, 8));
            ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(2, 8);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 4, 6, 8));
            ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(8, 2);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(10, 14);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(4));
            ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(4, 4);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(3, 3);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            // Upper is capped at 8 by Math.min(8, Math.max(a, b))
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(6, 8));
            ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(5, 12);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            // Lower is capped at 2 by Math.max(2, Math.min(a, b))
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 4));
            ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(-3, 5);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_7() {
            // Both negative inputs, bounded by [2, 8] resulting in empty list
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(-10, -2);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(Arrays.asList(2, 4, 6, 8),
                    GENERATE_INTEGERS.generate_integers(2, 8));
        }

    @Test
        void test_openai_1() {
            assertEquals(Arrays.asList(2, 4, 6, 8),
                    GENERATE_INTEGERS.generate_integers(8, 2));
        }

    @Test
        void test_openai_2() {
            assertEquals(Collections.emptyList(),
                    GENERATE_INTEGERS.generate_integers(10, 14));
            assertEquals(Collections.emptyList(),
                    GENERATE_INTEGERS.generate_integers(3, 3));
        }

    @Test
        void test_openai_3() {
            assertEquals(Arrays.asList(2), GENERATE_INTEGERS.generate_integers(1, 2));
            assertEquals(Arrays.asList(8), GENERATE_INTEGERS.generate_integers(8, 9));
            assertEquals(Arrays.asList(2, 4, 6, 8),
                    GENERATE_INTEGERS.generate_integers(0, 10));
        }

    @Test
        void test_openai_4() {
            assertEquals(Collections.emptyList(),
                    GENERATE_INTEGERS.generate_integers(-5, 1));
            assertEquals(Arrays.asList(2, 4, 6, 8),
                    GENERATE_INTEGERS.generate_integers(-5, 12));
            assertEquals(Arrays.asList(2, 4),
                    GENERATE_INTEGERS.generate_integers(-5, 4));
        }

    @Test
        void test_openai_5() {
            ArrayList<Integer> result = GENERATE_INTEGERS.generate_integers(2, 4);
            assertEquals(Arrays.asList(2, 4), result);
            assertNotNull(result);
        }
}
