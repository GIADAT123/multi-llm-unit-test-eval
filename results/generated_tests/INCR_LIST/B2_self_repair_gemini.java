package humaneval;

import humaneval.correct.INCR_LIST;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class INCR_LISTTest {

    @Test
    public void testIncrListNormal() {
        List<Integer> input = Arrays.asList(1, 2, 3);
        List<Integer> expected = Arrays.asList(2, 3, 4);
        List<Integer> actual = INCR_LIST.incr_list(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testIncrListDocExample() {
        List<Integer> input = Arrays.asList(5, 3, 5, 2, 3, 3, 9, 0, 123);
        List<Integer> expected = Arrays.asList(6, 4, 6, 3, 4, 4, 10, 1, 124);
        List<Integer> actual = INCR_LIST.incr_list(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testIncrListEmpty() {
        List<Integer> input = Collections.emptyList();
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = INCR_LIST.incr_list(input);
        assertEquals(expected, actual);
        assertTrue(actual.isEmpty());
    }

    @Test
    public void testIncrListNegativeNumbers() {
        List<Integer> input = Arrays.asList(-5, -1, 0, 1, 5);
        List<Integer> expected = Arrays.asList(-4, 0, 1, 2, 6);
        List<Integer> actual = INCR_LIST.incr_list(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testIncrListSingleElement() {
        List<Integer> input = Collections.singletonList(41);
        List<Integer> expected = Collections.singletonList(42);
        List<Integer> actual = INCR_LIST.incr_list(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testIncrListBoundaryValues() {
        List<Integer> input = Arrays.asList(Integer.MAX_VALUE - 1, Integer.MIN_VALUE);
        List<Integer> expected = Arrays.asList(Integer.MAX_VALUE, Integer.MIN_VALUE + 1);
        List<Integer> actual = INCR_LIST.incr_list(input);
        assertEquals(expected, actual);
    }
}