package humaneval;

import humaneval.correct.SPECIAL_FILTER;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SPECIAL_FILTERTest {

    @Test
    void countsNumbersWhoseFirstAndLastDigitsAreOdd() {
        assertEquals(1, SPECIAL_FILTER.special_filter(new int[]{15, -73, 14, -15}));
        assertEquals(2, SPECIAL_FILTER.special_filter(new int[]{33, -2, -3, 45, 21, 109}));
    }

    @Test
    void countsOnlyNumbersGreaterThanTen() {
        assertEquals(0, SPECIAL_FILTER.special_filter(new int[]{-999, -15, -1, 0, 9, 10}));
        assertEquals(1, SPECIAL_FILTER.special_filter(new int[]{11, 10, 9}));
        assertEquals(1, SPECIAL_FILTER.special_filter(new int[]{19, 20, 21}));
    }

    @Test
    void checksBothFirstAndLastDigits() {
        assertEquals(2, SPECIAL_FILTER.special_filter(
                new int[]{11, 13, 15, 17, 19, 31, 35, 39}));
        assertEquals(0, SPECIAL_FILTER.special_filter(
                new int[]{12, 14, 16, 18, 20, 22, 24, 26}));
        assertEquals(0, SPECIAL_FILTER.special_filter(
                new int[]{12, 13, 14, 15, 16, 17, 18, 19}));
        assertEquals(0, SPECIAL_FILTER.special_filter(
                new int[]{21, 31, 41, 51, 61, 71, 81, 91}));
    }

    @Test
    void handlesSingleDigitAndBoundaryValues() {
        assertEquals(0, SPECIAL_FILTER.special_filter(new int[]{0, 1, 3, 5, 7, 9}));
        assertEquals(0, SPECIAL_FILTER.special_filter(new int[]{10}));
        assertEquals(0, SPECIAL_FILTER.special_filter(new int[]{11}));
        assertEquals(1, SPECIAL_FILTER.special_filter(new int[]{13}));
    }

    @Test
    void handlesLargePositiveAndNegativeNumbers() {
        assertEquals(2, SPECIAL_FILTER.special_filter(
                new int[]{13579, 97531, 10001, 99999, 12345, -13579, -99999}));
    }

    @Test
    void handlesEmptyArray() {
        assertEquals(0, SPECIAL_FILTER.special_filter(new int[]{}));
    }

    @Test
    void nullArrayIsNotSupported() {
        assertThrows(NullPointerException.class,
                () -> SPECIAL_FILTER.special_filter(null));
    }
}