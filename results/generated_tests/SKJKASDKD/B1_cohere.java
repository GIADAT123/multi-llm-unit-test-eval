package humaneval;

import humaneval.correct.SKJKASDKD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SKJKASDKDTest {

    @Test
    void testSkjkasdkd() {
        // Normal case
        int[] lst = {0, 3, 2, 1, 3, 5, 7, 4, 5, 5, 5, 2, 181, 32, 4, 32, 3, 2, 32, 324, 4, 3};
        int expected = 10;
        int actual = SKJKASDKD.skjkasdkd(lst);
        assertEquals(expected, actual);

        // Boundary value: largest prime value is 2
        lst = new int[]{2};
        expected = 2;
        actual = SKJKASDKD.skjkasdkd(lst);
        assertEquals(expected, actual);

        // Edge case: largest prime value is 2, but there are other primes in the list
        lst = new int[]{2, 3, 5, 7, 11, 13};
        expected = 2;
        actual = SKJKASDKD.skjkasdkd(lst);
        assertEquals(expected, actual);

        // Empty list
        lst = new int[0];
        expected = 0;
        actual = SKJKASDKD.skjkasdkd(lst);
        assertEquals(expected, actual);

        // Negative numbers
        lst = new int[]{-1, -2, -3, -5, -7};
        expected = 0; // No positive primes, so sum of digits should be 0
        actual = SKJKASDKD.skjkasdkd(lst);
        assertEquals(expected, actual);
    }
}