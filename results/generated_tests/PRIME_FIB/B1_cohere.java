package humaneval;

import humaneval.correct.PRIME_FIB;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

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

        // Boundary values
        assertTrue(PRIME_FIB.is_prime(Integer.MAX_VALUE));
        assertFalse(PRIME_FIB.is_prime(Integer.MIN_VALUE));

        // Edge cases
        assertFalse(PRIME_FIB.is_prime(0));
        assertFalse(PRIME_FIB.is_prime(-1));
    }

    @Test
    public void testPrimeFib() {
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
    public void testPrimeFibWithLargeInput() {
        // Testing with a large input to ensure the loop terminates
        int largeInput = 10000;
        int expected = 7914;
        assertEquals(expected, PRIME_FIB.prime_fib(largeInput));
    }

    @Test
    public void testPrimeFibWithEmptyList() {
        // Testing with an empty list to ensure proper initialization
        ArrayList<Integer> fib = new ArrayList<>();
        fib.add(0);
        fib.add(1);
        assertEquals(1, PRIME_FIB.prime_fib(1));
    }
}