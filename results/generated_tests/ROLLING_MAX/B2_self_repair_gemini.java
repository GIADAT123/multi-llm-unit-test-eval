package humaneval;

import humaneval.correct.ROLLING_MAX;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ROLLING_MAXTest {

    @Test
    public void testEmptyList() {
        List<Integer> input = Collections.emptyList();
        List<Integer> result = ROLLING_MAX.rolling_max(input);
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testSingleElementList() {
        List<Integer> input = Collections.singletonList(5);
        List<Integer> expected = Collections.singletonList(5);
        List<Integer> result = ROLLING_MAX.rolling_max(input);
        assertEquals(expected, result);
    }

    @Test
    public void testNormalCaseAscending() {
        List<Integer> input = Arrays.asList(1, 2, 3, 4);
        List<Integer> expected = Arrays.asList(1, 2, 3, 4);
        List<Integer> result = ROLLING_MAX.rolling_max(input);
        assertEquals(expected, result);
    }

    @Test
    public void testNormalCaseDescending() {
        List<Integer> input = Arrays.asList(4, 3, 2, 1);
        List<Integer> expected = Arrays.asList(4, 4, 4, 4);
        List<Integer> result = ROLLING_MAX.rolling_max(input);
        assertEquals(expected, result);
    }

    @Test
    public void testMixedCaseWithDuplicates() {
        List<Integer> input = Arrays.asList(1, 3, 2, 3, 5, 4);
        List<Integer> expected = Arrays.asList(1, 3, 3, 3, 5, 5);
        List<Integer> result = ROLLING_MAX.rolling_max(input);
        assertEquals(expected, result);
    }

    @Test
    public void testNegativeNumbers() {
        List<Integer> input = Arrays.asList(-5, -2, -10, -1);
        List<Integer> expected = Arrays.asList(-5, -2, -2, -1);
        List<Integer> result = ROLLING_MAX.rolling_max(input);
        assertEquals(expected, result);
    }

    @Test
    public void testMixedPositiveAndNegativeNumbers() {
        List<Integer> input = Arrays.asList(-3, 5, -1, 2, 0);
        List<Integer> expected = Arrays.asList(-3, 5, 5, 5, 5);
        List<Integer> result = ROLLING_MAX.rolling_max(input);
        assertEquals(expected, result);
    }
}