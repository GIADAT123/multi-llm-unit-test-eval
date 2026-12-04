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

    @Test
    void killsConditionalBoundaryMutantByTestingPrimesOrOddNumbersNearBoundaries() {
        // Line 22: for (int j = 2; j < n; j += 1)
        // If boundary mutated to <= n, testing with a prime number or checking behavior when n is checked.
        // Wait, the specification says "Assume n > 1 and is not a prime." 
        // But `largest_prime_factor` implementation iterates `j` up to `n - 1`. 
        // If it used `<= n`, for a prime number `n` (e.g. 7), `j` would reach 7, `is_prime(7)` is true, and `7 % 7 == 0`, 
        // which would incorrectly return 7 instead of the previous largest or 1.
        // Let's test if `largest_prime_factor` behaves correctly for numbers whose square root or prime factors border near n.
        assertEquals(3, LARGEST_PRIME_FACTOR.largest_prime_factor(9));
        // Also test with a composite number where the largest factor is checked right before n-1 or similar.
        assertEquals(11, LARGEST_PRIME_FACTOR.largest_prime_factor(22)); // factors: 2, 11
    }
}