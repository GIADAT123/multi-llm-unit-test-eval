package humaneval;

import humaneval.correct.LARGEST_PRIME_FACTOR;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LARGEST_PRIME_FACTORTest {

    @Test
    public void testLargestPrimeFactor() {
        assertEquals(29, LARGEST_PRIME_FACTOR.largest_prime_factor(13195));
        assertEquals(2, LARGEST_PRIME_FACTOR.largest_prime_factor(2048));
        assertEquals(1, LARGEST_PRIME_FACTOR.largest_prime_factor(2)); // Boundary value: n = 2 is not a prime
        assertEquals(1, LARGEST_PRIME_FACTOR.largest_prime_factor(1)); // Edge case: n = 1 is not a prime
        assertEquals(1, LARGEST_PRIME_FACTOR.largest_prime_factor(0)); // Edge case: n = 0 is not a valid input
        assertEquals(1, LARGEST_PRIME_FACTOR.largest_prime_factor(-1)); // Negative number: n = -1 is not a valid input
    }
}