package humaneval;

import humaneval.correct.SORT_EVEN;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SORT_EVENTest {

    @Test
    void sortsValuesAtEvenIndicesAndPreservesOddIndices() {
        assertArrayEquals(
                new int[]{1, 9, 2, 8, 3, 7},
                SORT_EVEN.sort_even(new int[]{3, 9, 1, 8, 2, 7})
        );
    }

    @Test
    void handlesOddLengthInput() {
        assertArrayEquals(
                new int[]{-5, 10, 0, 20, 4},
                SORT_EVEN.sort_even(new int[]{4, 10, -5, 20, 0})
        );
    }

    @Test
    void handlesSingleElement() {
        assertArrayEquals(new int[]{42}, SORT_EVEN.sort_even(new int[]{42}));
    }

    @Test
    void handlesTwoElements() {
        assertArrayEquals(new int[]{-3, 8}, SORT_EVEN.sort_even(new int[]{-3, 8}));
    }

    @Test
    void handlesEmptyInput() {
        assertArrayEquals(new int[0], SORT_EVEN.sort_even(new int[0]));
    }

    @Test
    void handlesNegativeAndBoundaryValues() {
        assertArrayEquals(
                new int[]{Integer.MIN_VALUE, 11, -1, 22, Integer.MAX_VALUE},
                SORT_EVEN.sort_even(new int[]{
                        Integer.MAX_VALUE, 11, Integer.MIN_VALUE, 22, -1
                })
        );
    }

    @Test
    void doesNotModifyInputArray() {
        int[] input = {5, 6, 1, 7, 3};
        int[] original = input.clone();

        SORT_EVEN.sort_even(input);

        assertArrayEquals(original, input);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SORT_EVEN.sort_even(null));
    }
}