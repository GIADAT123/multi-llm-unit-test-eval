package humaneval;

import humaneval.correct.INCR_LIST;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class INCR_LISTTest {

    @Test
    void incrementsExampleLists() {
        assertEquals(
                Arrays.asList(2, 3, 4),
                INCR_LIST.incr_list(Arrays.asList(1, 2, 3))
        );
        assertEquals(
                Arrays.asList(6, 4, 6, 3, 4, 4, 10, 1, 124),
                INCR_LIST.incr_list(Arrays.asList(5, 3, 5, 2, 3, 3, 9, 0, 123))
        );
    }

    @Test
    void incrementsNegativeAndBoundaryValues() {
        assertEquals(
                Arrays.asList(-4, -1, 0, 1),
                INCR_LIST.incr_list(Arrays.asList(-5, -2, -1, 0))
        );
        assertEquals(
                Collections.singletonList(Integer.MIN_VALUE + 1),
                INCR_LIST.incr_list(Collections.singletonList(Integer.MIN_VALUE))
        );
        assertEquals(
                Collections.singletonList(Integer.MIN_VALUE),
                INCR_LIST.incr_list(Collections.singletonList(Integer.MAX_VALUE))
        );
    }

    @Test
    void handlesEmptyList() {
        List<Integer> result = INCR_LIST.incr_list(Collections.emptyList());

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void preservesOrderAndDuplicates() {
        assertEquals(
                Arrays.asList(8, 3, 8, 3),
                INCR_LIST.incr_list(Arrays.asList(7, 2, 7, 2))
        );
    }

    @Test
    void doesNotModifyInputList() {
        List<Integer> input = Arrays.asList(1, -1, 1);
        List<Integer> original = Arrays.asList(1, -1, 1);

        INCR_LIST.incr_list(input);

        assertEquals(original, input);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> INCR_LIST.incr_list(null));
    }
}