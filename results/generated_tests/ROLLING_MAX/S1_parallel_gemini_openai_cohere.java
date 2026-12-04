package humaneval;

import humaneval.correct.ROLLING_MAX;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ROLLING_MAXTest {
    @Test
        public void test_gemini_0() {
            List<Integer> input = Collections.emptyList();
            List<Integer> result = ROLLING_MAX.rolling_max(input);
            assertNotNull(result);
            assertTrue(result.isEmpty());
        }

    @Test
        public void test_gemini_1() {
            List<Integer> input = Collections.singletonList(5);
            List<Integer> expected = Collections.singletonList(5);
            List<Integer> result = ROLLING_MAX.rolling_max(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_2() {
            List<Integer> input = Arrays.asList(1, 2, 3, 4);
            List<Integer> expected = Arrays.asList(1, 2, 3, 4);
            List<Integer> result = ROLLING_MAX.rolling_max(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_3() {
            List<Integer> input = Arrays.asList(4, 3, 2, 1);
            List<Integer> expected = Arrays.asList(4, 4, 4, 4);
            List<Integer> result = ROLLING_MAX.rolling_max(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_4() {
            List<Integer> input = Arrays.asList(1, 3, 2, 3, 5, 4);
            List<Integer> expected = Arrays.asList(1, 3, 3, 3, 5, 5);
            List<Integer> result = ROLLING_MAX.rolling_max(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_5() {
            List<Integer> input = Arrays.asList(-5, -2, -10, -1);
            List<Integer> expected = Arrays.asList(-5, -2, -2, -1);
            List<Integer> result = ROLLING_MAX.rolling_max(input);
            assertEquals(expected, result);
        }

    @Test
        public void test_gemini_6() {
            List<Integer> input = Arrays.asList(-3, 5, -1, 2, 0);
            List<Integer> expected = Arrays.asList(-3, 5, 5, 5, 5);
            List<Integer> result = ROLLING_MAX.rolling_max(input);
            assertEquals(expected, result);
        }

    @Test
        void test_openai_0() {
            assertEquals(
                    Arrays.asList(1, 2, 3, 4),
                    ROLLING_MAX.rolling_max(Arrays.asList(1, 2, 3, 4))
            );
        }

    @Test
        void test_openai_1() {
            assertEquals(
                    Arrays.asList(4, 4, 4, 4),
                    ROLLING_MAX.rolling_max(Arrays.asList(4, 3, 2, 1))
            );
        }

    @Test
        void test_openai_2() {
            assertEquals(
                    Arrays.asList(-3, -3, 5, 5, 5, 8),
                    ROLLING_MAX.rolling_max(Arrays.asList(-3, -7, 5, 2, -1, 8))
            );
        }

    @Test
        void test_openai_3() {
            assertEquals(
                    Arrays.asList(-5, -2, -2, -1),
                    ROLLING_MAX.rolling_max(Arrays.asList(-5, -2, -9, -1))
            );
        }

    @Test
        void test_openai_4() {
            assertEquals(
                    Arrays.asList(6, 6, 6, 7, 7),
                    ROLLING_MAX.rolling_max(Arrays.asList(6, 6, 4, 7, 7))
            );
        }

    @Test
        void test_openai_5() {
            assertEquals(
                    Arrays.asList(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE),
                    ROLLING_MAX.rolling_max(Arrays.asList(
                            Integer.MIN_VALUE,
                            Integer.MIN_VALUE,
                            Integer.MAX_VALUE,
                            Integer.MAX_VALUE
                    ))
            );
        }

    @Test
        void test_openai_6() {
            assertEquals(
                    Collections.singletonList(-42),
                    ROLLING_MAX.rolling_max(Collections.singletonList(-42))
            );
        }

    @Test
        void test_openai_7() {
            assertEquals(Collections.emptyList(), ROLLING_MAX.rolling_max(Collections.emptyList()));
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class, () -> ROLLING_MAX.rolling_max(null));
        }

    @Test
        void test_openai_9() {
            assertThrows(
                    NullPointerException.class,
                    () -> ROLLING_MAX.rolling_max(Arrays.asList(1, null, 2))
            );
        }

    @Test
        public void test_cohere_0() {
            // Normal case: List with positive numbers
            List<Integer> input1 = new ArrayList<>(List.of(1, 2, 3, 4, 5));
            List<Integer> expected1 = new ArrayList<>(List.of(1, 2, 3, 4, 5));
            assertEquals(expected1, ROLLING_MAX.rolling_max(input1));
    
            // Boundary value: List with a single number
            List<Integer> input2 = new ArrayList<>(List.of(10));
            List<Integer> expected2 = new ArrayList<>(List.of(10));
            assertEquals(expected2, ROLLING_MAX.rolling_max(input2));
    
            // Edge case: List with negative numbers
            List<Integer> input3 = new ArrayList<>(List.of(-5, -3, -1, -2, -4));
            List<Integer> expected3 = new ArrayList<>(List.of(-5, -3, -1, -1, -1));
            assertEquals(expected3, ROLLING_MAX.rolling_max(input3));
    
            // Edge case: List with mixed positive and negative numbers
            List<Integer> input4 = new ArrayList<>(List.of(3, -2, 5, -1, 2));
            List<Integer> expected4 = new ArrayList<>(List.of(3, 3, 5, 5, 5));
            assertEquals(expected4, ROLLING_MAX.rolling_max(input4));
    
            // Empty list case
            List<Integer> input5 = new ArrayList<>();
            List<Integer> expected5 = new ArrayList<>();
            assertEquals(expected5, ROLLING_MAX.rolling_max(input5));
    
            // Null input case
            assertThrows(NullPointerException.class, () -> ROLLING_MAX.rolling_max(null));
        }
}
