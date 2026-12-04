package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import humaneval.correct.INTERSPERSE;

public class INTERSPERSETest {

    @Test
    public void testIntersperseNormalCase() {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        int delimeter = 0;
        List<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(0);
        expected.add(2);
        expected.add(0);
        expected.add(3);
        List<Integer> result = INTERSPERSE.intersperse(numbers, delimeter);
        assertEquals(expected, result);
    }

    @Test
    public void testIntersperseBoundaryValues() {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        int delimeter = 100;
        List<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(100);
        expected.add(2);
        expected.add(100);
        expected.add(3);
        List<Integer> result = INTERSPERSE.intersperse(numbers, delimeter);
        assertEquals(expected, result);
    }

    @Test
    public void testIntersperseEdgeCase() {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        int delimeter = 5;
        List<Integer> expected = new ArrayList<>();
        expected.add(1);
        List<Integer> result = INTERSPERSE.intersperse(numbers, delimeter);
        assertEquals(expected, result);
    }

    @Test
    public void testIntersperseEmptyInput() {
        List<Integer> numbers = new ArrayList<>();
        int delimeter = 7;
        List<Integer> result = INTERSPERSE.intersperse(numbers, delimeter);
        assertNotNull(result, "Result list should not be null");
        assertTrue(result.isEmpty(), "Result list should be empty");
        assertEquals(new ArrayList<>(), result);
    }

    @Test
    public void testIntersperseNullInput() {
        assertThrows(NullPointerException.class, () -> {
            INTERSPERSE.intersperse(null, 3);
        });
    }

    @Test
    public void testIntersperseNegativeNumbers() {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(-1);
        numbers.add(-2);
        int delimeter = -3;
        List<Integer> expected = new ArrayList<>();
        expected.add(-1);
        expected.add(-3);
        expected.add(-2);
        List<Integer> result = INTERSPERSE.intersperse(numbers, delimeter);
        assertEquals(expected, result);
    }
}