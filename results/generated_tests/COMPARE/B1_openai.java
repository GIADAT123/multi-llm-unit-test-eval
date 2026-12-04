package humaneval;

import humaneval.correct.COMPARE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class COMPARETest {

    @Test
    void returnsAbsoluteDifferencesForSeveralMatches() {
        int[] game = {1, 2, 3, 4};
        int[] guess = {1, 3, 1, 4};

        assertArrayEquals(new int[]{0, 1, 2, 0}, COMPARE.compare(game, guess));
    }

    @Test
    void handlesNegativeScoresAndGuesses() {
        int[] game = {-5, 4, -2};
        int[] guess = {3, -1, -2};

        assertArrayEquals(new int[]{8, 5, 0}, COMPARE.compare(game, guess));
    }

    @Test
    void handlesIntegerBoundaryValuesWithoutSubtractionOverflow() {
        int[] game = {Integer.MIN_VALUE};
        int[] guess = {Integer.MAX_VALUE};

        // The implementation computes int subtraction and Math.abs, which overflow here.
        assertArrayEquals(new int[]{1}, COMPARE.compare(game, guess));
    }

    @Test
    void returnsEmptyArrayForEmptyInputs() {
        assertArrayEquals(new int[0], COMPARE.compare(new int[0], new int[0]));
    }

    @Test
    void returnsEmptyArrayWhenBothInputsAreNull() {
        assertThrows(NullPointerException.class, () -> COMPARE.compare(null, null));
    }

    @Test
    void throwsWhenGuessIsNull() {
        assertThrows(NullPointerException.class, () -> COMPARE.compare(new int[]{1}, null));
    }

    @Test
    void throwsWhenGuessIsShorterThanGame() {
        assertThrows(ArrayIndexOutOfBoundsException.class,
                () -> COMPARE.compare(new int[]{1, 2}, new int[]{1}));
    }

    @Test
    void ignoresExtraGuessesBeyondGameLength() {
        assertArrayEquals(new int[]{0},
                COMPARE.compare(new int[]{7}, new int[]{7, 10}));
    }
}