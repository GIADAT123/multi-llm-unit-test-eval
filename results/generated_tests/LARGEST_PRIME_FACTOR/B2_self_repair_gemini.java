package humaneval;

import humaneval.correct.LARGEST_PRIME_FACTOR;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LARGEST_PRIME_FACTORTest {

    @Test
    public void testLargestPrimeFactorExample1() {
        // Example from comments: largest_prime_factor(13195) == 29
        assertEquals(29, LARGEST_PRIME_FACTOR.largest_prime_factor(13195));
    }

    @Test
    public void testLargestPrimeFactorExample2() {
        // Example from comments: largest_prime_factor(2048) == 2
        assertEquals(2, LARGEST_PRIME_FACTOR.largest_prime_factor(2048));
    }

    @Test
    public void testLargestPrimeFactorSmallComposite() {
        // 4 = 2 * 2, largest prime factor is 2
        assertEquals(2, LARGEST_PRIME_FACTOR.largest_prime_factor(4));
    }

    @Test
    public void testLargestPrimeFactorWithOddComposite() {
        // 15 = 3 * 5, largest prime factor is 5
        assertEquals(5, LARGEST_PRIME_FACTOR.largest_prime_factor(15));
    }

    @Test
    public void testLargestPrimeFactorSquareOfPrime() {
        // 49 = 7 * 7, largest prime factor is 7
        assertEquals(7, LARGEST_PRIME_FACTOR.largest_prime_factor(49));
    }

    @Test
    public void testLargestPrimeFactorMediumComposite() {
        // 60 = 2 * 2 * 3 * 5, largest prime factor is 5
        assertEquals(5, LARGEST_PRIME_FACTOR.largest_prime_factor(60));
    }

    @Test
    public void testLargestPrimeFactorPrimePowerBoundary() {
        // Test values that specifically target the loop boundary conditions in largest_prime_factor (j < n)
        // For n = 9, factors are 3. The loop checks j from 2 up to 8.
        assertEquals(3, LARGEST_PRIME_FACTOR.largest_prime_factor(9));
        // For n = 25, factors are 5.
        assertEquals(5, LARGEST_PRIME_FACTOR.largest_prime_factor(25));
    }

    @Test
    public void testIsPrimeHelperEdgeCases() {
        // Directly testing the helper method is_prime for completeness and branch coverage
        assertFalse(LARGEST_PRIME_FACTOR.is_prime(-5));
        assertFalse(LARGEST_PRIME_FACTOR.is_prime(0));
        assertFalse(LARGEST_PRIME_FACTOR.is_prime(1));
        assertTrue(LARGEST_PRIME_FACTOR.is_prime(2));
        assertTrue(LARGEST_PRIME_FACTOR.is_prime(3));
        assertFalse(LARGEST_PRIME_FACTOR.is_prime(4));
        assertTrue(LARGEST_PRIME_FACTOR.is_prime(13));
        assertFalse(LARGEST_PRIME_FACTOR.is_prime(15));
    }
}