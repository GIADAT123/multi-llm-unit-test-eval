package humaneval;

import humaneval.correct.PRIME_FIB;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PRIME_FIBTest {

    @Test
    public void testIsPrime() {
        // Normal cases
        assertFalse(PRIME_FIB.is_prime(1));
        assertTrue(PRIME_FIB.is_prime(2));
        assertTrue(PRIME_FIB.is_prime(3));
        assertFalse(PRIME_FIB.is_prime(4));
        assertTrue(PRIME_FIB.is_prime(5));

        // Edge cases
        assertFalse(PRIME_FIB.is_prime(0));
        assertFalse(PRIME_FIB.is_prime(-1));
        assertFalse(PRIME_FIB.is_prime(-5));
    }

    @Test
    public void testPrimeFib() {
        // The Fibonacci sequence: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, ...
        // Prime Fibonacci numbers:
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
    public void testPrimeFibWithModerateInput() {
        // Testing a slightly larger prime Fibonacci index
        // 6th prime Fibonacci is 233 (at index 13)
        assertEquals(233, PRIME_FIB.prime_fib(6));
    }
}