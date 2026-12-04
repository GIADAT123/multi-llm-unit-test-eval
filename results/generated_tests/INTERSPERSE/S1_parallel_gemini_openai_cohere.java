package humaneval;

import humaneval.correct.INTERSPERSE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class INTERSPERSETest {
    @Test
        public void test_gemini_0() {
            List<Integer> input = Collections.emptyList();
            List<Integer> result = INTERSPERSE.intersperse(input, 4);
            assertTrue(result.isEmpty(), "Result should be empty for an empty input list.");
        }

    @Test
        public void test_gemini_1() {
            List<Integer> input = Collections.singletonList(5);
            List<Integer> expected = Collections.singletonList(5);
            List<Integer> result = INTERSPERSE.intersperse(input, 4);
            assertEquals(expected, result, "Result should contain only the single element without any delimiter.");
        }

    @Test
        public void test_gemini_2() {
            List<Integer> input = Arrays.asList(1, 2, 3);
            List<Integer> expected = Arrays.asList(1, 4, 2, 4, 3);
            List<Integer> result = INTERSPERSE.intersperse(input, 4);
            assertEquals(expected, result, "Delimiters should be inserted between each pair of elements.");
        }

    @Test
        public void test_gemini_3() {
            List<Integer> input = Arrays.asList(-1, -2, -3);
            List<Integer> expected = Arrays.asList(-1, 0, -2, 0, -3);
            List<Integer> result = INTERSPERSE.intersperse(input, 0);
            assertEquals(expected, result, "Should handle negative numbers and zero delimiter correctly.");
        }

    @Test
        public void test_gemini_4() {
            List<Integer> input = Arrays.asList(10, 20);
            List<Integer> expected = Arrays.asList(10, 99, 20);
            List<Integer> result = INTERSPERSE.intersperse(input, 99);
            assertEquals(expected, result, "Should correctly intersperse a two-element list.");
        }

    @Test
        void test_openai_0() {
            assertEquals(Collections.emptyList(), INTERSPERSE.intersperse(Collections.emptyList(), 7));
        }

    @Test
        void test_openai_1() {
            assertEquals(Arrays.asList(5), INTERSPERSE.intersperse(Arrays.asList(5), 9));
        }

    @Test
        void test_openai_2() {
            assertEquals(
                    Arrays.asList(1, 0, 2, 0, 3),
                    INTERSPERSE.intersperse(Arrays.asList(1, 2, 3), 0)
            );
        }

    @Test
        void test_openai_3() {
            assertEquals(
                    Arrays.asList(-3, -8, 0, -8, 4),
                    INTERSPERSE.intersperse(Arrays.asList(-3, 0, 4), -8)
            );
        }

    @Test
        void test_openai_4() {
            assertEquals(
                    Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE),
                    INTERSPERSE.intersperse(Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE), Integer.MAX_VALUE)
            );
        }

    @Test
        void test_openai_5() {
            List<Integer> input = Arrays.asList(2, 4, 6);
            List<Integer> original = Arrays.asList(2, 4, 6);
    
            INTERSPERSE.intersperse(input, 1);
    
            assertEquals(original, input);
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> INTERSPERSE.intersperse(null, 1));
        }

    @Test
        public void test_cohere_0() {
            List<Integer> numbers = new ArrayList<>();
            numbers.add(1);
            numbers.add(2);
            numbers.add(3);
            int delimeter = 0;
            List<Integer> expected = new ArrayList<>();
            expected.add(1);
            expected.add(0);
            expected.add(2);
            expected.add(0);
            expected.add(3);
            List<Integer> result = INTERSPERSE.intersperse(numbers, delimeter);
            assertEquals(expected, result);
        }

    @Test
        public void test_cohere_1() {
            List<Integer> numbers = new ArrayList<>();
            numbers.add(1);
            numbers.add(2);
            numbers.add(3);
            int delimeter = 100;
            List<Integer> expected = new ArrayList<>();
            expected.add(1);
            expected.add(100);
            expected.add(2);
            expected.add(100);
            expected.add(3);
            List<Integer> result = INTERSPERSE.intersperse(numbers, delimeter);
            assertEquals(expected, result);
        }

    @Test
        public void test_cohere_2() {
            List<Integer> numbers = new ArrayList<>();
            numbers.add(1);
            int delimeter = 5;
            List<Integer> expected = new ArrayList<>();
            expected.add(1);
            List<Integer> result = INTERSPERSE.intersperse(numbers, delimeter);
            assertEquals(expected, result);
        }

    @Test
        public void test_cohere_3() {
            List<Integer> numbers = new ArrayList<>();
            int delimeter = 7;
            List<Integer> result = INTERSPERSE.intersperse(numbers, delimeter);
            assertEquals(new ArrayList<>(), result);
        }

    @Test
        public void test_cohere_4() {
            assertThrows(NullPointerException.class, () -> {
                INTERSPERSE.intersperse(null, 3);
            });
        }

    @Test
        public void test_cohere_5() {
            List<Integer> numbers = new ArrayList<>();
            numbers.add(-1);
            numbers.add(-2);
            int delimeter = -3;
            List<Integer> expected = new ArrayList<>();
            expected.add(-1);
            expected.add(-3);
            expected.add(-2);
            List<Integer> result = INTERSPERSE.intersperse(numbers, delimeter);
            assertEquals(expected, result);
        }
}
