package humaneval;

import humaneval.correct.ORDER_BY_POINTS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ORDER_BY_POINTSTest {

    @Test
    public void testExampleCase() {
        Integer[] input = {1, 11, -1, -11, -12};
        // Digit sums/values calculation based on method logic:
        // 1 -> 1
        // 11 -> 1 + 1 = 2
        // -1 -> -1 * 1 = -1
        // -11 -> -(1) + 1 = 0
        // -12 -> -(1) + 2 = 1
        // Sorted digit sums will dictate the final order.
        Integer[] expected = {-1, -11, 1, -12, 11};
        assertArrayEquals(expected, ORDER_BY_POINTS.order_by_points(input));
    }

    @Test
    public void testEmptyArray() {
        Integer[] input = {};
        Integer[] expected = {};
        assertArrayEquals(expected, ORDER_BY_POINTS.order_by_points(input));
    }

    @Test
    public void testSingleElement() {
        Integer[] input = {42};
        Integer[] expected = {42};
        assertArrayEquals(expected, ORDER_BY_POINTS.order_by_points(input));
    }

    @Test
    public void testSameDigitSumPreservesOriginalIndexOrder() {
        // 12 (sum 3), 21 (sum 3) -> should keep original index order: {12, 21}
        Integer[] input = {21, 12};
        Integer[] expected = {21, 12};
        assertArrayEquals(expected, ORDER_BY_POINTS.order_by_points(input));
    }
}