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
        assertEquals(29L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{1.4, 4.2, 0}));
        assertEquals(6L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{-2.4, 1, 1}));
        assertEquals(4L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{0.01, -0.01}));
    }

    @Test
    void handlesNegativeAndBoundaryValues() {
        assertEquals(0L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{-1, -2}));
        assertEquals(1L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{-1.1}));
        assertEquals(0L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{}));
        assertEquals(0L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{0}));
    }

    @Test
    void handlesNullInput() {
        assertThrows(NullPointerException.class,
                () -> SUM_SQUARED_NUMS.sum_squared_nums(null));
    }
}