package humaneval;

import humaneval.correct.GET_POSITIVE;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GET_POSITIVETest {

    @Test
    void returnsOnlyPositiveNumbers() {
        List<Integer> input = Arrays.asList(-3, 0, 1, -2, 5, 2);
        assertEquals(Arrays.asList(1, 5, 2), GET_POSITIVE.get_positive(input));
    }

    @Test
    void preservesOrderAndDuplicates() {
        List<Integer> input = Arrays.asList(4, -1, 4, 0, 2, 2);
        assertEquals(Arrays.asList(4, 4, 2, 2), GET_POSITIVE.get_positive(input));
    }

    @Test
    void returnsEmptyListWhenInputIsEmpty() {
        assertEquals(Collections.emptyList(),
                GET_POSITIVE.get_positive(Collections.emptyList()));
    }

    @Test
    void returnsEmptyListWhenThereAreNoPositiveNumbers() {
        assertEquals(Collections.emptyList(),
                GET_POSITIVE.get_positive(Arrays.asList(-5, 0, -1)));
    }

    @Test
    void includesPositiveBoundaryValues() {
        assertEquals(Arrays.asList(1, Integer.MAX_VALUE),
                GET_POSITIVE.get_positive(Arrays.asList(0, 1, -1, Integer.MAX_VALUE)));
    }

    @Test
    void returnsAnIndependentResultList() {
        List<Integer> input = Arrays.asList(1, -2, 3);
        List<Integer> result = GET_POSITIVE.get_positive(input);

        assertEquals(Arrays.asList(1, 3), result);
        assertNotSame(input, result);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> GET_POSITIVE.get_positive(null));
    }
}