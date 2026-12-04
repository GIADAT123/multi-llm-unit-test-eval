package humaneval;

import humaneval.correct.MAXIMUM_K;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MAXIMUM_KTest {

    private ArrayList<Integer> list(Integer... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    @Test
    void returnsAllElementsInSortedOrderWhenKIsArrayLength() {
        assertEquals(list(-4, -3, 5),
                MAXIMUM_K.maximum_k(list(-3, -4, 5), 3));
    }

    @Test
    void returnsLargestKElementsInSortedOrder() {
        assertEquals(list(4, 4),
                MAXIMUM_K.maximum_k(list(4, -4, 4), 2));
        assertEquals(list(1, 2, 2),
                MAXIMUM_K.maximum_k(list(-3, 2, 1, 2, -1, -2, 1), 3));
    }

    @Test
    void handlesKEqualToOne() {
        assertEquals(list(2),
                MAXIMUM_K.maximum_k(list(-3, 2, 1, 2, -1, -2, 1), 1));
    }

    @Test
    void handlesKEqualToZero() {
        assertEquals(list(),
                MAXIMUM_K.maximum_k(list(3, -1, 2), 0));
    }

    @Test
    void handlesSingleElementArray() {
        assertEquals(list(-7), MAXIMUM_K.maximum_k(list(-7), 1));
        assertEquals(list(), MAXIMUM_K.maximum_k(list(8), 0));
    }

    @Test
    void handlesNegativeNumbersAndDuplicates() {
        assertEquals(list(-5, -5, -2),
                MAXIMUM_K.maximum_k(list(-5, -2, -5, -9), 3));
    }

    @Test
    void handlesAlreadySortedAndReverseSortedInputs() {
        assertEquals(list(2, 4, 6),
                MAXIMUM_K.maximum_k(list(1, 2, 4, 6), 3));
        assertEquals(list(2, 4, 6),
                MAXIMUM_K.maximum_k(list(6, 4, 2, 1), 3));
    }

    @Test
    void handlesValuesAtDocumentedLimits() {
        assertEquals(list(-1000, 1000),
                MAXIMUM_K.maximum_k(list(1000, -1000), 2));
        assertEquals(list(999, 1000),
                MAXIMUM_K.maximum_k(list(-1000, 999, 1000), 2));
    }

    @Test
    void doesNotReturnMoreThanKElements() {
        ArrayList<Integer> result = MAXIMUM_K.maximum_k(list(7, 1, 5, 3), 2);

        assertEquals(2, result.size());
        assertEquals(list(5, 7), result);
    }

    @Test
    void emptyInputWithZeroKReturnsEmptyList() {
        assertEquals(list(), MAXIMUM_K.maximum_k(new ArrayList<>(), 0));
    }

    @Test
    void nullInputIsOutsideTheSpecifiedInputDomain() {
        // The specification only defines non-null arrays with length from 1 to 1000.
        assertThrows(NullPointerException.class,
                () -> MAXIMUM_K.maximum_k(null, 0));
    }
}