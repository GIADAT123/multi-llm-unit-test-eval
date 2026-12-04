package humaneval;

import humaneval.correct.SUM_SQUARED_NUMS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SUM_SQUARED_NUMSTest {

    @Test
    public void testExample1() {
        double[] lst = {1.0, 2.0, 3.0};
        long expected = 14L; // 1^2 + 2^2 + 3^2 = 1 + 4 + 9 = 14
        assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
    }

    @Test
    public void testExample2() {
        double[] lst = {1.0, 4.0, 9.0};
        long expected = 98L; // 1^2 + 4^2 + 9^2 = 1 + 16 + 81 = 98
        assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
    }

    @Test
    public void testExample3() {
        double[] lst = {1.0, 3.0, 5.0, 7.0};
        long expected = 84L; // 1^2 + 3^2 + 5^2 + 7^2 = 1 + 9 + 25 + 49 = 84
        assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
    }

    @Test
    public void testExample4() {
        double[] lst = {1.4, 4.2, 0.0};
        // ceil(1.4) = 2 -> 2^2 = 4
        // ceil(4.2) = 5 -> 5^2 = 25
        // ceil(0.0) = 0 -> 0^2 = 0
        // Total = 4 + 25 + 0 = 29
        long expected = 29L;
        assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
    }

    @Test
    public void testExample5() {
        double[] lst = {-2.4, 1.0, 1.0};
        // ceil(-2.4) = -2 -> (-2)^2 = 4
        // ceil(1.0) = 1 -> 1^2 = 1
        // ceil(1.0) = 1 -> 1^2 = 1
        // Total = 4 + 1 + 1 = 6
        long expected = 6L;
        assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
    }

    @Test
    public void testEmptyArray() {
        double[] lst = {};
        long expected = 0L;
        assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
    }

    @Test
    public void testNegativeNumbersAndCeiling() {
        double[] lst = {-1.8, -0.2, 0.5};
        // ceil(-1.8) = -1 -> (-1)^2 = 1
        // ceil(-0.2) = 0.0 -> 0^2 = 0
        // ceil(0.5) = 1.0 -> 1^2 = 1
        // Total = 1 + 0 + 1 = 2
        long expected = 2L;
        assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
    }
}