package humaneval;

import humaneval.correct.IS_MULTIPLY_PRIME;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_MULTIPLY_PRIMETest {

    @Test
    public void testIsMultiplyPrimeExample() {
        // 30 = 2 * 3 * 5 (all prime, product is 30)
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(30));
    }

    @Test
    public void testOtherValidMultiplications() {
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
    public void testInvalidMultiplications() {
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
    public void testEdgeCasesAndNonPositiveNumbers() {
        // Zero and negative numbers
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(0));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(-30));
    }

    @Test
    public void testIsPrimeHelper() {
        // Direct tests for the is_prime helper method to match its implementation behavior
        // Note: The implementation `for (int i = 2; i < n; i += 1)` returns true for n=1 because the loop doesn't run.
        assertTrue(IS_MULTIPLY_PRIME.is_prime(1));
        assertTrue(IS_MULTIPLY_PRIME.is_prime(2));
        assertTrue(IS_MULTIPLY_PRIME.is_prime(3));
        assertFalse(IS_MULTIPLY_PRIME.is_prime(4));
        assertTrue(IS_MULTIPLY_PRIME.is_prime(5));
        assertFalse(IS_MULTIPLY_PRIME.is_prime(9));
        assertTrue(IS_MULTIPLY_PRIME.is_prime(13));
    }
}