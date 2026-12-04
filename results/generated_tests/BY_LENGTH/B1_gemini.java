package humaneval;

import humaneval.correct.BY_LENGTH;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

public class BY_LENGTHTest {

    @Test
    public void testExampleCase() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(2, 1, 1, 4, 5, 8, 2, 3));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Eight", "Five", "Four", "Three", "Two", "Two", "One", "One"));
        ArrayList<String> actual = BY_LENGTH.by_length(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyArray() {
        ArrayList<Integer> input = new ArrayList<>();
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = BY_LENGTH.by_length(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testIgnoreStrangeNumbers() {
        // arr = [1, -1, 55] 
        // Note: The implementation sorts descending first, so -1, 1, 55 becomes 55, 1, -1
        // Then it filters numbers between 1 and 9 inclusive, leaving only 1 -> "One"
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, -1, 55));
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("One"));
        ArrayList<String> actual = BY_LENGTH.by_length(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testAllValidDigits() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(3, 9, 1, 5));
        // Sorted ascending by default sort logic before reverse: 1, 3, 5, 9
        // Reversed: 9, 5, 3, 1
        // Mapped: "Nine", "Five", "Three", "One"
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Nine", "Five", "Three", "One"));
        ArrayList<String> actual = BY_LENGTH.by_length(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testOnlyInvalidNumbers() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(0, 10, 100, -5));
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = BY_LENGTH.by_length(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testBoundaryValues() {
        // Boundaries are 1 and 9 inclusive. 0 and 10 should be ignored.
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(0, 1, 9, 10));
        // Sorted desc: 10, 9, 1, 0
        // Filtered (1 to 9): 9, 1
        // Mapped: "Nine", "One"
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Nine", "One"));
        ArrayList<String> actual = BY_LENGTH.by_length(input);
        assertEquals(expected, actual);
    }
}