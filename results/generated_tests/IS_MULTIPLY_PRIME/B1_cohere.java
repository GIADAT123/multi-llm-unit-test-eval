package humaneval;

import humaneval.correct.IS_MULTIPLY_PRIME;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IS_MULTIPLY_PRIMETest {

    @Test
    public void testIsMultiplyPrime_Positive() {
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(30));
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(60));
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(90));
    }

    @Test
    public void testIsMultiplyPrime_Negative() {
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(24));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(48));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(72));
    }

    @Test
    public void testIsMultiplyPrime_BoundaryValues() {
        assertTrue(IS_MULTIPLY_PRIME.is_multiply_prime(99));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(100));
    }

    @Test
    public void testIsMultiplyPrime_EdgeCases() {
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(1));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(2));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(3));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(4));
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(5));
    }

    @Test
    public void testIsMultiplyPrime_EmptyInput() {
        assertFalse(IS_MULTIPLY_PRIME.is_multiply_prime(0));
    }
}