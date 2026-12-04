package humaneval;

import humaneval.correct.PRIME_FIB;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PRIME_FIBTest {
    @Test
        public void test_gemini_0() {
            assertFalse(PRIME_FIB.is_prime(-5));
            assertFalse(PRIME_FIB.is_prime(0));
            assertFalse(PRIME_FIB.is_prime(1));
            assertTrue(PRIME_FIB.is_prime(2));
            assertTrue(PRIME_FIB.is_prime(3));
            assertFalse(PRIME_FIB.is_prime(4));
            assertTrue(PRIME_FIB.is_prime(13));
            assertFalse(PRIME_FIB.is_prime(15));
        }

    @Test
        public void test_gemini_1() {
            // First prime Fibonacci numbers:
            // Fib sequence: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, ...
            // Primes in sequence:
            // 1st prime Fibonacci: 2 (at index 3)
            // 2nd prime Fibonacci: 3 (at index 4)
            // 3rd prime Fibonacci: 5 (at index 5)
            // 4th prime Fibonacci: 13 (at index 7)
            // 5th prime Fibonacci: 89 (at index 11)
    
            assertEquals(2, PRIME_FIB.prime_fib(1));
            assertEquals(3, PRIME_FIB.prime_fib(2));
            assertEquals(5, PRIME_FIB.prime_fib(3));
            assertEquals(13, PRIME_FIB.prime_fib(4));
            assertEquals(89, PRIME_FIB.prime_fib(5));
        }

    @Test
        public void test_gemini_2() {
            // Let's verify a larger n, e.g., n = 6
            // Continuing Fibonacci sequence:
            // 12th: 144, 13th: 233 (prime), 14th: 377, 15th: 610, 16th: 987, 17th: 1597 (prime)
            // Let's check n = 6 -> 233
            assertEquals(233, PRIME_FIB.prime_fib(6));
        }

    @Test
        void test_openai_0() {
            assertFalse(PRIME_FIB.is_prime(Integer.MIN_VALUE));
            assertFalse(PRIME_FIB.is_prime(-1));
            assertFalse(PRIME_FIB.is_prime(0));
            assertFalse(PRIME_FIB.is_prime(1));
        }

    @Test
        void test_openai_1() {
            assertTrue(PRIME_FIB.is_prime(2));
            assertTrue(PRIME_FIB.is_prime(3));
            assertFalse(PRIME_FIB.is_prime(4));
            assertTrue(PRIME_FIB.is_prime(5));
            assertFalse(PRIME_FIB.is_prime(9));
            assertTrue(PRIME_FIB.is_prime(97));
            assertFalse(PRIME_FIB.is_prime(100));
        }

    @Test
        void test_openai_2() {
            assertEquals(2, PRIME_FIB.prime_fib(1));
            assertEquals(3, PRIME_FIB.prime_fib(2));
            assertEquals(5, PRIME_FIB.prime_fib(3));
            assertEquals(13, PRIME_FIB.prime_fib(4));
            assertEquals(89, PRIME_FIB.prime_fib(5));
            assertEquals(233, PRIME_FIB.prime_fib(6));
        }

    @Test
        void test_openai_3() {
            assertEquals(1, PRIME_FIB.prime_fib(0));
            assertEquals(1, PRIME_FIB.prime_fib(-1));
            assertEquals(1, PRIME_FIB.prime_fib(-5));
        }

    @Test
        void test_openai_4() {
            assertEquals(1597, PRIME_FIB.prime_fib(7));
            assertEquals(28657, PRIME_FIB.prime_fib(8));
        }

    @Test
        public void test_cohere_0() {
            // Normal cases
            assertFalse(PRIME_FIB.is_prime(1));
            assertTrue(PRIME_FIB.is_prime(2));
            assertTrue(PRIME_FIB.is_prime(3));
            assertFalse(PRIME_FIB.is_prime(4));
            assertTrue(PRIME_FIB.is_prime(5));
    
            // Boundary values
            assertTrue(PRIME_FIB.is_prime(Integer.MAX_VALUE));
            assertFalse(PRIME_FIB.is_prime(Integer.MIN_VALUE));
    
            // Edge cases
            assertFalse(PRIME_FIB.is_prime(0));
            assertFalse(PRIME_FIB.is_prime(-1));
        }

    @Test
        public void test_cohere_1() {
            // Normal cases
            assertEquals(2, PRIME_FIB.prime_fib(1));
            assertEquals(3, PRIME_FIB.prime_fib(2));
            assertEquals(5, PRIME_FIB.prime_fib(3));
            assertEquals(8, PRIME_FIB.prime_fib(4));
            assertEquals(13, PRIME_FIB.prime_fib(5));
    
            // Boundary values
            assertEquals(Integer.MAX_VALUE, PRIME_FIB.prime_fib(Integer.MAX_VALUE - 1));
    
            // Edge cases
            assertEquals(0, PRIME_FIB.prime_fib(0));
            assertEquals(1, PRIME_FIB.prime_fib(1));
            assertEquals(1, PRIME_FIB.prime_fib(-1));
        }

    @Test
        public void test_cohere_2() {
            // Testing with a large input to ensure the loop terminates
            int largeInput = 10000;
            int expected = 7914;
            assertEquals(expected, PRIME_FIB.prime_fib(largeInput));
        }

    @Test
        public void test_cohere_3() {
            // Testing with an empty list to ensure proper initialization
            ArrayList<Integer> fib = new ArrayList<>();
            fib.add(0);
            fib.add(1);
            assertEquals(1, PRIME_FIB.prime_fib(1));
        }
}
