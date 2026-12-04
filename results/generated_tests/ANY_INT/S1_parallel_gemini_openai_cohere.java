package humaneval;

import humaneval.correct.ANY_INT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ANY_INTTest {
    @Test
        public void test_gemini_0() {
            // any_int(5, 2, 7) ➞ True (5 + 2 == 7, all are integers)
            assertTrue(ANY_INT.any_int(5.0, 2.0, 7.0));
        }

    @Test
        public void test_gemini_1() {
            // any_int(3, 2, 2) ➞ False (no number equals sum of other two)
            assertFalse(ANY_INT.any_int(3.0, 2.0, 2.0));
        }

    @Test
        public void test_gemini_2() {
            // any_int(3, -2, 1) ➞ True (3 + (-2) == 1, all are integers)
            assertTrue(ANY_INT.any_int(3.0, -2.0, 1.0));
        }

    @Test
        public void test_gemini_3() {
            // any_int(3.6, -2.2, 2) ➞ False (not all numbers can be converted to integers)
            assertFalse(ANY_INT.any_int(3.6, -2.2, 2.0));
        }

    @Test
        public void test_gemini_4() {
            // Test x + z == y case
            assertTrue(ANY_INT.any_int(2.0, 7.0, 5.0));
    
            // Test y + z == x case
            assertTrue(ANY_INT.any_int(7.0, 2.0, 5.0));
        }

    @Test
        public void test_gemini_5() {
            // Numbers with fractional parts that equal sum mathematically, but fail integer conversion check
            assertFalse(ANY_INT.any_int(5.0, 2.5, 7.5));
            assertFalse(ANY_INT.any_int(1.0, 1.0, 2.5));
        }

    @Test
        public void test_gemini_6() {
            // Zeros are valid integers
            assertTrue(ANY_INT.any_int(0.0, 0.0, 0.0));
            assertTrue(ANY_INT.any_int(5.0, 0.0, 5.0));
            assertFalse(ANY_INT.any_int(5.0, 1.0, 0.0));
        }

    @Test
        public void test_gemini_7() {
            // Negative integers summing up correctly
            assertTrue(ANY_INT.any_int(-5.0, -2.0, -7.0));
            assertTrue(ANY_INT.any_int(-3.0, 5.0, 2.0));
        }

    @Test
        void test_openai_0() {
            assertTrue(ANY_INT.any_int(5, 2, 7));
            assertTrue(ANY_INT.any_int(3, -2, 1));
            assertTrue(ANY_INT.any_int(1, 2, 3));
            assertTrue(ANY_INT.any_int(1, 3, 2));
            assertTrue(ANY_INT.any_int(3, 1, 2));
        }

    @Test
        void test_openai_1() {
            assertFalse(ANY_INT.any_int(3, 2, 2));
            assertFalse(ANY_INT.any_int(4, 6, 9));
            assertFalse(ANY_INT.any_int(-2, -3, -6));
        }

    @Test
        void test_openai_2() {
            assertFalse(ANY_INT.any_int(3.6, -2.2, 2));
            assertFalse(ANY_INT.any_int(1.5, 2, 3));
            assertFalse(ANY_INT.any_int(1, 2.25, 3));
            assertFalse(ANY_INT.any_int(1, 2, 3.5));
        }

    @Test
        void test_openai_3() {
            assertTrue(ANY_INT.any_int(0, 0, 0));
            assertTrue(ANY_INT.any_int(5, -5, 0));
            assertTrue(ANY_INT.any_int(-4, 1, -3));
            assertFalse(ANY_INT.any_int(0, 2, 3));
        }

    @Test
        void test_openai_4() {
            assertTrue(ANY_INT.any_int(0, Integer.MAX_VALUE, Integer.MAX_VALUE));
            assertTrue(ANY_INT.any_int(0, Integer.MIN_VALUE, Integer.MIN_VALUE));
            assertFalse(ANY_INT.any_int(Integer.MAX_VALUE, 1, Integer.MIN_VALUE));
        }

    @Test
        void test_openai_5() {
            assertFalse(ANY_INT.any_int(2147483648.0, 0, 2147483648.0));
            assertFalse(ANY_INT.any_int(-2147483649.0, 0, -2147483649.0));
        }

    @Test
        public void test_cohere_0() {
            assertTrue(ANY_INT.any_int(5, 2, 7));
            assertTrue(ANY_INT.any_int(3, -2, 1));
            assertTrue(ANY_INT.any_int(0, 0, 0));
            assertTrue(ANY_INT.any_int(1, 1, 2));
        }

    @Test
        public void test_cohere_1() {
            assertFalse(ANY_INT.any_int(3, 2, 2));
            assertFalse(ANY_INT.any_int(3.6, -2.2, 2));
            assertFalse(ANY_INT.any_int(1, 2, 3.5));
            assertFalse(ANY_INT.any_int(1, 2, 0));
        }

    @Test
        public void test_cohere_2() {
            assertTrue(ANY_INT.any_int(Integer.MAX_VALUE, 0, Integer.MAX_VALUE));
            assertTrue(ANY_INT.any_int(Integer.MIN_VALUE, 0, Integer.MIN_VALUE));
            assertFalse(ANY_INT.any_int(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE));
            assertFalse(ANY_INT.any_int(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE));
        }

    @Test
        public void test_cohere_3() {
            assertTrue(ANY_INT.any_int(1, 1, 2));
            assertTrue(ANY_INT.any_int(2, 1, 1));
            assertTrue(ANY_INT.any_int(1, 2, 1));
        }

    @Test
        public void test_cohere_4() {
            assertFalse(ANY_INT.any_int(0, 0, Double.NaN));
            assertFalse(ANY_INT.any_int(Double.NaN, 0, 0));
            assertFalse(ANY_INT.any_int(Double.POSITIVE_INFINITY, 0, 0));
            assertFalse(ANY_INT.any_int(0, Double.NEGATIVE_INFINITY, 0));
        }
}
