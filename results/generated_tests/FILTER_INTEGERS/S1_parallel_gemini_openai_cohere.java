package humaneval;

import humaneval.correct.FILTER_INTEGERS;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FILTER_INTEGERSTest {
    @Test
        public void test_gemini_0() {
            List<Object> input = Arrays.asList(1, "a", 2, 3.5, 4, true);
            List<Integer> expected = Arrays.asList(1, 2, 4);
            List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            List<Object> input = Arrays.asList(10, 20, 30);
            List<Integer> expected = Arrays.asList(10, 20, 30);
            List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            List<Object> input = Arrays.asList("hello", 3.14, false, 'c');
            List<Integer> expected = Collections.emptyList();
            List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            List<Object> input = Collections.emptyList();
            List<Integer> expected = Collections.emptyList();
            List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            List<Object> input = Arrays.asList(-1, "test", -5, 0, 3.3);
            List<Integer> expected = Arrays.asList(-1, -5, 0);
            List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            List<Object> input = Arrays.asList(5, 5, "5", 5.0, null, 10);
            List<Integer> expected = Arrays.asList(5, 5, 10);
            List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            List<Object> values = Arrays.asList(
                    "text", 1, 2.5, 0, true, -3, 'x', 7
            );
    
            assertEquals(
                    Arrays.asList(1, 0, -3, 7),
                    FILTER_INTEGERS.filter_integers(values)
            );
        }

    @Test
        void test_openai_1() {
            assertEquals(
                    Collections.emptyList(),
                    FILTER_INTEGERS.filter_integers(Collections.emptyList())
            );
        }

    @Test
        void test_openai_2() {
            List<Object> values = Arrays.asList("1", 1.0, true, '1', null);
    
            assertEquals(
                    Collections.emptyList(),
                    FILTER_INTEGERS.filter_integers(values)
            );
        }

    @Test
        void test_openai_3() {
            List<Object> values = Arrays.<Object>asList(
                    Integer.MIN_VALUE, Integer.MAX_VALUE
            );
    
            assertEquals(
                    Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE),
                    FILTER_INTEGERS.filter_integers(values)
            );
        }

    @Test
        void test_openai_4() {
            List<Object> values = Arrays.<Object>asList(-1, 0, -100);
    
            assertEquals(
                    Arrays.asList(-1, 0, -100),
                    FILTER_INTEGERS.filter_integers(values)
            );
        }

    @Test
        void test_openai_5() {
            List<Object> values = Arrays.<Object>asList(
                    1L, 2.0f, 3.0d, (short) 4, (byte) 5, 6
            );
    
            assertEquals(
                    Collections.singletonList(6),
                    FILTER_INTEGERS.filter_integers(values)
            );
        }

    @Test
        void test_openai_6() {
            List<Object> values = new ArrayList<Object>(Arrays.<Object>asList(1, "skip", 2));
    
            List<Integer> result = FILTER_INTEGERS.filter_integers(values);
            values.add(3);
    
            assertEquals(Arrays.asList(1, 2), result);
            assertNotSame(values, result);
        }

    @Test
        void test_openai_7() {
            assertThrows(
                    NullPointerException.class,
                    () -> FILTER_INTEGERS.filter_integers(null)
            );
        }

    @Test
        public void test_cohere_0() {
            // Normal case with a list containing integers and non-integers
            List<Object> values = new ArrayList<>();
            values.add(1);
            values.add("hello");
            values.add(2.5);
            values.add(3);
            List<Integer> expected = new ArrayList<>();
            expected.add(1);
            expected.add(3);
            assertEquals(expected, FILTER_INTEGERS.filter_integers(values));
        }

    @Test
        public void test_cohere_1() {
            // Edge case with an empty list
            List<Object> emptyList = new ArrayList<>();
            assertEquals(new ArrayList<>(), FILTER_INTEGERS.filter_integers(emptyList));
        }

    @Test
        public void test_cohere_3() {
            // Boundary case with negative numbers
            List<Object> negativeNumbers = new ArrayList<>();
            negativeNumbers.add(-5);
            negativeNumbers.add(-10.5);
            negativeNumbers.add(-3);
            List<Integer> expectedNegatives = new ArrayList<>();
            expectedNegatives.add(-5);
            expectedNegatives.add(-3);
            assertEquals(expectedNegatives, FILTER_INTEGERS.filter_integers(negativeNumbers));
        }
}
