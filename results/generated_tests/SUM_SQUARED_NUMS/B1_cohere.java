package humaneval;

import humaneval.correct.SUM_SQUARED_NUMS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SUM_SQUARED_NUMSTest {

    @Test
    void testSumSquaredNums() {
        double[] lst1 = {1, 2, 3};
        double[] lst2 = {1, 4, 9};
        double[] lst3 = {1, 3, 5, 7};
        double[] lst4 = {1.4, 4.2, 0};
        double[] lst5 = {-2.4, 1, 1};
        double[] lst6 = {};
        double[] lst7 = null;

        assertEquals(14, SUM_SQUARED_NUMS.sum_squared_nums(lst1));
        assertEquals(98, SUM_SQUARED_NUMS.sum_squared_nums(lst2));
        assertEquals(84, SUM_SQUARED_NUMS.sum_squared_nums(lst3));
        assertEquals(29, SUM_SQUARED_NUMS.sum_squared_nums(lst4));
        assertEquals(6, SUM_SQUARED_NUMS.sum_squared_nums(lst5));
        assertEquals(0, SUM_SQUARED_NUMS.sum_squared_nums(lst6));
        assertThrows(NullPointerException.class, () -> SUM_SQUARED_NUMS.sum_squared_nums(lst7));
    }
}