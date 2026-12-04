package humaneval;

import humaneval.correct.SKJKASDKD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SKJKASDKDTest {

    @Test
    void testSkjkasdkd() {
        // Normal case from example 1
        int[] lst = {0, 3, 2, 1, 3, 5, 7, 4, 5, 5, 5, 2, 181, 32, 4, 32, 3, 2, 32, 324, 4, 3};
        int expected = 10;
        int actual = SKJKASDKD.skjkasdkd(lst);
        assertEquals(expected, actual);

        // Single prime element
        lst = new int[]{2};
        expected = 2;
        actual = SKJKASDKD.skjkasdkd(lst);
        assertEquals(expected, actual);

        // Multiple primes, largest is 13 -> sum of digits is 1 + 3 = 4
        lst = new int[]{2, 3, 5, 7, 11, 13};
        expected = 4;
        actual = SKJKASDKD.skjkasdkd(lst);
        assertEquals(expected, actual);

        // Empty list
        lst = new int[0];
        expected = 0;
        actual = SKJKASDKD.skjkasdkd(lst);
        assertEquals(expected, actual);

        // Negative numbers and non-primes
        lst = new int[]{-1, -2, -3, -5, -7, 0, 1, 4, 6, 8, 9};
        expected = 0; // No positive primes found, max remains 0 -> sum of digits of 0 is 0
        actual = SKJKASDKD.skjkasdkd(lst);
        assertEquals(expected, actual);
    }

    @Test
    void testAdditionalExamples() {
        // Example 2: For lst = [1,0,1,8,2,4597,2,1,3,40,1,2,1,2,4,2,5,1] output should be 25 (4597 -> 4+5+9+7 = 25)
        int[] lst = {1, 0, 1, 8, 2, 4597, 2, 1, 3, 40, 1, 2, 1, 2, 4, 2, 5, 1};
        assertEquals(25, SKJKASDKD.skjkasdkd(lst));

        // Example 5: For lst = [0,81,12,3,1,21] output should be 3
        int[] lst2 = {0, 81, 12, 3, 1, 21};
        assertEquals(3, SKJKASDKD.skjkasdkd(lst2));
    }

    @Test
    void testIsPrimeDirectly() {
        // Testing the helper method is_prime explicitly
        assertFalse(SKJKASDKD.is_prime(0));
        assertFalse(SKJKASDKD.is_prime(1));
        assertTrue(SKJKASDKD.is_prime(2));
        assertTrue(SKJKASDKD.is_prime(3));
        assertFalse(SKJKASDKD.is_prime(4));
        assertTrue(SKJKASDKD.is_prime(181));
        assertFalse(SKJKASDKD.is_prime(182));
    }
}