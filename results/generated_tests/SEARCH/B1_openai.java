package humaneval;

import humaneval.correct.SEARCH;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SEARCHTest {

    @Test
    void returnsGreatestValueWhoseFrequencyMeetsItsValue() {
        assertEquals(2, SEARCH.search(new int[]{4, 1, 2, 2, 3, 1}));
        assertEquals(3, SEARCH.search(new int[]{1, 2, 2, 3, 3, 3, 4, 4, 4}));
        assertEquals(-1, SEARCH.search(new int[]{5, 5, 4, 4, 4}));
    }

    @Test
    void handlesSingleElementAndSmallValues() {
        assertEquals(1, SEARCH.search(new int[]{1}));
        assertEquals(-1, SEARCH.search(new int[]{2}));
        assertEquals(2, SEARCH.search(new int[]{2, 2}));
    }

    @Test
    void choosesGreatestQualifyingValue() {
        assertEquals(3, SEARCH.search(new int[]{1, 2, 2, 3, 3, 3}));
        assertEquals(2, SEARCH.search(new int[]{2, 2, 3, 3}));
    }

    @Test
    void handlesValuesThatDoNotQualify() {
        assertEquals(-1, SEARCH.search(new int[]{1, 2, 3, 4}));
        assertEquals(-1, SEARCH.search(new int[]{6, 6, 6, 6, 6}));
    }

    @Test
    void handlesZero() {
        assertEquals(1, SEARCH.search(new int[]{0, 1}));
        assertEquals(-1, SEARCH.search(new int[]{0, 0}));
    }

    @Test
    void emptyInputHasNoQualifyingValue() {
        assertEquals(-1, SEARCH.search(new int[]{}));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SEARCH.search(null));
    }

    @Test
    void negativeValuesAreOutsideTheSpecificationAndMayThrow() {
        assertThrows(NegativeArraySizeException.class, () -> SEARCH.search(new int[]{-1}));
    }
}