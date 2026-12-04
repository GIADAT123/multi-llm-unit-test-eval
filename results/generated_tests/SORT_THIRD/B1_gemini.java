package humaneval;

import humaneval.correct.SORT_THIRD;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SORT_THIRDTest {

    @Test
    public void testNormalCase() {
        // Elements at indices 0, 3, 6 (the thirds) are 5, 2, 9. Sorted: 2, 5, 9.
        // Other elements remain in their original positions.
        List<Integer> input = Arrays.asList(5, 6, 3, 2, 8, 1, 9);
        List<Integer> expected = Arrays.asList(2, 6, 3, 5, 8, 1, 9);
        List<Integer> actual = SORT_THIRD.sort_third(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyList() {
        List<Integer> input = Collections.emptyList();
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = SORT_THIRD.sort_third(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleElementList() {
        List<Integer> input = Collections.singletonList(42);
        List<Integer> expected = Collections.singletonList(42);
        List<Integer> actual = SORT_THIRD.sort_third(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testListLengthTwo() {
        List<Integer> input = Arrays.asList(10, 20);
        // Index 0 is 10 (the only third), others unchanged.
        List<Integer> expected = Arrays.asList(10, 20);
        List<Integer> actual = SORT_THIRD.sort_third(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testListLengthThree() {
        List<Integer> input = Arrays.asList(3, 2, 1);
        // Thirds at indices 0 (3). Only one element at a third position, so it stays 3.
        List<Integer> expected = Arrays.asList(3, 2, 1);
        List<Integer> actual = SORT_THIRD.sort_third(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testMultipleThirdsUnsorted() {
        // Thirds at indices 0, 3, 6, 9 are: 9, 6, 3, 0. Sorted: 0, 3, 6, 9.
        List<Integer> input = Arrays.asList(9, 1, 1, 6, 2, 2, 3, 3, 3, 0);
        List<Integer> expected = Arrays.asList(0, 1, 1, 3, 2, 2, 6, 3, 3, 9);
        List<Integer> actual = SORT_THIRD.sort_third(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testNegativeNumbers() {
        // Thirds at indices 0, 3, 6 are: -1, -5, -3. Sorted: -5, -3, -1.
        List<Integer> input = Arrays.asList(-1, 10, 20, -5, 30, 40, -3);
        List<Integer> expected = Arrays.asList(-5, 10, 20, -3, 30, 40, -1);
        List<Integer> actual = SORT_THIRD.sort_third(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testAlreadySortedThirds() {
        // Thirds at indices 0, 3, 6 are: 1, 2, 3 (already sorted).
        List<Integer> input = Arrays.asList(1, 9, 9, 2, 8, 8, 3);
        List<Integer> expected = Arrays.asList(1, 9, 9, 2, 8, 8, 3);
        List<Integer> actual = SORT_THIRD.sort_third(input);
        assertEquals(expected, actual);
    }
}