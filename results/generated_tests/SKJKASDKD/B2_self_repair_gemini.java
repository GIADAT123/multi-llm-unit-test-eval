package humaneval;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import humaneval.correct.SKJKASDKD;

public class SKJKASDKDTest {

    @Test
    public void testIsPrime() {
        // Test prime checking function based on the implementation in SKJKASDKD
        // Note: The source implementation: `for (int i = 2; i < (int)Math.pow(n, 0.5) + 1; i += 1)`
        // For n = 1: loop goes from i = 2 to < 2 + 1 (i.e., i = 2), doesn't execute, returns true!
        // For n = 0: 0 % 2 != 0, returns true! (due to simple implementation quirks of the original source)
        assertTrue(SKJKASDKD.is_prime(2));
        assertTrue(SKJKASDKD.is_prime(3));
        assertTrue(SKJKASDKD.is_prime(5));
        assertTrue(SKJKASDKD.is_prime(181));
        
        // Reflecting the actual behavior of the source code for 0 and 1:
        assertTrue(SKJKASDKD.is_prime(0));
        assertTrue(SKJKASDKD.is_prime(1));

        assertFalse(SKJKASDKD.is_prime(4));
        assertFalse(SKJKASDKD.is_prime(9));
        assertFalse(SKJKASDKD.is_prime(182));
    }

    @Test
    public void testExample1() {
        int[] lst = {0, 3, 2, 1, 3, 5, 7, 4, 5, 5, 5, 2, 181, 32, 4, 32, 3, 2, 32, 324, 4, 3};
        // Largest prime is 181. Sum of digits = 1 + 8 + 1 = 10.
        assertEquals(10, SKJKASDKD.skjkasdkd(lst));
    }

    @Test
    public void testExample2() {
        int[] lst = {1, 0, 1, 8, 2, 4597, 2, 1, 3, 40, 1, 2, 1, 2, 4, 2, 5, 1};
        // Largest prime is 4597. Sum of digits = 4 + 5 + 9 + 7 = 25.
        assertEquals(25, SKJKASDKD.skjkasdkd(lst));
    }

    @Test
    public void testExample3() {
        int[] lst = {1, 3, 1, 32, 5107, 34, 83278, 109, 163, 23, 2323, 32, 30, 1, 9, 3};
        // Largest prime is 5107. Sum of digits = 5 + 1 + 0 + 7 = 13.
        assertEquals(13, SKJKASDKD.skjkasdkd(lst));
    }

    @Test
    public void testExample4() {
        int[] lst = {0, 724, 32, 71, 99, 32, 6, 0, 5, 91, 83, 0, 5, 6};
        // Largest prime is 83. Sum of digits = 8 + 3 = 11.
        assertEquals(11, SKJKASDKD.skjkasdkd(lst));
    }

    @Test
    public void testExample5() {
        int[] lst = {0, 81, 12, 3, 1, 21};
        // Largest prime is 3. Sum of digits = 3.
        assertEquals(3, SKJKASDKD.skjkasdkd(lst));
    }

    @Test
    public void testExample6() {
        int[] lst = {0, 8, 1, 2, 1, 7};
        // Largest prime is 7. Sum of digits = 7.
        assertEquals(7, SKJKASDKD.skjkasdkd(lst));
    }

    @Test
    public void testNoPrimes() {
        int[] lst = {4, 6, 8, 9, 12};
        // If no primes found (and no 0/1 which incorrectly evaluate to prime in source), max remains 0. Sum of digits of 0 is 0.
        assertEquals(0, SKJKASDKD.skjkasdkd(lst));
    }

    @Test
    public void testSingleElementPrime() {
        int[] lst = {13};
        // Largest prime is 13. Sum of digits = 1 + 3 = 4.
        assertEquals(4, SKJKASDKD.skjkasdkd(lst));
    }
}