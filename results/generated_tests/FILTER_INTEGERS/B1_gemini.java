package humaneval;

import humaneval.correct.FILTER_INTEGERS;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FILTER_INTEGERSTest {

    @Test
    public void testFilterIntegersNormalCase() {
        List<Object> input = Arrays.asList(1, "a", 2, 3.5, 4, true);
        List<Integer> expected = Arrays.asList(1, 2, 4);
        List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testFilterIntegersOnlyIntegers() {
        List<Object> input = Arrays.asList(10, 20, 30);
        List<Integer> expected = Arrays.asList(10, 20, 30);
        List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testFilterIntegersNoIntegers() {
        List<Object> input = Arrays.asList("hello", 3.14, false, 'c');
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testFilterIntegersEmptyList() {
        List<Object> input = Collections.emptyList();
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testFilterIntegersNegativeNumbers() {
        List<Object> input = Arrays.asList(-1, "test", -5, 0, 3.3);
        List<Integer> expected = Arrays.asList(-1, -5, 0);
        List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testFilterIntegersMixedTypesAndDuplicates() {
        List<Object> input = Arrays.asList(5, 5, "5", 5.0, null, 10);
        List<Integer> expected = Arrays.asList(5, 5, 10);
        List<Integer> actual = FILTER_INTEGERS.filter_integers(input);
        assertEquals(expected, actual);
    }
}