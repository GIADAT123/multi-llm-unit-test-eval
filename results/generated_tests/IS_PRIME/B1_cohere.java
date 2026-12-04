package humaneval;

import humaneval.correct.IS_PRIME;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IS_PRIMETest {

    @Test
    public void testIsPrime() {
        // Normal cases
        assertTrue(IS_PRIME.is_prime(2));
        assertTrue(IS_PRIME.is_prime(3));
        assertTrue(IS_PRIME.is_prime(5));
        assertTrue(IS_PRIME.is_prime(7));
        assertTrue(IS_PRIME.is_prime(11));

        // Boundary values
        assertTrue(IS_PRIME.is_prime(Integer.MAX_VALUE));
        assertFalse(IS_PRIME.is_prime(Integer.MIN_VALUE));

        // Edge cases
        assertFalse(IS_PRIME.is_prime(1));
        assertFalse(IS_PRIME.is_prime(4));
        assertFalse(IS_PRIME.is_prime(6));
        assertFalse(IS_PRIME.is_prime(9));

        // Negative numbers
        assertFalse(IS_PRIME.is_prime(-1));
        assertFalse(IS_PRIME.is_prime(-2));
        assertFalse(IS_PRIME.is_prime(-3));
    }
}