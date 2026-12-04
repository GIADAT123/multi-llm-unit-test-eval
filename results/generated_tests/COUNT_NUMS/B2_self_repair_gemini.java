package humaneval;

import humaneval.correct.COUNT_NUMS;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class COUNT_NUMSTest {

    @Test
    public void testEmptyList() {
        ArrayList<Integer> arr = new ArrayList<>();
        assertEquals(0, COUNT_NUMS.count_nums(arr));
    }

    @Test
    public void testPositiveNumbersPositiveSum() {
        // 123 -> sum = 1 + 2 + 3 = 6 > 0 -> count
        // 5 -> sum = 5 > 0 -> count
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(123, 5));
        assertEquals(2, COUNT_NUMS.count_nums(arr));
    }

    @Test
    public void testPositiveNumbersZeroSum() {
        // 0 -> sum = 0 (not > 0) -> do not count
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(0));
        assertEquals(0, COUNT_NUMS.count_nums(arr));
    }

    @Test
    public void testNegativeNumbersHandling() {
        // -12 -> neg=true, num=12, sum = -(1) + 2 = 1 > 0 -> count
        // -19 -> neg=true, num=19, sum = -(1) + 9 = 8 > 0 -> count
        // -11 -> neg=true, num=11, sum = -(1) + 1 = 0 (not > 0) -> do not count
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-12, -19, -11));
        assertEquals(2, COUNT_NUMS.count_nums(arr));
    }

    @Test
    public void testMixedNumbers() {
        // 10 -> sum = 1 + 0 = 1 > 0 -> count
        // -10 -> neg=true, num=10, sum = -(1) + 0 = -1 (not > 0) -> do not count
        // 0 -> sum = 0 -> do not count
        // 99 -> sum = 9 + 9 = 18 > 0 -> count
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(10, -10, 0, 99));
        assertEquals(2, COUNT_NUMS.count_nums(arr));
    }

    @Test
    public void testSingleDigitNegative() {
        // -5 -> neg=true, num=5, sum = -5 (not > 0) -> do not count
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-5));
        assertEquals(0, COUNT_NUMS.count_nums(arr));
    }

    @Test
    public void testExactZeroSumBoundaryForNegative() {
        // Targets ConditionalsBoundaryMutator on line 9 (i == 0 vs i < 1 or similar boundary mutations)
        // For a number like -9, digits are ['9'], i=0.
        // If neg=true and i=0: sum = -('9' - '0') = -9, which is not > 0.
        // Let's test a negative number where sum results in exactly 0 or boundary tests.
        // E.g., -11 -> sum = -1 + 1 = 0.
        // E.g., -10 -> sum = -1 + 0 = -1.
        // Let's add a test with -1 to verify boundary behavior:
        // -1 -> neg=true, num=1, i=0: sum = -1. Not > 0.
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-1));
        assertEquals(0, COUNT_NUMS.count_nums(arr));
    }
}