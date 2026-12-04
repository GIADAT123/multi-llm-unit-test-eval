package humaneval;

import humaneval.correct.IS_PRIME;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_PRIMETest {

    @Test
    public void testNegativeNumbers() {
        assertFalse(IS_PRIME.is_prime(-1));
        assertFalse(IS_PRIME.is_prime(-5));
        assertFalse(IS_PRIME.is_prime(Integer.MIN_VALUE));
    }

    @Test
    public void testBoundaryValuesLessThanTwo() {
        assertFalse(IS_PRIME.is_prime(0));
        assertFalse(IS_PRIME.is_prime(1));
    }

    @Test
    public void testSmallestPrimes() {
        assertTrue(IS_PRIME.is_prime(2));
        assertTrue(IS_PRIME.is_prime(3));
    }

    @Test
    public void testCompositeNumbers() {
        assertFalse(IS_PRIME.is_prime(4));
        assertFalse(IS_PRIME.is_prime(6));
        assertFalse(IS_PRIME.is_prime(8));
        assertFalse(IS_PRIME.is_prime(9));
        assertFalse(IS_PRIME.is_prime(15));
    }

    @Test
    public void testNormalPrimes() {
        assertTrue(IS_PRIME.is_prime(5));
        assertTrue(IS_PRIME.is_prime(7));
        assertTrue(IS_PRIME.is_prime(11));
        assertTrue(IS_PRIME.is_prime(13));
        assertTrue(IS_PRIME.is_prime(17));
        assertTrue(IS_PRIME.is_prime(19));
    }

    @Test
    public void testSpecificBoundaryForLoopCondition() {
        // The implementation uses: for (int k = 2; k < n - 1; k += 1)
        // For n = 4, loop runs for k = 2. n - 1 = 3, so k < 3 is true (2 < 3).
        // For n = 3, loop runs for k = 2. n - 1 = 2, so k < 2 is false (2 < 2 is false).
        // This test specifically exercises n = 4 and higher to ensure the boundary condition (n - 1) is thoroughly tested.
        assertFalse(IS_PRIME.is_prime(4));
        assertTrue(IS_PRIME.is_prime(3));
    }
}