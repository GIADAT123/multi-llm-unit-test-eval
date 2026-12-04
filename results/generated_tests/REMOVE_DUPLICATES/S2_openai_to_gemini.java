package humaneval;

import humaneval.correct.REMOVE_DUPLICATES;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class REMOVE_DUPLICATESTest {

    @Test
    void keepsValuesThatOccurExactlyOnceInOriginalOrder() {
        List<Integer> input = Arrays.asList(4, 2, 4, 7, 2, 9);

        assertEquals(Arrays.asList(7, 9), REMOVE_DUPLICATES.remove_duplicates(input));
    }

    @Test
    void returnsAllValuesWhenThereAreNoDuplicates() {
        List<Integer> input = Arrays.asList(3, -1, 0, 8);

        assertEquals(input, REMOVE_DUPLICATES.remove_duplicates(input));
    }

    @Test
    void removesEveryOccurrenceOfRepeatedValues() {
        List<Integer> input = Arrays.asList(5, 5, 5, -2, -2, 6);

        assertEquals(Collections.singletonList(6), REMOVE_DUPLICATES.remove_duplicates(input));
    }

    @Test
    void handlesEmptyList() {
        assertTrue(REMOVE_DUPLICATES.remove_duplicates(Collections.emptyList()).isEmpty());
    }

    @Test
    void handlesSingleElementList() {
        assertEquals(Collections.singletonList(-7),
                REMOVE_DUPLICATES.remove_duplicates(Collections.singletonList(-7)));
    }

    @Test
    void handlesNullElementsAsValues() {
        List<Integer> input = Arrays.asList(null, 1, null, 2);

        assertEquals(Arrays.asList(1, 2), REMOVE_DUPLICATES.remove_duplicates(input));
    }

    @Test
    void handlesNegativeNumbersAndIntegerBoundaries() {
        List<Integer> input = Arrays.asList(
                Integer.MIN_VALUE, -1, Integer.MAX_VALUE, Integer.MIN_VALUE, 0
        );

        assertEquals(Arrays.asList(-1, Integer.MAX_VALUE, 0),
                REMOVE_DUPLICATES.remove_duplicates(input));
    }

    @Test
    void doesNotModifyInputList() {
        List<Integer> input = Arrays.asList(1, 2, 1);
        List<Integer> original = Arrays.asList(1, 2, 1);

        REMOVE_DUPLICATES.remove_duplicates(input);

        assertEquals(original, input);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> REMOVE_DUPLICATES.remove_duplicates(null));
    }
}