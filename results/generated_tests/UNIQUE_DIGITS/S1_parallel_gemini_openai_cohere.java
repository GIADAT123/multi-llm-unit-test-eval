package humaneval;

import humaneval.correct.UNIQUE_DIGITS;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UNIQUE_DIGITSTest {
    @Test
        public void test_gemini_0() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(15, 33, 1422, 1));
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 15, 33));
            ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(152, 323, 1422, 10));
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(75, 13, 9, 31));
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(9, 13, 31, 75));
            ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(2, 4, 6, 8, 0, 1, 3, 5, 7, 9));
            // Note: 0 is not > 0, so the loop wouldn't enter for 0, but 0 has an even digit anyway.
            // Let's test with strictly positive single digits.
            ArrayList<Integer> inputPositive = new ArrayList<>(Arrays.asList(2, 4, 1, 3, 5));
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 3, 5));
            ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(inputPositive);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            ArrayList<Integer> input = new ArrayList<>();
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(246, 88, 2));
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(123, 354, 789, 555));
            // 123 -> contains 2 (even) -> excluded
            // 354 -> contains 4 (even) -> excluded
            // 789 -> contains 8 (even) -> excluded
            // 555 -> all odd -> included
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(555));
            ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(list(1, 15, 33),
                    UNIQUE_DIGITS.unique_digits(list(15, 33, 1422, 1)));
        }

    @Test
        void test_openai_1() {
            assertEquals(Collections.emptyList(),
                    UNIQUE_DIGITS.unique_digits(list(152, 323, 1422, 10)));
        }

    @Test
        void test_openai_2() {
            assertEquals(list(1, 3, 5, 7, 9),
                    UNIQUE_DIGITS.unique_digits(list(9, 2, 1, 8, 5, 4, 3, 6, 7)));
        }

    @Test
        void test_openai_3() {
            assertEquals(list(111, 13579, 99999),
                    UNIQUE_DIGITS.unique_digits(list(99999, 13579, 111)));
        }

    @Test
        void test_openai_4() {
            assertEquals(list(135, 97531),
                    UNIQUE_DIGITS.unique_digits(list(135, 1023, 97531, 97530, 2468)));
        }

    @Test
        void test_openai_5() {
            assertEquals(list(11, 11, 15, 31, 31),
                    UNIQUE_DIGITS.unique_digits(list(31, 15, 11, 31, 11)));
        }

    @Test
        void test_openai_6() {
            assertEquals(list(1), UNIQUE_DIGITS.unique_digits(list(1)));
        }

    @Test
        void test_openai_7() {
            // The specification limits inputs to positive integers; the implementation
            // accepts zero and includes it because its digit loop does not execute.
            assertEquals(list(0, 1, 3),
                    UNIQUE_DIGITS.unique_digits(list(3, 0, 1, 2)));
        }

    @Test
        void test_openai_8() {
            assertEquals(Collections.emptyList(),
                    UNIQUE_DIGITS.unique_digits(new ArrayList<>()));
        }

    @Test
        void test_openai_9() {
            assertThrows(NullPointerException.class,
                    () -> UNIQUE_DIGITS.unique_digits(null));
        }

    @Test
        public void test_cohere_0() {
            ArrayList<Integer> input1 = new ArrayList<>(Arrays.asList(15, 33, 1422, 1));
            ArrayList<Integer> expected1 = new ArrayList<>(Arrays.asList(1, 15, 33));
            ArrayList<Integer> result1 = UNIQUE_DIGITS.unique_digits(input1);
            assertTrue(result1.containsAll(expected1) && expected1.containsAll(result1));
    
            ArrayList<Integer> input2 = new ArrayList<>(Arrays.asList(152, 323, 1422, 10));
            ArrayList<Integer> expected2 = new ArrayList<>();
            ArrayList<Integer> result2 = UNIQUE_DIGITS.unique_digits(input2);
            assertTrue(result2.containsAll(expected2) && expected2.containsAll(result2));
    
            ArrayList<Integer> input3 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
            ArrayList<Integer> expected3 = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9));
            ArrayList<Integer> result3 = UNIQUE_DIGITS.unique_digits(input3);
            assertTrue(result3.containsAll(expected3) && expected3.containsAll(result3));
    
            ArrayList<Integer> input4 = new ArrayList<>();
            ArrayList<Integer> expected4 = new ArrayList<>();
            ArrayList<Integer> result4 = UNIQUE_DIGITS.unique_digits(input4);
            assertTrue(result4.containsAll(expected4) && expected4.containsAll(result4));
    
            ArrayList<Integer> input5 = new ArrayList<>(Arrays.asList(-1, -2, -3, -4, -5));
            ArrayList<Integer> expected5 = new ArrayList<>();
            ArrayList<Integer> result5 = UNIQUE_DIGITS.unique_digits(input5);
            assertTrue(result5.containsAll(expected5) && expected5.containsAll(result5));
        }
}
