package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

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
        Integer[] nums = {-1, -11, -12, -20};
        Integer[] expected = {-1, -11, -12, -20};
        Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOrderByPointsWithLargeNumbers() {
        Integer[] nums = {123456789, 987654321, -123456789, -987654321};
        Integer[] expected = {-123456789, -987654321, 123456789, 987654321};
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
        Integer[] nums = null;
        Integer[] expected = null;
        Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOrderByPointsWithSingleElement() {
        Integer[] nums = {1};
        Integer[] expected = {1};
        Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
        assertArrayEquals(expected, actual);
    }
}