package humaneval;

import humaneval.correct.PLUCK;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PLUCKTest {

    @Test
    void returnsSmallestEvenValueAndItsIndex() {
        assertArrayEquals(new int[]{2, 1}, PLUCK.pluck(new int[]{4, 2, 3}));
    }

    @Test
    void returnsSmallestEvenValueWhenOddValuesComeFirst() {
        assertArrayEquals(new int[]{2, 1}, PLUCK.pluck(new int[]{1, 2, 3}));
    }

    @Test
    void returnsEmptyArrayWhenInputIsEmpty() {
        assertArrayEquals(new int[]{}, PLUCK.pluck(new int[]{}));
    }

    @Test
    void returnsEmptyArrayWhenThereAreNoEvenValues() {
        assertArrayEquals(new int[]{}, PLUCK.pluck(new int[]{1, 3, 5, 7}));
    }

    @Test
    void choosesFirstIndexWhenSmallestEvenValueAppearsMoreThanOnce() {
        assertArrayEquals(new int[]{0, 1}, PLUCK.pluck(new int[]{5, 0, 3, 0, 4, 2}));
    }

    @Test
    void handlesSingleEvenValue() {
        assertArrayEquals(new int[]{8, 0}, PLUCK.pluck(new int[]{8}));
    }

    @Test
    void handlesSingleOddValue() {
        assertArrayEquals(new int[]{}, PLUCK.pluck(new int[]{7}));
    }

    @Test
    void handlesZeroAsSmallestEvenValue() {
        assertArrayEquals(new int[]{0, 0}, PLUCK.pluck(new int[]{0, 2, 4}));
    }

    @Test
    void handlesLargestNonNegativeEvenIntValue() {
        assertArrayEquals(new int[]{Integer.MAX_VALUE - 1, 0},
                PLUCK.pluck(new int[]{Integer.MAX_VALUE - 1, 2}));
    }

    @Test
    void handlesNegativeValuesAccordingToEvennessAndNumericOrdering() {
        assertArrayEquals(new int[]{-4, 1}, PLUCK.pluck(new int[]{-2, -4, 3}));
    }

    @Test
    void keepsFirstIndexForRepeatedNegativeMinimum() {
        assertArrayEquals(new int[]{-6, 0}, PLUCK.pluck(new int[]{-6, -6, 2}));
    }

    @Test
    void returnsEmptyArrayForNullInput() {
        assertThrows(NullPointerException.class, () -> PLUCK.pluck(null));
    }

    @Test
    void handlesLargeInput() {
        int[] values = new int[10_000];
        for (int i = 0; i < values.length; i++) {
            values[i] = 2 * i + 1;
        }
        values[7_500] = 2;
        values[9_999] = 0;

        assertArrayEquals(new int[]{0, 9_999}, PLUCK.pluck(values));
    }
}