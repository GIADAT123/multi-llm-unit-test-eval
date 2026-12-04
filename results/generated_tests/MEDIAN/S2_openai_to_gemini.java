package humaneval;

import humaneval.correct.MEDIAN;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MEDIANTest {

    @Test
    void returnsMiddleElementForOddLengthArray() {
        assertEquals(3.0, MEDIAN.median(new int[]{3, 1, 2, 4, 5}));
    }

    @Test
    void returnsAverageOfMiddleElementsForEvenLengthArray() {
        // [-10, 4, 6, 10, 20, 1000] sorted
        // middle elements are 6 and 10, average is 8.0
        assertEquals(8.0, MEDIAN.median(new int[]{-10, 4, 6, 1000, 10, 20}));
    }

    @Test
    void handlesSingleElementArray() {
        assertEquals(7.0, MEDIAN.median(new int[]{7}));
    }

    @Test
    void handlesTwoElementArray() {
        assertEquals(2.5, MEDIAN.median(new int[]{5, 0}));
    }

    @Test
    void handlesNegativeNumbers() {
        // [-9, -5, -1] sorted -> middle is -5
        assertEquals(-5.0, MEDIAN.median(new int[]{-9, -1, -5}));
        // [-8, -6, -2, 0] sorted -> middle elements are -6 and -2, average is -4.0
        assertEquals(-4.0, MEDIAN.median(new int[]{-8, -2, -6, 0}));
    }

    @Test
    void handlesDuplicateValues() {
        assertEquals(4.0, MEDIAN.median(new int[]{4, 4, 4, 4, 4}));
        assertEquals(2.0, MEDIAN.median(new int[]{1, 2, 2, 3}));
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertEquals(-0.5, MEDIAN.median(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
    }

    @Test
    void emptyArrayThrowsIndexOutOfBoundsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> MEDIAN.median(new int[]{}));
    }

    @Test
    void nullArrayThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> MEDIAN.median(null));
    }
}