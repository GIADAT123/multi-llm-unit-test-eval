package humaneval;

import humaneval.correct.SUM_SQUARED_NUMS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SUM_SQUARED_NUMSTest {

    @Test
    void sumsSquaresOfIntegerValues() {
        assertEquals(14L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{1, 2, 3}));
        assertEquals(98L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{1, 4, 9}));
        assertEquals(84L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{1, 3, 5, 7}));
    }

    @Test
    void roundsEachValueUpBeforeSquaring() {
        // Examples and requirements:
        // For lst = [1.4, 4.2, 0] -> ceil(1.4)=2, ceil(4.2)=5, ceil(0)=0 -> 2^2 + 5^2 + 0^2 = 4 + 25 + 0 = 29
        assertEquals(29L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{1.4, 4.2, 0}));
        // For lst = [-2.4, 1, 1] -> ceil(-2.4)=-2, ceil(1)=1, ceil(1)=1 -> (-2)^2 + 1^2 + 1^2 = 4 + 1 + 1 = 6
        assertEquals(6L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{-2.4, 1, 1}));
        // For lst = [0.01, -0.01] -> ceil(0.01)=1, ceil(-0.01)=0 -> 1^2 + 0^2 = 1
        assertEquals(1L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{0.01, -0.01}));
    }

    @Test
    void handlesNegativeAndBoundaryValues() {
        // For lst = [-1, -2] -> ceil(-1)=-1, ceil(-2)=-2 -> (-1)^2 + (-2)^2 = 1 + 4 = 5
        assertEquals(5L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{-1, -2}));
        // For lst = [-1.1] -> ceil(-1.1)=-1 -> (-1)^2 = 1
        assertEquals(1L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{-1.1}));
        // Empty array -> 0
        assertEquals(0L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{}));
        // Zero -> 0
        assertEquals(0L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{0}));
    }

    @Test
    void handlesNullInput() {
        assertThrows(NullPointerException.class,
                () -> SUM_SQUARED_NUMS.sum_squared_nums(null));
    }
}