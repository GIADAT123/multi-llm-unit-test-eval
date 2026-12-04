package humaneval;

import humaneval.correct.REMOVE_DUPLICATES;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class REMOVE_DUPLICATESTest {

    @Test
    public void testEmptyList() {
        List<Integer> input = Collections.emptyList();
        List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testNoDuplicates() {
        List<Integer> input = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> expected = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
        assertEquals(expected, result);
    }

    @Test
    public void testAllDuplicates() {
        List<Integer> input = Arrays.asList(1, 1, 2, 2, 3, 3);
        List<Integer> expected = Collections.emptyList();
        List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
        assertEquals(expected, result);
    }

    @Test
    public void testMixedDuplicatesPreserveOrder() {
        List<Integer> input = Arrays.asList(1, 2, 3, 2, 4, 1, 5);
        // Frequency check: 
        // 1 appears twice -> removed
        // 2 appears twice -> removed
        // 3 appears once -> kept
        // 4 appears once -> kept
        // 5 appears once -> kept
        List<Integer> expected = Arrays.asList(3, 4, 5);
        List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
        assertEquals(expected, result);
    }

    @Test
    public void testNegativeNumbersAndZero() {
        List<Integer> input = Arrays.asList(-1, -2, -1, 0, 0, 5);
        // Frequency check:
        // -1 appears twice -> removed
        // -2 appears once -> kept
        // 0 appears twice -> removed
        // 5 appears once -> kept
        List<Integer> expected = Arrays.asList(-2, 5);
        List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
        assertEquals(expected, result);
    }

    @Test
    public void testSingleElement() {
        List<Integer> input = Collections.singletonList(42);
        List<Integer> expected = Collections.singletonList(42);
        List<Integer> result = REMOVE_DUPLICATES.remove_duplicates(input);
        assertEquals(expected, result);
    }
}