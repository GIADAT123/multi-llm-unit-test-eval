package humaneval;

import humaneval.correct.UNIQUE;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UNIQUETest {

    @Test
    void returnsSortedUniqueValues() {
        assertEquals(Arrays.asList(1, 2, 3), UNIQUE.unique(Arrays.asList(3, 1, 2, 1, 3)));
    }

    @Test
    void preservesValuesWhenInputIsAlreadyUnique() {
        assertEquals(Arrays.asList(-3, 0, 4), UNIQUE.unique(Arrays.asList(4, -3, 0)));
    }

    @Test
    void handlesNegativeAndBoundaryIntegerValues() {
        assertEquals(
                Arrays.asList(Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE),
                UNIQUE.unique(Arrays.asList(
                        Integer.MAX_VALUE, Integer.MIN_VALUE, -1, 0,
                        Integer.MIN_VALUE, Integer.MAX_VALUE
                ))
        );
    }

    @Test
    void handlesAllRepeatedValues() {
        assertEquals(Collections.singletonList(7), UNIQUE.unique(Arrays.asList(7, 7, 7, 7)));
    }

    @Test
    void handlesEmptyInput() {
        assertEquals(Collections.emptyList(), UNIQUE.unique(Collections.emptyList()));
    }

    @Test
    void handlesNullElementsAsAUniqueValue() {
        assertEquals(Arrays.asList(null, 1), UNIQUE.unique(Arrays.asList(1, null, 1)));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> UNIQUE.unique(null));
    }
}