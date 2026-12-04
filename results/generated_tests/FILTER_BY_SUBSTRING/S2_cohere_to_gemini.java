package humaneval;

import humaneval.correct.FILTER_BY_SUBSTRING;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FILTER_BY_SUBSTRINGTest {

    @Test
    public void testFilterBySubstring() {
        // Normal case: Filter strings containing a substring
        List<String> strings = new ArrayList<>();
        strings.add("apple");
        strings.add("banana");
        strings.add("cherry");
        strings.add("date");
        String substring = "an";
        List<String> expected = new ArrayList<>();
        expected.add("banana");
        List<String> actual = FILTER_BY_SUBSTRING.filter_by_substring(strings, substring);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyInput() {
        // Edge case: Filter with an empty list of strings
        List<String> strings = new ArrayList<>();
        String substring = "x";
        List<String> expected = new ArrayList<>();
        List<String> actual = FILTER_BY_SUBSTRING.filter_by_substring(strings, substring);
        assertEquals(expected, actual);
    }

    @Test
    public void testNullInput() {
        // Edge case: Filter with a null list of strings should throw NullPointerException based on implementation
        List<String> strings = null;
        String substring = "y";
        assertThrows(NullPointerException.class, () -> {
            FILTER_BY_SUBSTRING.filter_by_substring(strings, substring);
        });
    }

    @Test
    public void testSubstringNotPresent() {
        // Boundary case: Filter with a substring that is not present in any string
        List<String> strings = new ArrayList<>();
        strings.add("apple");
        strings.add("banana");
        strings.add("cherry");
        strings.add("date");
        String substring = "z";
        List<String> expected = new ArrayList<>();
        List<String> actual = FILTER_BY_SUBSTRING.filter_by_substring(strings, substring);
        assertEquals(expected, actual);
    }

    @Test
    public void testSubstringAtBoundary() {
        // Boundary case: Filter with a substring that is at the boundary of a string
        List<String> strings = new ArrayList<>();
        strings.add("apple");
        strings.add("banana");
        strings.add("cherry");
        strings.add("date");
        String substring = "a";
        List<String> expected = new ArrayList<>();
        expected.add("apple");
        expected.add("banana");
        expected.add("date");
        List<String> actual = FILTER_BY_SUBSTRING.filter_by_substring(strings, substring);
        assertEquals(expected, actual);
    }
}