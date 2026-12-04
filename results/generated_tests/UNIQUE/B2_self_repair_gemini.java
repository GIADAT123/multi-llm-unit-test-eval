package humaneval;

import humaneval.correct.UNIQUE;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UNIQUETest {

    @Test
    public void testUniqueNormalCase() {
        List<Integer> input = Arrays.asList(5, 3, 5, 1, 3, 9, 2);
        List<Integer> expected = Arrays.asList(1, 2, 3, 5, 9);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueAlreadyUniqueAndSorted() {
        List<Integer> input = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> expected = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueAllDuplicates() {
        List<Integer> input = Arrays.asList(4, 4, 4, 4);
        List<Integer> expected = Collections.singletonList(4);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueEmptyList() {
        List<Integer> input = Collections.emptyList();
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueWithNegativeNumbers() {
        List<Integer> input = Arrays.asList(-1, -5, -3, -1, 0, 5, -3);
        List<Integer> expected = Arrays.asList(-5, -3, -1, 0, 5);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testUniqueSingleElement() {
        List<Integer> input = Collections.singletonList(42);
        List<Integer> expected = Collections.singletonList(42);
        List<Integer> actual = UNIQUE.unique(input);
        assertEquals(expected, actual);
    }
}