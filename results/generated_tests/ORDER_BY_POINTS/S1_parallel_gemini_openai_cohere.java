package humaneval;

import humaneval.correct.ORDER_BY_POINTS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class ORDER_BY_POINTSTest {
    @Test
        void test_openai_0() {
            Integer[] input = {1, 11, -1, -11, -12};
    
            assertArrayEquals(
                    new Integer[]{-1, -11, 1, -12, 11},
                    ORDER_BY_POINTS.order_by_points(input)
            );
        }

    @Test
        void test_openai_1() {
            Integer[] input = {99, 10, 22, 3, 100};
    
            assertArrayEquals(
                    new Integer[]{10, 100, 3, 22, 99},
                    ORDER_BY_POINTS.order_by_points(input)
            );
        }

    @Test
        void test_openai_4() {
            Integer[] input = {9, 0, 1, 5};
    
            assertArrayEquals(
                    new Integer[]{0, 1, 5, 9},
                    ORDER_BY_POINTS.order_by_points(input)
            );
        }

    @Test
        void test_openai_5() {
            assertArrayEquals(new Integer[0], ORDER_BY_POINTS.order_by_points(new Integer[0]));
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class, () -> ORDER_BY_POINTS.order_by_points(null));
        }

    @Test
        void test_openai_9() {
            assertThrows(
                    NullPointerException.class,
                    () -> ORDER_BY_POINTS.order_by_points(new Integer[]{1, null, 2})
            );
        }

    @Test
        public void test_cohere_0() {
            Integer[] nums = {1, 11, -1, -11, -12};
            Integer[] expected = {-1, -11, 1, -12, 11};
            Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_3() {
            Integer[] nums = {};
            Integer[] expected = {};
            Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
            assertArrayEquals(expected, actual);
        }

    @Test
        public void test_cohere_5() {
            Integer[] nums = {1};
            Integer[] expected = {1};
            Integer[] actual = ORDER_BY_POINTS.order_by_points(nums);
            assertArrayEquals(expected, actual);
        }
}
