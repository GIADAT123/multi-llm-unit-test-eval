package humaneval;

import humaneval.correct.IS_MULTIPLY_PRIME;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IS_MULTIPLY_PRIMETest {
    @Test
        public void test_gemini_0() {
            // 30 = 2 * 3 * 5 (all prime, product is 30)
            assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(30));
        }

    @Test
        public void test_gemini_1() {
            // 2 * 2 * 2 = 8
            assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(8));
    
            // 2 * 2 * 3 = 12
            assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(12));
    
            // 3 * 3 * 3 = 27
            assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(27));
    
            // 2 * 3 * 7 = 42
            assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(42));
        }

    @Test
        public void test_gemini_2() {
            // 1 is not a product of 3 primes
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(1));
    
            // Prime numbers themselves cannot be the product of 3 primes
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(2));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(3));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(5));
    
            // Product of 2 primes (e.g., 2 * 3 = 6)
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(6));
    
            // Product of 4 primes (e.g., 2 * 2 * 2 * 2 = 16)
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(16));
        }

    @Test
        public void test_gemini_3() {
            // Zero and negative numbers
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(0));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(-30));
        }

    @Test
        void test_openai_1() {
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(0));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(1));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(2));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(3));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(4));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(5));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(6));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(9));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(10));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(100));
        }

    @Test
        void test_openai_2() {
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(-1));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(-30));
        }

    @Test
        public void test_cohere_1() {
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(24));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(48));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(72));
        }

    @Test
        public void test_cohere_2() {
            assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(99));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(100));
        }

    @Test
        public void test_cohere_3() {
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(1));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(2));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(3));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(4));
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(5));
        }

    @Test
        public void test_cohere_4() {
            assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(0));
        }
}
