package humaneval;

import humaneval.correct.SORT_THIRD;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SORT_THIRDTest {

    @Test
    void sortsOnlyElementsAtIndicesThatAreMultiplesOfThree() {
        List<Integer> input = Arrays.asList(9, 8, 7, 3, 6, 5, 1, 4, 2);

        assertEquals(
                Arrays.asList(1, 8, 7, 3, 6, 5, 9, 4, 2),
                SORT_THIRD.sort_third(input)
        );
    }

    @Test
    void handlesUnsortedSelectedElementsAndNegativeNumbers() {
        List<Integer> input = Arrays.asList(5, -1, 10, -3, 2, 0, 4, 7, -8);

        assertEquals(
                Arrays.asList(-3, -1, 10, 4, 2, 0, 5, 7, -8),
                SORT_THIRD.sort_third(input)
        );
    }

    @Test
    void preservesElementsNotAtMultiplesOfThree() {
        List<Integer> input = Arrays.asList(4, 99, -7, 1, 99, -7, 3);

        assertEquals(
                Arrays.asList(1, 99, -7, 3, 99, -7, 4),
                SORT_THIRD.sort_third(input)
        );
    }

    @Test
    void handlesEmptyList() {
        assertEquals(Collections.emptyList(), SORT_THIRD.sort_third(Collections.emptyList()));
    }

    @Test
    void handlesSingleElement() {
        assertEquals(Collections.singletonList(-5),
                SORT_THIRD.sort_third(Collections.singletonList(-5)));
    }

    @Test
    void handlesListsWithNoMoreThanOneSelectedElement() {
        assertEquals(Arrays.asList(2, 1),
                SORT_THIRD.sort_third(Arrays.asList(2, 1)));
        assertEquals(Arrays.asList(3, 2, 1),
                SORT_THIRD.sort_third(Arrays.asList(3, 2, 1)));
    }

    @Test
    void handlesLengthsAroundMultiplesOfThree() {
        assertEquals(Arrays.asList(1, 20, 30, 4),
                SORT_THIRD.sort_third(Arrays.asList(4, 20, 30, 1)));
        assertEquals(Arrays.asList(1, 20, 30, 4, 50),
                SORT_THIRD.sort_third(Arrays.asList(4, 20, 30, 1, 50)));
        assertEquals(Arrays.asList(1, 20, 30, 4, 50, 60),
                SORT_THIRD.sort_third(Arrays.asList(4, 20, 30, 1, 50, 60)));
    }

    @Test
    void doesNotModifyInputList() {
        List<Integer> input = Arrays.asList(9, 8, 7, 3, 6, 5);
        List<Integer> original = Arrays.asList(9, 8, 7, 3, 6, 5);

        SORT_THIRD.sort_third(input);

        assertEquals(original, input);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SORT_THIRD.sort_third(null));
    }
}