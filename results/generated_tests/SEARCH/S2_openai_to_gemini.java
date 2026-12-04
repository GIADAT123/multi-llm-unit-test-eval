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
        // According to the specification: "non-empty list of positive integers"
        // For [1, 2, 3, 4], 1 appears 1 time (freq 1 >= 1), so 1 qualifies.
        assertEquals(1, SEARCH.search(new int[]{1, 2, 3, 4}));
        assertEquals(-1, SEARCH.search(new int[]{6, 6, 6, 6, 6}));
    }

    @Test
    void handlesPositiveIntegersOnlyAsPerSpec() {
        // According to the specification, inputs are "positive integers" (strictly > 0).
        // Let's test standard valid positive elements where some don't qualify.
        assertEquals(-1, SEARCH.search(new int[]{5, 6, 7}));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SEARCH.search(null));
    }

    @Test
    void negativeValuesAreOutsideTheSpecificationAndMayThrow() {
        // The implementation throws ArrayIndexOutOfBoundsException for negative numbers because it uses the value as an array index.
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> SEARCH.search(new int[]{-1}));
    }
}