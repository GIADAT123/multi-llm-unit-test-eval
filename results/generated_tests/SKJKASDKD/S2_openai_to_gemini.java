package humaneval;

import humaneval.correct.SKJKASDKD;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SKJKASDKDTest {

    @Test
    void matchesProvidedExamples() {
        assertEquals(10, SKJKASDKD.skjkasdkd(new int[]{
                0, 3, 2, 1, 3, 5, 7, 4, 5, 5, 5, 2, 181, 32, 4, 32, 3, 2, 32, 324, 4, 3
        }));
        assertEquals(25, SKJKASDKD.skjkasdkd(new int[]{
                1, 0, 1, 8, 2, 4597, 2, 1, 3, 40, 1, 2, 1, 2, 4, 2, 5, 1
        }));
        assertEquals(13, SKJKASDKD.skjkasdkd(new int[]{
                1, 3, 1, 32, 5107, 34, 83278, 109, 163, 23, 2323, 32, 30, 1, 9, 3
        }));
        assertEquals(11, SKJKASDKD.skjkasdkd(new int[]{
                0, 724, 32, 71, 99, 32, 6, 0, 5, 91, 83, 0, 5, 6
        }));
        assertEquals(3, SKJKASDKD.skjkasdkd(new int[]{0, 81, 12, 3, 1, 21}));
        assertEquals(7, SKJKASDKD.skjkasdkd(new int[]{0, 8, 1, 2, 1, 7}));
    }

    @Test
    void handlesSmallPrimeValues() {
        assertEquals(2, SKJKASDKD.skjkasdkd(new int[]{2}));
        assertEquals(3, SKJKASDKD.skjkasdkd(new int[]{2, 3}));
        assertEquals(7, SKJKASDKD.skjkasdkd(new int[]{2, 3, 5, 7}));
        assertEquals(2, SKJKASDKD.skjkasdkd(new int[]{2, 2, 2}));
    }

    @Test
    void selectsLargestPrimeAndSumsItsDigits() {
        // 97 is prime, sum of digits 9+7 = 16
        assertEquals(16, SKJKASDKD.skjkasdkd(new int[]{97, 89, 83}));
        // 181 is prime, sum of digits 1+8+1 = 10
        assertEquals(10, SKJKASDKD.skjkasdkd(new int[]{181, 179, 173}));
        // 997 is prime, sum of digits 9+9+7 = 25
        assertEquals(25, SKJKASDKD.skjkasdkd(new int[]{997, 991, 983}));
    }

    @Test
    void ignoresZeroOneAndCompositeValues() {
        // When no prime is found, max remains 0, sum of digits of 0 is 0
        assertEquals(0, SKJKASDKD.skjkasdkd(new int[]{0, 1, 4, 9, 25, 49, 100}));
        // 2 is prime, sum of digits of 2 is 2
        assertEquals(2, SKJKASDKD.skjkasdkd(new int[]{2, 4, 6, 8, 9, 10}));
        assertEquals(0, SKJKASDKD.skjkasdkd(new int[]{0, 1}));
    }

    @Test
    void handlesEmptyInput() {
        assertEquals(0, SKJKASDKD.skjkasdkd(new int[]{}));
    }

    @Test
    void handlesNegativeValuesAccordingToPrimeCheck() {
        // Negative numbers and 0/1 are not primes, max remains 0 -> sum 0
        assertEquals(0, SKJKASDKD.skjkasdkd(new int[]{-10, -3, -2, -1, 0, 1}));
        // 2 is prime, max = 2 -> sum 2
        assertEquals(2, SKJKASDKD.skjkasdkd(new int[]{-7, -2, 2}));
    }

    @Test
    void isPrimeRecognizesSmallAndCompositeNumbers() {
        assertTrue(SKJKASDKD.is_prime(2));
        assertTrue(SKJKASDKD.is_prime(3));
        assertTrue(SKJKASDKD.is_prime(5));
        assertFalse(SKJKASDKD.is_prime(4));
        assertFalse(SKJKASDKD.is_prime(9));
        assertFalse(SKJKASDKD.is_prime(25));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SKJKASDKD.skjkasdkd(null));
    }
}