package humaneval;

import humaneval.correct.COUNT_NUMS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class COUNT_NUMSTest {

    @Test
    void countsNumbersWithPositiveDigitSum() {
        assertEquals(3, COUNT_NUMS.count_nums(
                new ArrayList<>(Arrays.asList(1, 12, 101, 0, 20))));
    }

    @Test
    void handlesNegativeNumbersAccordingToSignedDigitSum() {
        assertEquals(2, COUNT_NUMS.count_nums(
                new ArrayList<>(Arrays.asList(-1, -12, -20, -101, 5))));
    }

    @Test
    void handlesZeroAndSingleDigitBoundaries() {
        assertEquals(1, COUNT_NUMS.count_nums(
                new ArrayList<>(Arrays.asList(0, 1, -1))));
    }

    @Test
    void handlesIntegerBoundaries() {
        assertEquals(2, COUNT_NUMS.count_nums(
                new ArrayList<>(Arrays.asList(
                        Integer.MIN_VALUE, Integer.MAX_VALUE))));
    }

    @Test
    void returnsZeroForEmptyList() {
        assertEquals(0, COUNT_NUMS.count_nums(new ArrayList<>()));
    }

    @Test
    void returnsZeroWhenAllDigitSumsAreNonPositive() {
        assertEquals(0, COUNT_NUMS.count_nums(
                new ArrayList<>(Arrays.asList(0, -1, -12, -99))));
    }

    @Test
    void throwsNullPointerExceptionForNullInput() {
        assertThrows(NullPointerException.class,
                () -> COUNT_NUMS.count_nums(null));
    }
}