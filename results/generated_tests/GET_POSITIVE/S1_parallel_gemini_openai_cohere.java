package humaneval;

import humaneval.correct.GET_POSITIVE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GET_POSITIVETest {
    @Test
        public void test_gemini_0() {
            List<Integer> input = Arrays.asList(-1, 2, -3, 4, 5, 0);
            List<Integer> expected = Arrays.asList(2, 4, 5);
            List<Integer> actual = GET_POSITIVE.get_positive(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            List<Integer> input = Arrays.asList(1, 2, 3, 10);
            List<Integer> expected = Arrays.asList(1, 2, 3, 10);
            List<Integer> actual = GET_POSITIVE.get_positive(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            List<Integer> input = Arrays.asList(-1, -2, -3, -10);
            List<Integer> expected = Collections.emptyList();
            List<Integer> actual = GET_POSITIVE.get_positive(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            List<Integer> input = Arrays.asList(0, 0, 0);
            List<Integer> expected = Collections.emptyList();
            List<Integer> actual = GET_POSITIVE.get_positive(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            List<Integer> input = Collections.emptyList();
            List<Integer> expected = Collections.emptyList();
            List<Integer> actual = GET_POSITIVE.get_positive(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            List<Integer> input = Arrays.asList(-3, 0, 1, -2, 5, 2);
            assertEquals(Arrays.asList(1, 5, 2), GET_POSITIVE.get_positive(input));
        }

    @Test
        void test_openai_1() {
            List<Integer> input = Arrays.asList(4, -1, 4, 0, 2, 2);
            assertEquals(Arrays.asList(4, 4, 2, 2), GET_POSITIVE.get_positive(input));
        }

    @Test
        void test_openai_2() {
            assertEquals(Collections.emptyList(),
                    GET_POSITIVE.get_positive(Collections.emptyList()));
        }

    @Test
        void test_openai_3() {
            assertEquals(Collections.emptyList(),
                    GET_POSITIVE.get_positive(Arrays.asList(-5, 0, -1)));
        }

    @Test
        void test_openai_4() {
            assertEquals(Arrays.asList(1, Integer.MAX_VALUE),
                    GET_POSITIVE.get_positive(Arrays.asList(0, 1, -1, Integer.MAX_VALUE)));
        }

    @Test
        void test_openai_5() {
            List<Integer> input = Arrays.asList(1, -2, 3);
            List<Integer> result = GET_POSITIVE.get_positive(input);
    
            assertEquals(Arrays.asList(1, 3), result);
            assertNotSame(input, result);
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> GET_POSITIVE.get_positive(null));
        }

    @Test
        public void test_cohere_0() {
            // Test with an empty list
            List<Integer> emptyList = new ArrayList<>();
            List<Integer> expectedEmpty = new ArrayList<>();
            assertEquals(expectedEmpty, GET_POSITIVE.get_positive(emptyList));
    
            // Test with a list containing only positive numbers
            List<Integer> positiveList = List.of(1, 2, 3, 4, 5);
            List<Integer> expectedPositive = List.of(1, 2, 3, 4, 5);
            assertEquals(expectedPositive, GET_POSITIVE.get_positive(positiveList));
    
            // Test with a list containing negative and positive numbers
            List<Integer> mixedList = List.of(-1, 0, 2, -3, 4, -5);
            List<Integer> expectedMixed = List.of(2, 4);
            assertEquals(expectedMixed, GET_POSITIVE.get_positive(mixedList));
    
            // Test with a list containing a single positive number
            List<Integer> singlePositive = List.of(1);
            List<Integer> expectedSingle = List.of(1);
            assertEquals(expectedSingle, GET_POSITIVE.get_positive(singlePositive));
    
            // Test with a list containing a single negative number
            List<Integer> singleNegative = List.of(-1);
            List<Integer> expectedEmptySingle = new ArrayList<>();
            assertEquals(expectedEmptySingle, GET_POSITIVE.get_positive(singleNegative));
    
            // Test with a list containing zero
            List<Integer> zeroList = List.of(0);
            List<Integer> expectedEmptyZero = new ArrayList<>();
            assertEquals(expectedEmptyZero, GET_POSITIVE.get_positive(zeroList));
        }
}
