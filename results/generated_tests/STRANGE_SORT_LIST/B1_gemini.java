package humaneval;

import humaneval.correct.STRANGE_SORT_LIST;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class STRANGE_SORT_LISTTest {

    @Test
    public void testExample1() {
        List<Integer> input = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        List<Integer> expected = Arrays.asList(1, 4, 2, 3);
        assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    public void testExample2() {
        List<Integer> input = new ArrayList<>(Arrays.asList(5, 5, 5, 5));
        List<Integer> expected = Arrays.asList(5, 5, 5, 5);
        assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    public void testExample3EmptyList() {
        List<Integer> input = new ArrayList<>();
        List<Integer> expected = Collections.emptyList();
        assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    public void testSingleElement() {
        List<Integer> input = new ArrayList<>(Collections.singletonList(42));
        List<Integer> expected = Collections.singletonList(42);
        assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    public void testTwoElements() {
        List<Integer> input = new ArrayList<>(Arrays.asList(10, 5));
        List<Integer> expected = Arrays.asList(5, 10);
        assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    public void testNegativeNumbersAndZero() {
        List<Integer> input = new ArrayList<>(Arrays.asList(-3, -1, 0, 2, 5));
        // min: -3, max: 5, min: -1, max: 2, min: 0
        List<Integer> expected = Arrays.asList(-3, 5, -1, 2, 0);
        assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
    }

    @Test
    public void testUnsortedDuplicates() {
        List<Integer> input = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6));
        // Initial list: [3, 1, 4, 1, 5, 9, 2, 6]
        // min (1), rem: [3, 4, 1, 5, 9, 2, 6]
        // max (9), rem: [3, 4, 1, 5, 2, 6]
        // min (1), rem: [3, 4, 5, 2, 6]
        // max (6), rem: [3, 4, 5, 2]
        // min (2), rem: [3, 4, 5]
        // max (5), rem: [3, 4]
        // min (3), rem: [4]
        // max (4), rem: []
        List<Integer> expected = Arrays.asList(1, 9, 1, 6, 2, 5, 3, 4);
        assertEquals(expected, STRANGE_SORT_LIST.strange_sort_list(input));
    }
}