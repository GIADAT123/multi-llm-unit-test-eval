package humaneval;

import humaneval.correct.IS_PRIME;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IS_PRIMETest {
    @Test
        public void test_gemini_0() {
            assertFalse(IS_PRIME.is_prime(-1));
            assertFalse(IS_PRIME.is_prime(-5));
            assertFalse(IS_PRIME.is_prime(Integer.MIN_VALUE));
        }

    @Test
        public void test_gemini_1() {
            assertFalse(IS_PRIME.is_prime(0));
            assertFalse(IS_PRIME.is_prime(1));
        }

    @Test
        public void test_gemini_2() {
            assertTrue(IS_PRIME.is_prime(2));
            assertTrue(IS_PRIME.is_prime(3));
        }

    @Test
        public void test_gemini_3() {
            assertFalse(IS_PRIME.is_prime(4));
            assertFalse(IS_PRIME.is_prime(6));
            assertFalse(IS_PRIME.is_prime(8));
            assertFalse(IS_PRIME.is_prime(9));
            assertFalse(IS_PRIME.is_prime(15));
        }

    @Test
        public void test_gemini_4() {
            assertTrue(IS_PRIME.is_prime(5));
            assertTrue(IS_PRIME.is_prime(7));
            assertTrue(IS_PRIME.is_prime(11));
            assertTrue(IS_PRIME.is_prime(13));
            assertTrue(IS_PRIME.is_prime(17));
            assertTrue(IS_PRIME.is_prime(19));
        }

    @Test
        void test_openai_0() {
            assertFalse(IS_PRIME.is_prime(Integer.MIN_VALUE));
            assertFalse(IS_PRIME.is_prime(-1));
            assertFalse(IS_PRIME.is_prime(0));
            assertFalse(IS_PRIME.is_prime(1));
        }

    @Test
        void test_openai_1() {
            assertTrue(IS_PRIME.is_prime(2));
            assertTrue(IS_PRIME.is_prime(3));
            assertTrue(IS_PRIME.is_prime(5));
            assertTrue(IS_PRIME.is_prime(13));
            assertTrue(IS_PRIME.is_prime(97));
        }

    @Test
        void test_openai_2() {
            assertFalse(IS_PRIME.is_prime(4));
            assertFalse(IS_PRIME.is_prime(6));
            assertFalse(IS_PRIME.is_prime(9));
            assertFalse(IS_PRIME.is_prime(25));
            assertFalse(IS_PRIME.is_prime(100));
        }

    @Test
        void test_openai_3() {
            assertFalse(IS_PRIME.is_prime(2 - 1));
            assertTrue(IS_PRIME.is_prime(2));
            assertTrue(IS_PRIME.is_prime(3));
            assertFalse(IS_PRIME.is_prime(4));
        }

    @Test
        public void test_cohere_0() {
            // Normal cases
            assertTrue(IS_PRIME.is_prime(2));
            assertTrue(IS_PRIME.is_prime(3));
            assertTrue(IS_PRIME.is_prime(5));
            assertTrue(IS_PRIME.is_prime(7));
            assertTrue(IS_PRIME.is_prime(11));
    
            // Boundary values
            assertTrue(IS_PRIME.is_prime(Integer.MAX_VALUE));
            assertFalse(IS_PRIME.is_prime(Integer.MIN_VALUE));
    
            // Edge cases
            assertFalse(IS_PRIME.is_prime(1));
            assertFalse(IS_PRIME.is_prime(4));
            assertFalse(IS_PRIME.is_prime(6));
            assertFalse(IS_PRIME.is_prime(9));
    
            // Negative numbers
            assertFalse(IS_PRIME.is_prime(-1));
            assertFalse(IS_PRIME.is_prime(-2));
            assertFalse(IS_PRIME.is_prime(-3));
        }
}
