package humaneval;

import humaneval.correct.ADD_EVEN_AT_ODD;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ADD_EVEN_AT_ODDTest {

    @Test
    void sumsEvenElementsAtOddIndices() {
        assertEquals(2, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{4, 2, 6, 7}));
        assertEquals(12, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{1, 2, 3, 4, 5, 6}));
    }

    @Test
    void ignoresEvenElementsAtEvenIndicesAndOddElementsAtOddIndices() {
        assertEquals(0, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{2, 3, 4, 5}));
        assertEquals(0, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{1, 3, 5, 7}));
    }

    @Test
    void handlesSingleElementAndShortArrays() {
        assertEquals(0, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{8}));
        assertEquals(6, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{1, 6}));
        assertEquals(0, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{1, 3}));
    }

    @Test
    void includesZeroAndNegativeEvenElements() {
        // Index 1 is 0 (even), Index 3 is -4 (even). 0 + (-4) = -4.
        assertEquals(-4, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{5, 0, 7, -4}));
        assertEquals(-6, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{1, -2, 3, -4}));
        assertEquals(2, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{-8, -6, 10, 8}));
    }

    @Test
    void emptyArrayReturnsZero() {
        assertEquals(0, ADD_EVEN_AT_ODD.add_even_at_odd(new int[]{}));
    }

    @Test
    void nullArrayThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> ADD_EVEN_AT_ODD.add_even_at_odd(null));
    }
}