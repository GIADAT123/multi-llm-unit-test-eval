package humaneval;

import humaneval.correct.PRIME_FIB;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PRIME_FIBTest {

    @Test
    public void testIsPrimeEdgeCases() {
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
    public void testPrimeFibSmallValues() {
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
    public void testPrimeFibLargerValues() {
        // Let's verify a larger n, e.g., n = 6
        // Continuing Fibonacci sequence:
        // 12th: 144, 13th: 233 (prime), 14th: 377, 15th: 610, 16th: 987, 17th: 1597 (prime)
        // Let's check n = 6 -> 233
        assertEquals(233, PRIME_FIB.prime_fib(6));
    }
}