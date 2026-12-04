package humaneval;

import humaneval.correct.FILTER_INTEGERS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FILTER_INTEGERSTest {

    @Test
    void filtersIntegersAndPreservesTheirOrder() {
        List<Object> values = Arrays.asList(
                "text", 1, 2.5, 0, true, -3, 'x', 7
        );

        assertEquals(
                Arrays.asList(1, 0, -3, 7),
                FILTER_INTEGERS.filter_integers(values)
        );
    }

    @Test
    void returnsEmptyListWhenInputIsEmpty() {
        assertEquals(
                Collections.emptyList(),
                FILTER_INTEGERS.filter_integers(Collections.emptyList())
        );
    }

    @Test
    void returnsEmptyListWhenInputContainsNoIntegers() {
        List<Object> values = Arrays.asList("1", 1.0, true, '1', null);

        assertEquals(
                Collections.emptyList(),
                FILTER_INTEGERS.filter_integers(values)
        );
    }

    @Test
    void includesIntegerBoundaryValues() {
        List<Object> values = Arrays.<Object>asList(
                Integer.MIN_VALUE, Integer.MAX_VALUE
        );

        assertEquals(
                Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE),
                FILTER_INTEGERS.filter_integers(values)
        );
    }

    @Test
    void acceptsNegativeIntegersAndZero() {
        List<Object> values = Arrays.<Object>asList(-1, 0, -100);

        assertEquals(
                Arrays.asList(-1, 0, -100),
                FILTER_INTEGERS.filter_integers(values)
        );
    }

    @Test
    void doesNotIncludeOtherNumberTypes() {
        List<Object> values = Arrays.<Object>asList(
                1L, 2.0f, 3.0d, (short) 4, (byte) 5, 6
        );

        assertEquals(
                Collections.singletonList(6),
                FILTER_INTEGERS.filter_integers(values)
        );
    }

    @Test
    void returnsAnIndependentResultList() {
        List<Object> values = new ArrayList<Object>(Arrays.<Object>asList(1, "skip", 2));

        List<Integer> result = FILTER_INTEGERS.filter_integers(values);
        values.add(3);

        assertEquals(Arrays.asList(1, 2), result);
        assertNotSame(values, result);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> FILTER_INTEGERS.filter_integers(null)
        );
    }
}