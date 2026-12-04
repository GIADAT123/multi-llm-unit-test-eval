package humaneval;

import humaneval.correct.LARGEST_PRIME_FACTOR;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LARGEST_PRIME_FACTORTest {

    @Test
    void returnsLargestPrimeFactorForExampleInputs() {
        assertEquals(29, LARGEST_PRIME_FACTOR.largest_prime_factor(13195));
        assertEquals(2, LARGEST_PRIME_FACTOR.largest_prime_factor(2048));
    }

    @Test
    void handlesCompositeNumbersWithDifferentFactorizations() {
        assertEquals(3, LARGEST_PRIME_FACTOR.largest_prime_factor(12));
        assertEquals(5, LARGEST_PRIME_FACTOR.largest_prime_factor(30));
        assertEquals(7, LARGEST_PRIME_FACTOR.largest_prime_factor(49));
        assertEquals(13, LARGEST_PRIME_FACTOR.largest_prime_factor(1001));
    }

    @Test
    void isPrimeRecognizesPrimeAndCompositeValues() {
        assertFalse(LARGEST_PRIME_FACTOR.is_prime(-1));
        assertFalse(LARGEST_PRIME_FACTOR.is_prime(0));
        assertFalse(LARGEST_PRIME_FACTOR.is_prime(1));
        assertTrue(LARGEST_PRIME_FACTOR.is_prime(2));
        assertTrue(LARGEST_PRIME_FACTOR.is_prime(13));
        assertFalse(LARGEST_PRIME_FACTOR.is_prime(4));
        assertFalse(LARGEST_PRIME_FACTOR.is_prime(15));
    }

    @Test
    void largestPrimeFactorSpecificationAppliesToCompositeInputsGreaterThanOne() {
        assertEquals(2, LARGEST_PRIME_FACTOR.largest_prime_factor(4));
        assertEquals(3, LARGEST_PRIME_FACTOR.largest_prime_factor(9));
        assertEquals(5, LARGEST_PRIME_FACTOR.largest_prime_factor(25));
    }
}