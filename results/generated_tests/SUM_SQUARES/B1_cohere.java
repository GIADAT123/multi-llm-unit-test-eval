package humaneval;

import humaneval.correct.SUM_SQUARES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SUM_SQUARESTest {

    @Test
    void testSumSquares() {
        // Normal case
        int[] lst1 = {1, 2, 3};
        int expected1 = 6;
        int actual1 = SUM_SQUARES.sum_squares(lst1);
        assertEquals(expected1, actual1);

        // Boundary value: empty list
        int[] lst2 = {};
        int expected2 = 0;
        int actual2 = SUM_SQUARES.sum_squares(lst2);
        assertEquals(expected2, actual2);

        // Edge case: list with only multiples of 3
        int[] lst3 = {3, 6, 9};
        int expected3 = 162;
        int actual3 = SUM_SQUARES.sum_squares(lst3);
        assertEquals(expected3, actual3);

        // Edge case: list with only multiples of 4
        int[] lst4 = {4, 8, 12, 16};
        int expected4 = 1024;
        int actual4 = SUM_SQUARES.sum_squares(lst4);
        assertEquals(expected4, actual4);

        // Negative numbers
        int[] lst5 = {-1, -2, -3};
        int expected5 = 12;
        int actual5 = SUM_SQUARES.sum_squares(lst5);
        assertEquals(expected5, actual5);

        // Mixed case: list with multiples of 3 and 4, and other numbers
        int[] lst6 = {-1, 2, 3, 4, 5, 6, 7, 8, 9};
        int expected6 = 266;
        int actual6 = SUM_SQUARES.sum_squares(lst6);
        assertEquals(expected6, actual6);
    }
}