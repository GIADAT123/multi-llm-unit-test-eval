package humaneval;

import humaneval.correct.SUM_SQUARES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SUM_SQUARESTest {

    @Test
    public void testEmptyList() {
        int[] lst = {};
        assertEquals(0, SUM_SQUARES.sum_squares(lst));
    }

    @Test
    public void testExample1() {
        // lst = [1, 2, 3]
        // i = 0: index 0 (multiple of 3) -> 1^2 = 1
        // i = 1: index 1 (not multiple of 3 or 4) -> 2
        // i = 2: index 2 (not multiple of 3 or 4) -> 3
        // Total = 1 + 2 + 3 = 6
        int[] lst = {1, 2, 3};
        assertEquals(6, SUM_SQUARES.sum_squares(lst));
    }

    @Test
    public void testExample2() {
        // lst = [-1, -5, 2, -1, -5]
        // i = 0: index 0 (multiple of 3) -> (-1)^2 = 1
        // i = 1: index 1 (none) -> -5
        // i = 2: index 2 (none) -> 2
        // i = 3: index 3 (multiple of 3) -> (-1)^2 = 1
        // i = 4: index 4 (multiple of 4 and NOT 3) -> (-5)^3 = -125
        // Total = 1 + (-5) + 2 + 1 + (-125) = -126
        int[] lst = {-1, -5, 2, -1, -5};
        assertEquals(-126, SUM_SQUARES.sum_squares(lst));
    }

    @Test
    public void testMultipleOfThreePriorityOverFour() {
        // Index 12 is a multiple of both 3 and 4.
        // The condition `i % 3 == 0` comes first, so it should square, not cube.
        // Let's create an array of size 13 where element at index 12 is 2.
        // index 0: 0 % 3 == 0 -> 2^2 = 4
        // index 12: 12 % 3 == 0 -> 2^2 = 4
        // All other indices (1 to 11) will just add 0 if array elements are 0.
        int[] lst = new int[13];
        lst[0] = 2; // squared -> 4
        lst[12] = 2; // squared because 12 % 3 == 0 takes precedence -> 4
        // Expected sum = 4 + 4 = 8
        assertEquals(8, SUM_SQUARES.sum_squares(lst));
    }

    @Test
    public void testMultipleOfFourAndNotThree() {
        // Index 4 is a multiple of 4 and not 3.
        // lst = [0, 0, 0, 0, 2]
        // i = 0 (multiple of 3) -> 0^2 = 0
        // i = 1 -> 0
        // i = 2 -> 0
        // i = 3 (multiple of 3) -> 0^2 = 0
        // i = 4 (multiple of 4, not 3) -> 2^3 = 8
        // Total = 8
        int[] lst = {0, 0, 0, 0, 2};
        assertEquals(8, SUM_SQUARES.sum_squares(lst));
    }

    @Test
    public void testUnchangedIndices() {
        // Indices 1, 2, 5 are neither multiples of 3 nor 4.
        // lst = [0, 5, 3, 0, 0, 7]
        // i = 0: 0^2 = 0
        // i = 1: 5
        // i = 2: 3
        // i = 3: 0^2 = 0
        // i = 4: 0^3 = 0
        // i = 5: 7
        // Total = 0 + 5 + 3 + 0 + 0 + 7 = 15
        int[] lst = {0, 5, 3, 0, 0, 7};
        assertEquals(15, SUM_SQUARES.sum_squares(lst));
    }
}