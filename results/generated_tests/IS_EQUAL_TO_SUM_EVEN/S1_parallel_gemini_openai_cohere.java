package humaneval;

import humaneval.correct.IS_EQUAL_TO_SUM_EVEN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_EQUAL_TO_SUM_EVENTest {
    @Test
        public void test_gemini_0() {
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(1));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(3));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(5));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(7));
        }

    @Test
        public void test_gemini_1() {
            // Examples and boundary cases below 8
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(2));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(4)); // Example: 4 == False
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(6)); // Example: 6 == False
        }

    @Test
        public void test_gemini_2() {
            // Exact boundary where n >= 8 becomes true for even numbers
            assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(8)); // Example: 8 == True
        }

    @Test
        public void test_gemini_3() {
            assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(10));
            assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(12));
            assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(100));
        }

    @Test
        public void test_gemini_4() {
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(9));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(11));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(101));
        }

    @Test
        public void test_gemini_5() {
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(-2));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(-8));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(-10));
        }

    @Test
        public void test_gemini_6() {
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(0));
        }

    @Test
        void test_openai_0() {
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(4));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(6));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(7));
        }

    @Test
        void test_openai_1() {
            assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(8));
            assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(10));
            assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(100));
        }

    @Test
        void test_openai_2() {
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(9));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(11));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(Integer.MAX_VALUE));
        }

    @Test
        void test_openai_3() {
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(0));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(-2));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(-8));
            assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(Integer.MIN_VALUE));
        }

    @Test
        public void test_cohere_0() {
            IS_EQUAL_TO_SUM_EVEN isEqualToSumEven = new IS_EQUAL_TO_SUM_EVEN();
            
            // Normal cases
            assertTrue(isEqualToSumEven.is_equal_to_sum_even(8));
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(4));
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(6));
            
            // Boundary values
            assertTrue(isEqualToSumEven.is_equal_to_sum_even(10));
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(7));
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(9));
            
            // Edge cases
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(0));
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(1));
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(2));
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(3));
            
            // Negative numbers
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(-1));
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(-2));
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(-4));
            assertFalse(isEqualToSumEven.is_equal_to_sum_even(-8));
        }
}
