package humaneval;

import humaneval.correct.ORDER_BY_POINTS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ORDER_BY_POINTSTest {

    @Test
    void sortsByDigitSumAndPreservesOriginalOrderForTies() {
        Integer[] input = {1, 11, -1, -11, -12};

        assertArrayEquals(
                new Integer[]{-1, -11, 1, -12, 11},
                ORDER_BY_POINTS.order_by_points(input)
        );
    }

    @Test
    void sortsPositiveNumbersByDigitSum() {
        Integer[] input = {99, 10, 22, 3, 100};

        assertArrayEquals(
                new Integer[]{10, 100, 3, 22, 99},
                ORDER_BY_POINTS.order_by_points(input)
        );
    }

    @Test
    void preservesInputOrderWhenDigitSumsAreEqual() {
        Integer[] input = {12, 21, 30, 3};

        assertArrayEquals(
                new Integer[]{3, 12, 21, 30},
                ORDER_BY_POINTS.order_by_points(input)
        );
    }

    @Test
    void handlesMixedPositiveAndNegativeNumbers() {
        Integer[] input = {-20, 5, -3, 14, -11, 0};

        assertArrayEquals(
                new Integer[]{-20, -11, -3, 0, 5, 14},
                ORDER_BY_POINTS.order_by_points(input)
        );
    }

    @Test
    void handlesZeroAndSingleDigitBoundaryValues() {
        Integer[] input = {9, 0, 1, 5};

        assertArrayEquals(
                new Integer[]{0, 1, 5, 9},
                ORDER_BY_POINTS.order_by_points(input)
        );
    }

    @Test
    void handlesEmptyArray() {
        assertArrayEquals(new Integer[0], ORDER_BY_POINTS.order_by_points(new Integer[0]));
    }

    @Test
    void handlesRepeatedValues() {
        Integer[] input = {12, 12, 3, 12, 3};

        assertArrayEquals(
                new Integer[]{3, 3, 12, 12, 12},
                ORDER_BY_POINTS.order_by_points(input)
        );
    }

    @Test
    void handlesLargeIntegerValues() {
        Integer[] input = {Integer.MAX_VALUE, 1, 100, Integer.MIN_VALUE};

        assertArrayEquals(
                new Integer[]{Integer.MIN_VALUE, 1, 100, Integer.MAX_VALUE},
                ORDER_BY_POINTS.order_by_points(input)
        );
    }

    @Test
    void nullArrayThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> ORDER_BY_POINTS.order_by_points(null));
    }

    @Test
    void nullElementThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> ORDER_BY_POINTS.order_by_points(new Integer[]{1, null, 2})
        );
    }
}