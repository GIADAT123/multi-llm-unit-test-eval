package humaneval;

import humaneval.correct.FIZZ_BUZZ;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FIZZ_BUZZTest {

    @Test
    void returnsZeroForInputsWithNoMatchingNumbersContainingSeven() {
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(0));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(1));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(11));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(14));
    }

    @Test
    void countsSevenInMultiplesOfElevenOrThirteenBelowN() {
        // 77 is the first qualifying number containing a 7; it contributes two digits.
        assertEquals(2, FIZZ_BUZZ.fizz_buzz(78));

        // 77 and 117 qualify below 118; only 77 contains a 7.
        assertEquals(2, FIZZ_BUZZ.fizz_buzz(118));

        // 77, 117, 143, and 154 qualify below 155; 154 contributes one digit.
        assertEquals(3, FIZZ_BUZZ.fizz_buzz(155));
    }

    @Test
    void excludesNAndCountsEachOccurrenceOfSeven() {
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(77));
        assertEquals(2, FIZZ_BUZZ.fizz_buzz(78));

        // 77 contributes two sevens, while 187 contributes one.
        assertEquals(3, FIZZ_BUZZ.fizz_buzz(188));
    }

    @Test
    void handlesNegativeAndSmallBoundaryInputs() {
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(-100));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(-1));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(0));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(2));
    }

    @Test
    void countsNumbersThatAreMultiplesOfBothDivisorsOnlyOnce() {
        // 143 is divisible by both 11 and 13 and contains no 7.
        assertEquals(2, FIZZ_BUZZ.fizz_buzz(144));
    }
}