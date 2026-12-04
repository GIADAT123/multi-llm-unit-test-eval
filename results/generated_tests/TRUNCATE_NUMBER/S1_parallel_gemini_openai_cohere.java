package humaneval;

import humaneval.correct.TRUNCATE_NUMBER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TRUNCATE_NUMBERTest {
    @Test
        public void test_gemini_0() {
            // Normal case with positive fractional part
            assertEquals(0.3, TRUNCATE_NUMBER.truncate_number(3.3), 1e-6);
        }

    @Test
        public void test_gemini_1() {
            // Boundary case where fractional part is zero
            assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(4.0), 1e-6);
        }

    @Test
        public void test_gemini_2() {
            // Edge case: zero
            assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(0.0), 1e-6);
        }

    @Test
        public void test_gemini_3() {
            // Negative number case
            // Note: In Java, -3.5 % 1.0 evaluates to -0.5
            assertEquals(-0.5, TRUNCATE_NUMBER.truncate_number(-3.5), 1e-6);
        }

    @Test
        public void test_gemini_4() {
            // Edge case: number less than 1
            assertEquals(0.25, TRUNCATE_NUMBER.truncate_number(0.25), 1e-6);
        }

    @Test
        void test_openai_0() {
            assertEquals(0.5, TRUNCATE_NUMBER.truncate_number(3.5), 0.0);
            assertEquals(0.25, TRUNCATE_NUMBER.truncate_number(12.25), 0.0);
            assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(7.0), 0.0);
        }

    @Test
        void test_openai_1() {
            assertEquals(-0.5, TRUNCATE_NUMBER.truncate_number(-3.5), 0.0);
            assertEquals(-0.25, TRUNCATE_NUMBER.truncate_number(-12.25), 0.0);
            assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(-7.0), 0.0);
        }

    @Test
        void test_openai_2() {
            assertEquals(0.75, TRUNCATE_NUMBER.truncate_number(0.75), 0.0);
            assertEquals(-0.75, TRUNCATE_NUMBER.truncate_number(-0.75), 0.0);
            assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(0.0), 0.0);
        }

    @Test
        void test_openai_3() {
            assertEquals(0.125, TRUNCATE_NUMBER.truncate_number(1.125), 0.0);
            assertEquals(-0.125, TRUNCATE_NUMBER.truncate_number(-1.125), 0.0);
            assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(Double.MAX_VALUE), 0.0);
        }

    @Test
        void test_openai_4() {
            assertTrue(Double.isNaN(TRUNCATE_NUMBER.truncate_number(Double.NaN)));
            assertTrue(Double.isNaN(TRUNCATE_NUMBER.truncate_number(Double.POSITIVE_INFINITY)));
            assertTrue(Double.isNaN(TRUNCATE_NUMBER.truncate_number(Double.NEGATIVE_INFINITY)));
        }
}
