package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

import humaneval.correct.UNIQUE;

public class UNIQUETest {

    @Test
    public void testUniqueWithNormalCase() {
        List<Integer> input = Arrays.asList(1, 2, 3, 2, 1);
        List<Integer> expected = Arrays.asList(1, 2, 3);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueWithBoundaryValues() {
        List<Integer> input = Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE);
        List<Integer> expected = Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueWithEdgeCase() {
        List<Integer> input = Arrays.asList(1, 1, 1, 1, 1);
        List<Integer> expected = Arrays.asList(1);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueWithEmptyInput() {
        List<Integer> input = Collections.emptyList();
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueWithNullInput() {
        List<Integer> input = null;
        assertThrows(NullPointerException.class, () -> UNIQUE.unique(input));
    }

    @Test
    public void testUniqueWithNegativeNumbers() {
        List<Integer> input = Arrays.asList(-1, -2, -3, -2, -1);
        List<Integer> expected = Arrays.asList(-3, -2, -1);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueWithMixedPositiveAndNegative() {
        List<Integer> input = Arrays.asList(1, -2, 3, -2, 1, -3);
        List<Integer> expected = Arrays.asList(-3, -2, 1, 3);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueWithDuplicatesAndSort() {
        List<Integer> input = Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6);
        List<Integer> expected = Arrays.asList(1, 2, 3, 4, 5, 6, 9);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueWithLargeList() {
        List<Integer> input = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            input.add(i);
        }
        List<Integer> expected = new ArrayList<>(input);
        Collections.sort(expected);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }
}