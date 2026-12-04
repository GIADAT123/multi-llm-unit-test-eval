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
        // Index 0 is a multiple of both, so it is squared; index 4 is cubed;
        // index 8 is cubed; index 12 is squared.
        int[] values = {2, 1, 1, 1, 3, 1, 1, 1, -2, 1, 1, 1, -3};
        assertEquals(4 + 1 + 1 + 1 + 27 + 1 + 1 + 1 - 8 + 1 + 1 + 1 + 9,
                SUM_SQUARES.sum_squares(values));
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
        int[] values = {-2, 4, 5, 6, -3};
        assertEquals(4 + 4 + 5 + 6 - 27, SUM_SQUARES.sum_squares(values));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SUM_SQUARES.sum_squares(null));
    }
}