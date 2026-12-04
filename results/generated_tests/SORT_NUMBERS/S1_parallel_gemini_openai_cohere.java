package humaneval;

import humaneval.correct.SORT_NUMBERS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SORT_NUMBERSTest {
    @Test
        public void test_gemini_0() {
            String input = "three one five";
            String expected = "one three five";
            assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
        }

    @Test
        public void test_gemini_1() {
            String input = "seven";
            String expected = "seven";
            assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
        }

    @Test
        public void test_gemini_2() {
            String input = "zero one two three four five six seven eight nine";
            String expected = "zero one two three four five six seven eight nine";
            assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
        }

    @Test
        public void test_gemini_3() {
            String input = "nine eight seven six five four three two one zero";
            String expected = "zero one two three four five six seven eight nine";
            assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
        }

    @Test
        public void test_gemini_4() {
            String input = "four two four one two";
            String expected = "one two two four four";
            assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
        }

    @Test
        public void test_gemini_5() {
            String input = "eight zero four three two";
            String expected = "zero two three four eight";
            assertEquals(expected, SORT_NUMBERS.sort_numbers(input));
        }

    @Test
        void test_openai_0() {
            assertEquals("one two three", SORT_NUMBERS.sort_numbers("three one two"));
        }

    @Test
        void test_openai_1() {
            assertEquals(
                    "zero one two three four five six seven eight nine",
                    SORT_NUMBERS.sort_numbers("nine eight seven six five four three two one zero")
            );
        }

    @Test
        void test_openai_2() {
            assertEquals("two two five five nine", SORT_NUMBERS.sort_numbers("five two nine five two"));
        }

    @Test
        void test_openai_3() {
            assertEquals("four", SORT_NUMBERS.sort_numbers("four"));
        }

    @Test
        void test_openai_4() {
            assertEquals("", SORT_NUMBERS.sort_numbers(""));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> SORT_NUMBERS.sort_numbers(null));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> SORT_NUMBERS.sort_numbers("one ten"));
        }
}
