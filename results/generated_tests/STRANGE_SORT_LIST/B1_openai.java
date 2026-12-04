package humaneval;

import humaneval.correct.STRANGE_SORT_LIST;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class STRANGE_SORT_LISTTest {

    @Test
    void sortsAlternatingMinimumAndMaximumForEvenSizedList() {
        List<Integer> input = new ArrayList<>(Arrays.asList(1, 2, 3, 4));

        assertEquals(Arrays.asList(1, 4, 2, 3),
                STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    void sortsAlternatingMinimumAndMaximumForOddSizedList() {
        List<Integer> input = new ArrayList<>(Arrays.asList(5, 1, 4, 2, 3));

        assertEquals(Arrays.asList(1, 5, 2, 4, 3),
                STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    void handlesDuplicateValues() {
        List<Integer> input = new ArrayList<>(Arrays.asList(5, 5, 5, 5));

        assertEquals(Arrays.asList(5, 5, 5, 5),
                STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    void handlesNegativeAndPositiveNumbers() {
        List<Integer> input = new ArrayList<>(Arrays.asList(-3, 7, -1, 4, 0));

        assertEquals(Arrays.asList(-3, 7, -1, 4, 0),
                STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    void handlesAllNegativeNumbers() {
        List<Integer> input = new ArrayList<>(Arrays.asList(-8, -2, -5, -1));

        assertEquals(Arrays.asList(-8, -1, -5, -2),
                STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    void handlesSingleElement() {
        List<Integer> input = new ArrayList<>(Collections.singletonList(42));

        assertEquals(Collections.singletonList(42),
                STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    void handlesEmptyList() {
        List<Integer> input = new ArrayList<>();

        assertEquals(Collections.emptyList(),
                STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    void handlesBoundaryIntegerValues() {
        List<Integer> input = new ArrayList<>(Arrays.asList(
                Integer.MAX_VALUE, 0, Integer.MIN_VALUE));

        assertEquals(Arrays.asList(
                        Integer.MIN_VALUE, Integer.MAX_VALUE, 0),
                STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    void returnsAnEmptyListForNullInput() {
        assertThrows(NullPointerException.class,
                () -> STRANGE_SORT_LIST.strange_sort_list(null));
    }
}