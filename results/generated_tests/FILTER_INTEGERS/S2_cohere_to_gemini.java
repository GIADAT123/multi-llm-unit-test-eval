package humaneval;

import humaneval.correct.FILTER_INTEGERS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FILTER_INTEGERSTest {

    @Test
    public void testFilterIntegers() {
        // Normal case with a list containing integers and non-integers
        List<Object> values = new ArrayList<>();
        values.add(1);
        values.add("hello");
        values.add(2.5);
        values.add(3);
        List<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(3);
        assertEquals(expected, FILTER_INTEGERS.filter_integers(values));
    }

    @Test
    public void testEmptyList() {
        // Edge case with an empty list
        List<Object> emptyList = new ArrayList<>();
        assertEquals(new ArrayList<>(), FILTER_INTEGERS.filter_integers(emptyList));
    }

    @Test
    public void testNullList() {
        // Edge case with a null list should throw NullPointerException based on implementation
        List<Object> nullList = null;
        assertThrows(NullPointerException.class, () -> {
            FILTER_INTEGERS.filter_integers(nullList);
        });
    }

    @Test
    public void testNegativeNumbers() {
        // Boundary case with negative numbers
        List<Object> negativeNumbers = new ArrayList<>();
        negativeNumbers.add(-5);
        negativeNumbers.add(-10.5);
        negativeNumbers.add(-3);
        List<Integer> expectedNegatives = new ArrayList<>();
        expectedNegatives.add(-5);
        expectedNegatives.add(-3);
        assertEquals(expectedNegatives, FILTER_INTEGERS.filter_integers(negativeNumbers));
    }

    @Test
    public void testOnlyNonIntegers() {
        // Edge case where list contains no integers at all
        List<Object> values = new ArrayList<>();
        values.add("string");
        values.add(4.5);
        values.add(true);
        List<Integer> expected = new ArrayList<>();
        assertEquals(expected, FILTER_INTEGERS.filter_integers(values));
    }
}