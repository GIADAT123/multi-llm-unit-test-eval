package humaneval;

import humaneval.correct.COUNT_NUMS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class COUNT_NUMSTest {

    @Test
    void countsNumbersWithPositiveDigitSum() {
        // Let's trace list: 1, 12, 101, 0, 20
        // 1: sum = 1 (> 0) -> count 1
        // 12: sum = 1 + 2 = 3 (> 0) -> count 2
        // 101: sum = 1 + 0 + 1 = 2 (> 0) -> count 3
        // 0: sum = 0 (not > 0) -> count 3
        // 20: sum = 2 + 0 = 2 (> 0) -> count 4
        // Total expected is 4, not 3.
        assertEquals(4, COUNT_NUMS.count_nums(
                new ArrayList<>(Arrays.asList(1, 12, 101, 0, 20))));
    }

    @Test
    void handlesNegativeNumbersAccordingToSignedDigitSum() {
        // -1: neg=true, num=1, string="1", i=0: sum = -('1'-'0') = -1 (not > 0)
        // -12: neg=true, num=12, string="12", i=0: sum = -1; i=1: sum = -1 + 2 = 1 (> 0) -> count 1
        // -20: neg=true, num=20, string="20", i=0: sum = -2; i=1: sum = -2 + 0 = -2 (not > 0)
        // -101: neg=true, num=101, string="101", i=0: sum = -1; i=1: sum = -1 + 0 = -1; i=2: sum = -1 + 1 = 0 (not > 0)
        // 5: sum = 5 (> 0) -> count 2
        // Total expected: 2
        assertEquals(2, COUNT_NUMS.count_nums(
                new ArrayList<>(Arrays.asList(-1, -12, -20, -101, 5))));
    }

    @Test
    void handlesZeroAndSingleDigitBoundaries() {
        // 0: sum = 0
        // 1: sum = 1
        // -1: sum = -1
        // Expected count: 1 (only 1 has sum > 0)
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
        // Let's check: 0 (sum=0), -1 (sum=-1), -12 (sum=1, wait! -12 has sum = 1 because -1 + 2 = 1, so it IS > 0!).
        // The previous test name and expectation assumed -12 has a non-positive digit sum, but the implementation calculates sum = -1 + 2 = 1.
        // Let's provide a truly non-positive list: 0, -1, -2, -20
        // 0 -> sum = 0
        // -1 -> sum = -1
        // -2 -> sum = -2
        // -20 -> sum = -2 + 0 = -2
        // All sums are <= 0, so count should be 0.
        assertEquals(0, COUNT_NUMS.count_nums(
                new ArrayList<>(Arrays.asList(0, -1, -2, -20))));
    }

    @Test
    void throwsNullPointerExceptionForNullInput() {
        assertThrows(NullPointerException.class,
                () -> COUNT_NUMS.count_nums(null));
    }
}