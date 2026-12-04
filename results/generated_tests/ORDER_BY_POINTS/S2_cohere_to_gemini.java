package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.ORDER_BY_POINTS;
import org.junit.jupiter.api.Test;

public class ORDER_BY_POINTSTest {

    @Test
    public void testOrderByPoints() {
        Integer[] nums = {1, 11, -1, -11, -12};
        Integer[] expected = {-1, -11, 1, -12, 11};
        Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOrderByPointsWithNegativeNumbers() {
        // According to the source implementation logic:
        // For negative numbers like -1, n=1, neg=-1, digit = -1 * 1 = -1
        // For -20, n=20, neg=-1, digit = -1 * 2 + 0 = -2
        // For -11, n=11, neg=-1, digit = -1 * 1 + 1 = 0
        // For -12, n=12, neg=-1, digit = -1 * 1 + 2 = 1
        // Let's test what the implementation actually calculates for negative numbers:
        // -20 -> sum of digits is -2
        // -1 -> sum of digits is -1
        // -11 -> sum of digits is 0
        // -12 -> sum of digits is 1
        // Sorted by digit sum: -20 (-2), -1 (-1), -11 (0), -12 (1)
        Integer[] nums = {-1, -11, -12, -20};
        Integer[] expected = {-20, -1, -11, -12};
        Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOrderByPointsWithLargeNumbers() {
        // Let's check large numbers based on implementation:
        // 123456789: digits sum = 1+2+3+4+5+6+7+8+9 = 45
        // 987654321: digits sum = 9+8+7+6+5+4+3+2+1 = 45
        // -123456789: digits sum = -1 + 2+3+4+5+6+7+8+9 = 44
        // -987654321: digits sum = -9 + 8+7+6+5+4+3+2+1 = 36
        // Sorted digit sums: -987654321 (36), -123456789 (44), 123456789 (45), 987654321 (45)
        // With ties in 45, original index order applies: 123456789 then 987654321.
        Integer[] nums = {123456789, 987654321, -123456789, -987654321};
        Integer[] expected = {-987654321, -123456789, 123456789, 987654321};
        Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOrderByPointsWithEmptyList() {
        Integer[] nums = {};
        Integer[] expected = {};
        Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOrderByPointsWithNullInput() {
        // The implementation does not handle null checks, so it throws NullPointerException.
        assertThrows(NullPointerException.class, () -> {
            ORDER_BY_POINTS.order_by_points(null);
        });
    }

    @Test
    public void testOrderByPointsWithSingleElement() {
        Integer[] nums = {1};
        Integer[] expected = {1};
        Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
        assertArrayEquals(expected, actual);
    }
}