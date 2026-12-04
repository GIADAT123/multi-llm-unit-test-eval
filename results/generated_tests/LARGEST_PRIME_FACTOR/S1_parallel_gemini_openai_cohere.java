package humaneval;

import humaneval.correct.LARGEST_PRIME_FACTOR;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LARGEST_PRIME_FACTORTest {
    @Test
        public void test_gemini_0() {
            // Example from comments: largest_prime_factor(13195) == 29
            assertEquals(29, LARGEST_PRIME_FACTOR.largest_prime_factor(13195));
        }

    @Test
        public void test_gemini_1() {
            // Example from comments: largest_prime_factor(2048) == 2
            assertEquals(2, LARGEST_PRIME_FACTOR.largest_prime_factor(2048));
        }

    @Test
        public void test_gemini_2() {
            // 4 = 2 * 2, largest prime factor is 2
            assertEquals(2, LARGEST_PRIME_FACTOR.largest_prime_factor(4));
        }

    @Test
        public void test_gemini_3() {
            // 15 = 3 * 5, largest prime factor is 5
            assertEquals(5, LARGEST_PRIME_FACTOR.largest_prime_factor(15));
        }

    @Test
        public void test_gemini_4() {
            // 49 = 7 * 7, largest prime factor is 7
            assertEquals(7, LARGEST_PRIME_FACTOR.largest_prime_factor(49));
        }

    @Test
        public void test_gemini_5() {
            // 60 = 2 * 2 * 3 * 5, largest prime factor is 5
            assertEquals(5, LARGEST_PRIME_FACTOR.largest_prime_factor(60));
        }

    @Test
        public void test_gemini_6() {
            // Directly testing the helper method is_prime for completeness
            assertFalse(LARGEST_PRIME_FACTOR.is_prime(0));
            assertFalse(LARGEST_PRIME_FACTOR.is_prime(1));
            assertTrue(LARGEST_PRIME_FACTOR.is_prime(2));
            assertTrue(LARGEST_PRIME_FACTOR.is_prime(3));
            assertFalse(LARGEST_PRIME_FACTOR.is_prime(4));
            assertTrue(LARGEST_PRIME_FACTOR.is_prime(13));
            assertFalse(LARGEST_PRIME_FACTOR.is_prime(15));
        }

    @Test
        void test_openai_0() {
            assertEquals(29, LARGEST_PRIME_FACTOR.largest_prime_factor(13195));
            assertEquals(2, LARGEST_PRIME_FACTOR.largest_prime_factor(2048));
        }

    @Test
        void test_openai_1() {
            assertEquals(3, LARGEST_PRIME_FACTOR.largest_prime_factor(12));
            assertEquals(5, LARGEST_PRIME_FACTOR.largest_prime_factor(30));
            assertEquals(7, LARGEST_PRIME_FACTOR.largest_prime_factor(49));
            assertEquals(13, LARGEST_PRIME_FACTOR.largest_prime_factor(1001));
        }

    @Test
        void test_openai_2() {
            assertFalse(LARGEST_PRIME_FACTOR.is_prime(-1));
            assertFalse(LARGEST_PRIME_FACTOR.is_prime(0));
            assertFalse(LARGEST_PRIME_FACTOR.is_prime(1));
            assertTrue(LARGEST_PRIME_FACTOR.is_prime(2));
            assertTrue(LARGEST_PRIME_FACTOR.is_prime(13));
            assertFalse(LARGEST_PRIME_FACTOR.is_prime(4));
            assertFalse(LARGEST_PRIME_FACTOR.is_prime(15));
        }

    @Test
        void test_openai_3() {
            assertEquals(2, LARGEST_PRIME_FACTOR.largest_prime_factor(4));
            assertEquals(3, LARGEST_PRIME_FACTOR.largest_prime_factor(9));
            assertEquals(5, LARGEST_PRIME_FACTOR.largest_prime_factor(25));
        }

    @Test
        public void test_cohere_0() {
            assertEquals(29, LARGEST_PRIME_FACTOR.largest_prime_factor(13195));
            assertEquals(2, LARGEST_PRIME_FACTOR.largest_prime_factor(2048));
            assertEquals(1, LARGEST_PRIME_FACTOR.largest_prime_factor(2)); // Boundary value: n = 2 is not a prime
            assertEquals(1, LARGEST_PRIME_FACTOR.largest_prime_factor(1)); // Edge case: n = 1 is not a prime
            assertEquals(1, LARGEST_PRIME_FACTOR.largest_prime_factor(0)); // Edge case: n = 0 is not a valid input
            assertEquals(1, LARGEST_PRIME_FACTOR.largest_prime_factor(-1)); // Negative number: n = -1 is not a valid input
        }
}
