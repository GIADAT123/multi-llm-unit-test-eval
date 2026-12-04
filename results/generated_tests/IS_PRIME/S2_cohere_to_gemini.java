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

        // Specific test to kill the ConditionalsBoundaryMutator mutant on the loop condition (`k < n - 1` vs `k <= n - 1`)
        // For n = 4: loop checks k = 2. 4 % 2 == 0 -> returns false.
        // For n = 2: loop condition `k < 2 - 1` (k < 1) is false initially, returns true.
        // Let's test n = 3: loop checks k = 2. With `k < 3 - 1` (k < 2), the loop doesn't run, returns true.
        // If mutated to `k <= 3 - 1` (k <= 2), for n = 3 it would check k = 2, 3 % 2 != 0, still true.
        // What about n = 4? Checked above.
        // What about a prime where `n - 1` matters? Prime numbers > 2 are odd, so `n - 1` is even. 
        // For n = 3, `n - 1 = 2`. The loop runs for `k = 2` if boundary is `<=`. 3 % 2 != 0, so it passes.
        // To kill the boundary mutant on `k < n - 1`: we need a number where testing `k = n - 1` gives a different result if executed.
        // But `n - 1` for any `n > 2` is even. If `n` is an odd prime (e.g., 3, 5, 7), `n - 1` is composite (except for n=3 where n-1=2, which is prime).
        // Let's test n = 3 specifically, and also other small numbers to ensure all paths are thoroughly exercised.
        assertTrue(IS_PRIME.is_prime(3));
        
        // Negative numbers
        assertFalse(IS_PRIME.is_prime(-1));
        assertFalse(IS_PRIME.is_prime(-2));
        assertFalse(IS_PRIME.is_prime(-3));
        assertFalse(IS_PRIME.is_prime(0));
    }
}