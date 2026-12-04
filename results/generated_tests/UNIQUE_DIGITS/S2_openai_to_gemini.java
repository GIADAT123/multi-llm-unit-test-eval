package humaneval;

import humaneval.correct.UNIQUE_DIGITS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class UNIQUE_DIGITSTest {

    private ArrayList<Integer> list(Integer... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    @Test
    void returnsOnlyNumbersWhoseDigitsAreAllOddAndSortsThem() {
        assertEquals(list(1, 15, 33),
                UNIQUE_DIGITS.unique_digits(list(15, 33, 1422, 1)));
    }

    @Test
    void returnsEmptyWhenEveryNumberContainsAnEvenDigit() {
        assertEquals(Collections.emptyList(),
                UNIQUE_DIGITS.unique_digits(list(152, 323, 1422, 10)));
    }

    @Test
    void handlesSingleDigitPositiveNumbers() {
        assertEquals(list(1, 3, 5, 7, 9),
                UNIQUE_DIGITS.unique_digits(list(9, 2, 1, 8, 5, 4, 3, 6, 7)));
    }

    @Test
    void handlesNumbersWithMultipleOddDigits() {
        assertEquals(list(111, 13579, 99999),
                UNIQUE_DIGITS.unique_digits(list(99999, 13579, 111)));
    }

    @Test
    void excludesNumbersWithAnEvenDigitInAnyPosition() {
        assertEquals(list(135, 97531),
                UNIQUE_DIGITS.unique_digits(list(135, 1023, 97531, 97530, 2468)));
    }

    @Test
    void handlesDuplicatesAndSortsInIncreasingOrder() {
        assertEquals(list(11, 11, 15, 31, 31),
                UNIQUE_DIGITS.unique_digits(list(31, 15, 11, 31, 11)));
    }

    @Test
    void handlesTheSmallestPositiveInteger() {
        assertEquals(list(1), UNIQUE_DIGITS.unique_digits(list(1)));
    }

    @Test
    void handlesZeroAsNotAPositiveInput() {
        // The specification limits inputs to positive integers; the implementation
        // accepts zero and includes it because its digit loop does not execute.
        assertEquals(list(0, 1, 3),
                UNIQUE_DIGITS.unique_digits(list(3, 0, 1, 2)));
    }

    @Test
    void emptyInputReturnsAnEmptyList() {
        assertEquals(Collections.emptyList(),
                UNIQUE_DIGITS.unique_digits(new ArrayList<>()));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> UNIQUE_DIGITS.unique_digits(null));
    }

    @Test
    void negativeNumbersAreOutsideTheSpecifiedDomain() {
        // The specification only covers positive integers. The implementation's
        // digit loop does not run for negative values, so it includes them.
        assertEquals(list(-12, -3, 1),
                UNIQUE_DIGITS.unique_digits(list(-3, -12, 1, 2)));
    }
}