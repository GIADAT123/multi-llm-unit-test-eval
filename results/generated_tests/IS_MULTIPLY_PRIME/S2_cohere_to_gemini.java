package humaneval;

import humaneval.correct.IS_MULTIPLY_PRIME;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IS_MULTIPLY_PRIMETest {

    @Test
    public void testIsMultiplyPrime_Positive() {
        // 30 = 2 * 3 * 5
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(30));
        // 42 = 2 * 3 * 7
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(42));
        // 70 = 2 * 5 * 7
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(70));
        // 66 = 2 * 3 * 11
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(66));
        // 8 = 2 * 2 * 2
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(8));
        // 27 = 3 * 3 * 3
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(27));
    }

    @Test
    public void testIsMultiplyPrime_Negative() {
        // 60 has prime factors 2, 2, 3, 5 (4 factors)
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(60));
        // 24 = 2 * 2 * 2 * 3 (4 factors)
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(24));
        // 48 = 2 * 2 * 2 * 2 * 3 (5 factors)
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(48));
        // 72 = 2 * 2 * 2 * 3 * 3 (5 factors)
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(72));
        // 90 = 2 * 3 * 3 * 5 (4 factors)
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(90));
    }

    @Test
    public void testIsMultiplyPrime_BoundaryValues() {
        // 99 = 3 * 3 * 11 (3 prime factors)
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(99));
        // 100 = 2 * 2 * 5 * 5 (4 factors)
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(100));
    }

    @Test
    public void testIsMultiplyPrime_EdgeCases() {
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(1));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(2)); // Only 1 prime factor
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(3)); // Only 1 prime factor
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(4)); // 2 * 2 (2 factors)
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(5)); // Only 1 prime factor
    }

    @Test
    public void testIsMultiplyPrime_EmptyInput() {
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(0));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(-30));
    }

    @Test
    public void testIsPrimeHelper() {
        // Testing the helper method is_prime explicitly
        assertTrue(IS_MULTIPLY_PRIME.is_prime(2));
        assertTrue(IS_MULTIPLY_PRIME.is_prime(3));
        assertTrue(IS_MULTIPLY_PRIME.is_prime(5));
        assertTrue(IS_MULTIPLY_PRIME.is_prime(7));
        assertFalse(IS_MULTIPLY_PRIME.is_prime(1));
        assertFalse(IS_MULTIPLY_PRIME.is_prime(4));
        assertFalse(IS_MULTIPLY_PRIME.is_prime(9));
    }
}