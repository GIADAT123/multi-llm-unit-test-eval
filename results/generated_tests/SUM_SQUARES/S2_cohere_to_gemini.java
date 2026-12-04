package humaneval;

import humaneval.correct.SUM_SQUARES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SUM_SQUARESTest {

    @Test
    void testSumSquares() {
        // Normal case provided in example: [1, 2, 3]
        // i=0: 0 % 3 == 0 -> 1^2 = 1
        // i=1: not %3, not %4 -> 2
        // i=2: not %3, not %4 -> 3
        // Total = 1 + 2 + 3 = 6
        int[] lst1 = {1, 2, 3};
        assertEquals(6, SUM_SQUARES.sum_squares(lst1));

        // Boundary value: empty list
        int[] lst2 = {};
        assertEquals(0, SUM_SQUARES.sum_squares(lst2));

        // Edge case: list with only multiples of 3
        // i=0 (idx 0): 3^2 = 9
        // i=3 (idx 3): 3 % 3 == 0 -> 6^2 = 36
        // i=6 (idx 6): 6 % 3 == 0 -> 9^2 = 81
        // i=1, 2, 4, 5: regular elements
        int[] lst3 = {3, 6, 9};
        // i=0 (idx 0, mult of 3): 3 * 3 = 9
        // i=1 (idx 1, not 3 or 4): 6
        // i=2 (idx 2, not 3 or 4): 9
        // Total = 9 + 6 + 9 = 24
        assertEquals(24, SUM_SQUARES.sum_squares(lst3));

        // Edge case: list with indices up to 4 checking multiple of 4 precedence
        // i=0: 0 % 3 == 0 -> 4^2 = 16
        // i=1: 8
        // i=2: 12
        // i=3: 16
        // Let's test a larger array to hit index 4 (which is a multiple of 4 and not 3)
        // i=0: 3^2 = 9
        // i=1: 1
        // i=2: 1
        // i=3: 1
        // i=4: 4 % 3 != 0, but 4 % 4 == 0 -> 1^3 = 1
        int[] lst4 = {3, 1, 1, 1, 1};
        // i=0: 3*3 = 9
        // i=1: 1
        // i=2: 1
        // i=3: 1
        // i=4: 1^3 = 1
        // Total = 9 + 1 + 1 + 1 + 1 = 13
        assertEquals(13, SUM_SQUARES.sum_squares(lst4));

        // Example from prompt: [-1, -5, 2, -1, -5]
        // i=0: 0 % 3 == 0 -> (-1)^2 = 1
        // i=1: not multiple of 3 or 4 -> -5
        // i=2: not multiple of 3 or 4 -> 2
        // i=3: 3 % 3 == 0 -> (-1)^2 = 1
        // i=4: 4 % 3 != 0, 4 % 4 == 0 -> (-5)^3 = -125
        // Total = 1 + (-5) + 2 + 1 + (-125) = -126
        int[] lst5 = {-1, -5, 2, -1, -5};
        assertEquals(-126, SUM_SQUARES.sum_squares(lst5));

        // Mixed case with indices covering multiple of 4 and not 3 (e.g. index 4)
        // i=0: 0 % 3 == 0 -> 1^2 = 1
        // i=1: 1
        // i=2: 1
        // i=3: 3 % 3 == 0 -> 1^2 = 1
        // i=4: 4 % 3 != 0, 4 % 4 == 0 -> 2^3 = 8
        int[] lst6 = {1, 1, 1, 1, 2};
        // i=0: 1
        // i=1: 1
        // i=2: 1
        // i=3: 1
        // i=4: 8
        // Total = 1 + 1 + 1 + 1 + 8 = 12
        assertEquals(12, SUM_SQUARES.sum_squares(lst6));
    }
}