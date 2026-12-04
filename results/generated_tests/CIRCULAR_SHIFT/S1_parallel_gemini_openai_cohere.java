package humaneval;

import humaneval.correct.CIRCULAR_SHIFT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CIRCULAR_SHIFTTest {
    @Test
        public void test_gemini_0() {
            // Example from docstring: circular_shift(12, 1) -> "21"
            assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 1));
        }

    @Test
        public void test_gemini_1() {
            // Example from docstring: circular_shift(12, 2) -> "12"
            assertEquals("12", CIRCULAR_SHIFT.circular_shift(12, 2));
        }

    @Test
        public void test_gemini_2() {
            // Shift equals number of digits (e.g., length 3, shift 3) -> "123"
            assertEquals("123", CIRCULAR_SHIFT.circular_shift(123, 3));
        }

    @Test
        public void test_gemini_3() {
            // If shift > number of digits, return digits reversed.
            // circular_shift(12, 3) where length is 2 -> "21"
            assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 3));
        }

    @Test
        public void test_gemini_4() {
            // Single digit, shift 1 -> "5"
            assertEquals("5", CIRCULAR_SHIFT.circular_shift(5, 1));
        }

    @Test
        public void test_gemini_5() {
            // Single digit, shift 2 (greater than length 1) -> reversed "5" -> "5"
            assertEquals("5", CIRCULAR_SHIFT.circular_shift(5, 2));
        }

    @Test
        public void test_gemini_6() {
            // Zero as input, length 1, shift 1 -> "0"
            assertEquals("0", CIRCULAR_SHIFT.circular_shift(0, 1));
        }

    @Test
        public void test_gemini_7() {
            // Negative numbers convert to string with '-' (e.g., "-12" has length 3)
            // shift 1: last char '2', followed by "-1" -> "2-1"
            assertEquals("2-1", CIRCULAR_SHIFT.circular_shift(-12, 1));
        }

    @Test
        public void test_gemini_8() {
            // negative number "-12" (length 3), shift 4 -> reversed -> "21-"
            assertEquals("21-", CIRCULAR_SHIFT.circular_shift(-12, 4));
        }

    @Test
        public void test_gemini_9() {
            // 12345, shift 2 -> "45" + "123" = "45123"
            assertEquals("45123", CIRCULAR_SHIFT.circular_shift(12345, 2));
        }

    @Test
        void test_openai_0() {
            assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 1));
            assertEquals("312", CIRCULAR_SHIFT.circular_shift(123, 1));
            assertEquals("231", CIRCULAR_SHIFT.circular_shift(123, 2));
            assertEquals("123", CIRCULAR_SHIFT.circular_shift(123, 3));
        }

    @Test
        void test_openai_1() {
            assertEquals("0", CIRCULAR_SHIFT.circular_shift(0, 0));
            assertEquals("0", CIRCULAR_SHIFT.circular_shift(0, 1));
            assertEquals("7", CIRCULAR_SHIFT.circular_shift(7, 0));
            assertEquals("7", CIRCULAR_SHIFT.circular_shift(7, 1));
        }

    @Test
        void test_openai_2() {
            assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 3));
            assertEquals("321", CIRCULAR_SHIFT.circular_shift(123, 4));
            assertEquals("1", CIRCULAR_SHIFT.circular_shift(1, 2));
        }

    @Test
        public void test_cohere_0() {
            assertEquals("21", CIRCULAR_SHIFT.circular_shift(12, 1));
        }

    @Test
        public void test_cohere_1() {
            assertEquals("12", CIRCULAR_SHIFT.circular_shift(12, 2));
        }

    @Test
        public void test_cohere_3() {
            assertEquals("1", CIRCULAR_SHIFT.circular_shift(1, 1));
        }

    @Test
        public void test_cohere_5() {
            assertEquals("0", CIRCULAR_SHIFT.circular_shift(0, 1));
        }

    @Test
        public void test_cohere_6() {
            assertEquals("123456789", CIRCULAR_SHIFT.circular_shift(123456789, 9));
        }
}
