package humaneval;

import humaneval.correct.GET_POSITIVE;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GET_POSITIVETest {

    @Test
    public void testMixedNumbers() {
        List<Integer> input = Arrays.asList(-1, 2, -3, 4, 5, 0);
        List<Integer> expected = Arrays.asList(2, 4, 5);
        List<Integer> actual = GET_POSITIVE.get_positive(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testOnlyPositiveNumbers() {
        List<Integer> input = Arrays.asList(1, 2, 3, 10);
        List<Integer> expected = Arrays.asList(1, 2, 3, 10);
        List<Integer> actual = GET_POSITIVE.get_positive(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testOnlyNegativeNumbers() {
        List<Integer> input = Arrays.asList(-1, -2, -3, -10);
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = GET_POSITIVE.get_positive(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testZeroBoundary() {
        List<Integer> input = Arrays.asList(0, 0, 0);
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = GET_POSITIVE.get_positive(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyList() {
        List<Integer> input = Collections.emptyList();
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = GET_POSITIVE.get_positive(input);
        assertEquals(expected, actual);
    }
}