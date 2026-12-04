package humaneval;

import humaneval.correct.PRIME_FIB;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PRIME_FIBTest {

    @Test
    void isPrimeHandlesValuesBelowTwo() {
        assertFalse(PRIME_FIB.is_prime(Integer.MIN_VALUE));
        assertFalse(PRIME_FIB.is_prime(-1));
        assertFalse(PRIME_FIB.is_prime(0));
        assertFalse(PRIME_FIB.is_prime(1));
    }

    @Test
    void isPrimeRecognizesSmallPrimesAndComposites() {
        assertTrue(PRIME_FIB.is_prime(2));
        assertTrue(PRIME_FIB.is_prime(3));
        assertFalse(PRIME_FIB.is_prime(4));
        assertTrue(PRIME_FIB.is_prime(5));
        assertFalse(PRIME_FIB.is_prime(9));
        assertTrue(PRIME_FIB.is_prime(97));
        assertFalse(PRIME_FIB.is_prime(100));
    }

    @Test
    void primeFibReturnsPrimeFibonacciNumbersInOrder() {
        assertEquals(2, PRIME_FIB.prime_fib(1));
        assertEquals(3, PRIME_FIB.prime_fib(2));
        assertEquals(5, PRIME_FIB.prime_fib(3));
        assertEquals(13, PRIME_FIB.prime_fib(4));
        assertEquals(89, PRIME_FIB.prime_fib(5));
        assertEquals(233, PRIME_FIB.prime_fib(6));
    }

    @Test
    void primeFibHandlesNegativeAndZeroIndicesAsImplemented() {
        assertEquals(1, PRIME_FIB.prime_fib(0));
        assertEquals(1, PRIME_FIB.prime_fib(-1));
        assertEquals(1, PRIME_FIB.prime_fib(-5));
    }

    @Test
    void primeFibHandlesFurtherIndices() {
        assertEquals(1597, PRIME_FIB.prime_fib(7));
        assertEquals(28657, PRIME_FIB.prime_fib(8));
    }
}