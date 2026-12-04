package humaneval;

import humaneval.correct.IS_PRIME;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IS_PRIMETest {

    @Test
    void returnsFalseForValuesLessThanTwo() {
        assertFalse(IS_PRIME.is_prime(Integer.MIN_VALUE));
        assertFalse(IS_PRIME.is_prime(-1));
        assertFalse(IS_PRIME.is_prime(0));
        assertFalse(IS_PRIME.is_prime(1));
    }

    @Test
    void returnsTrueForPrimeNumbers() {
        assertTrue(IS_PRIME.is_prime(2));
        assertTrue(IS_PRIME.is_prime(3));
        assertTrue(IS_PRIME.is_prime(5));
        assertTrue(IS_PRIME.is_prime(13));
        assertTrue(IS_PRIME.is_prime(97));
    }

    @Test
    void returnsFalseForCompositeNumbers() {
        assertFalse(IS_PRIME.is_prime(4));
        assertFalse(IS_PRIME.is_prime(6));
        assertFalse(IS_PRIME.is_prime(9));
        assertFalse(IS_PRIME.is_prime(25));
        assertFalse(IS_PRIME.is_prime(100));
    }

    @Test
    void checksValuesAroundSmallBoundaries() {
        assertFalse(IS_PRIME.is_prime(2 - 1));
        assertTrue(IS_PRIME.is_prime(2));
        assertTrue(IS_PRIME.is_prime(3));
        assertFalse(IS_PRIME.is_prime(4));
    }
}