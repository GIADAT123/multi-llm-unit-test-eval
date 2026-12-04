package humaneval;

import humaneval.correct.SUM_SQUARES;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SUM_SQUARESTest {

    @Test
    void sumsValuesWithoutModificationAtUnaffectedIndexes() {
        assertEquals(6, SUM_SQUARES.sum_squares(new int[]{1, 2, 3}));
    }

    @Test
    void returnsZeroForEmptyArray() {
        assertEquals(0, SUM_SQUARES.sum_squares(new int[]{}));
    }

    @Test
    void squaresIndexesMultipleOfThreeAndCubesOtherIndexesMultipleOfFour() {
        // Index 0 is a multiple of both (0 % 3 == 0 takes precedence), so it is squared (2^2 = 4);
        // index 1 is unaffected (+ 1);
        // index 2 is unaffected (+ 1);
        // index 3 is multiple of 3, squared (1^2 = 1);
        // index 4 is multiple of 4 and not 3, cubed (3^3 = 27);
        // index 5 is unaffected (+ 1);
        // index 6 is multiple of 3, squared (1^2 = 1);
        // index 7 is unaffected (+ 1);
        // index 8 is multiple of 3, squared ((-2)^2 = 4);
        // index 9 is multiple of 3, squared (1^2 = 1);
        // index 10 is unaffected (+ 1);
        // index 11 is unaffected (+ 1);
        // index 12 is multiple of 3, squared ((-3)^2 = 9).
        int[] values = {2, 1, 1, 1, 3, 1, 1, 1, -2, 1, 1, 1, -3};
        // Manual calculation based on implementation:
        // i=0 (0%3==0): 2*2 = 4
        // i=1 (else): 1
        // i=2 (else): 1
        // i=3 (3%3==0): 1*1 = 1
        // i=4 (4%3!=0, 4%4==0): 3*3*3 = 27
        // i=5 (else): 1
        // i=6 (6%3==0): 1*1 = 1
        // i=7 (else): 1
        // i=8 (8%3==0): (-2)*(-2) = 4
        // i=9 (9%3==0): 1*1 = 1
        // i=10 (else): 1
        // i=11 (else): 1
        // i=12 (12%3==0): (-3)*(-3) = 9
        // Sum = 4 + 1 + 1 + 1 + 27 + 1 + 1 + 1 + 4 + 1 + 1 + 1 + 9 = 53
        assertEquals(53, SUM_SQUARES.sum_squares(values));
    }

    @Test
    void handlesNegativeNumbers() {
        assertEquals(-126, SUM_SQUARES.sum_squares(new int[]{-1, -5, 2, -1, -5}));
    }

    @Test
    void handlesSingleElementAtIndexZero() {
        assertEquals(25, SUM_SQUARES.sum_squares(new int[]{-5}));
    }

    @Test
    void handlesZerosAtTransformedAndUnchangedIndexes() {
        assertEquals(7, SUM_SQUARES.sum_squares(new int[]{0, 7, 0, 0, 0}));
    }

    @Test
    void handlesNegativeValuesAtSquaredAndCubedIndexes() {
        // i=0: 0%3==0 -> (-2)^2 = 4
        // i=1: else -> 4
        // i=2: else -> 5
        // i=3: 3%3==0 -> 6^2 = 36
        // i=4: 4%3!=0, 4%4==0 -> (-3)^3 = -27
        // Total sum = 4 + 4 + 5 + 36 - 27 = 22
        int[] values = {-2, 4, 5, 6, -3};
        assertEquals(22, SUM_SQUARES.sum_squares(values));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SUM_SQUARES.sum_squares(null));
    }
}