package humaneval;

import humaneval.correct.INTERSPERSE;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class INTERSPERSETest {

    @Test
    public void testEmptyList() {
        List<Integer> input = Collections.emptyList();
        List<Integer> result = INTERSPERSE.intersperse(input, 4);
        assertNotNull(result, "Result should not be null for an empty input list.");
        assertTrue(result.isEmpty(), "Result should be empty for an empty input list.");
    }

    @Test
    public void testSingleElementList() {
        List<Integer> input = Collections.singletonList(5);
        List<Integer> expected = Collections.singletonList(5);
        List<Integer> result = INTERSPERSE.intersperse(input, 4);
        assertEquals(expected, result, "Result should contain only the single element without any delimiter.");
    }

    @Test
    public void testMultipleElements() {
        List<Integer> input = Arrays.asList(1, 2, 3);
        List<Integer> expected = Arrays.asList(1, 4, 2, 4, 3);
        List<Integer> result = INTERSPERSE.intersperse(input, 4);
        assertEquals(expected, result, "Delimiters should be inserted between each pair of elements.");
    }

    @Test
    public void testNegativeNumbersAndDelimiter() {
        List<Integer> input = Arrays.asList(-1, -2, -3);
        List<Integer> expected = Arrays.asList(-1, 0, -2, 0, -3);
        List<Integer> result = INTERSPERSE.intersperse(input, 0);
        assertEquals(expected, result, "Should handle negative numbers and zero delimiter correctly.");
    }

    @Test
    public void testTwoElements() {
        List<Integer> input = Arrays.asList(10, 20);
        List<Integer> expected = Arrays.asList(10, 99, 20);
        List<Integer> result = INTERSPERSE.intersperse(input, 99);
        assertEquals(expected, result, "Should correctly intersperse a two-element list.");
    }
}