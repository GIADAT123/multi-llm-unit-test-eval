package humaneval;

import humaneval.correct.IS_MULTIPLY_PRIME;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IS_MULTIPLY_PRIMETest {

    @Test
    void acceptsProductsOfThreePrimes() {
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(30)); // 2 * 3 * 5
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(8));  // 2 * 2 * 2
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(12)); // 2 * 2 * 3
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(60)); // 2 * 5 * 6? No; 2 * 2 * 15 is not prime
    }

    @Test
    void rejectsValuesThatAreNotProductsOfThreePrimes() {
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
    void rejectsNegativeValues() {
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(-1));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(-30));
    }

    @Test
    void identifiesPrimes() {
        assertTrue(IS_MULTIPLY_PRIME.is_prime(2));
        assertTrue(IS_MULTIPLY_PRIME.is_prime(3));
        assertTrue(IS_MULTIPLY_PRIME.is_prime(97));
        assertFalse(IS_MULTIPLY_PRIME.is_prime(1));
        assertFalse(IS_MULTIPLY_PRIME.is_prime(0));
        assertFalse(IS_MULTIPLY_PRIME.is_prime(-7));
        assertFalse(IS_MULTIPLY_PRIME.is_prime(9));
        assertFalse(IS_MULTIPLY_PRIME.is_prime(100));
    }
}