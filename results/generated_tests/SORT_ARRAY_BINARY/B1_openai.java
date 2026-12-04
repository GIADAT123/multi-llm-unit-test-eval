package humaneval;

import humaneval.correct.SORT_ARRAY_BINARY;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class SORT_ARRAY_BINARYTest {

    @Test
    void sortsByNumberOfSetBitsThenDecimalValue() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 5, 2, 3, 4));

        ArrayList<Integer> result = SORT_ARRAY_BINARY.sort_array_binary(input);

        assertEquals(Arrays.asList(1, 2, 4, 3, 5), result);
        assertSame(input, result);
    }

    @Test
    void sortsZeroAndPositiveValues() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 0, 2, 3, 4));

        assertEquals(Arrays.asList(0, 1, 2, 4, 3),
                SORT_ARRAY_BINARY.sort_array_binary(input));
    }

    @Test
    void sortsValuesWithEqualBitCountsByDecimalValue() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(12, 3, 10, 5, 6, 9));

        assertEquals(Arrays.asList(3, 5, 6, 9, 10, 12),
                SORT_ARRAY_BINARY.sort_array_binary(input));
    }

    @Test
    void handlesDuplicatesAndSingleElementLists() {
        ArrayList<Integer> duplicates = new ArrayList<>(Arrays.asList(3, 1, 3, 0, 1));

        assertEquals(Arrays.asList(0, 1, 1, 3, 3),
                SORT_ARRAY_BINARY.sort_array_binary(duplicates));
        assertEquals(Collections.singletonList(7),
                SORT_ARRAY_BINARY.sort_array_binary(new ArrayList<>(Collections.singletonList(7))));
    }

    @Test
    void handlesEmptyList() {
        ArrayList<Integer> input = new ArrayList<>();

        assertSame(input, SORT_ARRAY_BINARY.sort_array_binary(input));
        assertTrue(input.isEmpty());
    }

    @Test
    void countsSetBitsForBoundaryValues() {
        assertEquals(0, SORT_ARRAY_BINARY.number_ones(0));
        assertEquals(1, SORT_ARRAY_BINARY.number_ones(1));
        assertEquals(1, SORT_ARRAY_BINARY.number_ones(1 << 30));
        assertEquals(31, SORT_ARRAY_BINARY.number_ones(Integer.MAX_VALUE));
    }

    @Test
    void sortsLargeNonNegativeValues() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(
                Integer.MAX_VALUE, 1 << 30, 0, 1, 3
        ));

        assertEquals(Arrays.asList(0, 1, 1 << 30, 3, Integer.MAX_VALUE),
                SORT_ARRAY_BINARY.sort_array_binary(input));
    }

    @Test
    void countsNegativeNumbersByTheirAbsoluteValueForRepresentableValues() {
        assertEquals(1, SORT_ARRAY_BINARY.number_ones(-1));
        assertEquals(2, SORT_ARRAY_BINARY.number_ones(-3));
        assertEquals(3, SORT_ARRAY_BINARY.number_ones(-7));

        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(-2, -3, -4, -5, -6));
        assertEquals(Arrays.asList(-4, -2, -6, -5, -3),
                SORT_ARRAY_BINARY.sort_array_binary(input));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> SORT_ARRAY_BINARY.sort_array_binary(null));
    }
}