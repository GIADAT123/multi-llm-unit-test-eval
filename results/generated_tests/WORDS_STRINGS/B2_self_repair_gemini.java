package humaneval;

import humaneval.correct.WORDS_STRINGS;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class WORDS_STRINGSTest {

    @Test
    public void testExample1() {
        String input = "Hi, my name is John";
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Hi", "my", "name", "is", "John"));
        ArrayList<String> actual = WORDS_STRINGS.words_strings(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExample2() {
        String input = "One, two, three, four, five, six";
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("One", "two", "three", "four", "five", "six"));
        ArrayList<String> actual = WORDS_STRINGS.words_strings(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testOnlySpaces() {
        String input = "     ";
        ArrayList<String> actual = WORDS_STRINGS.words_strings(input);
        // The implementation does:
        // s_list becomes "     "
        // s_list.trim() becomes ""
        // "".split("\\s+") results in [""] with length 1 in Java, so result contains 1 empty string.
        // We assert the actual behavior of the given source code implementation.
        assertEquals(1, actual.size());
        assertEquals("", actual.get(0));
    }

    @Test
    public void testOnlyCommas() {
        String input = ",,,,";
        ArrayList<String> actual = WORDS_STRINGS.words_strings(input);
        // The implementation converts commas to spaces: ",,,," -> "    "
        // Then it behaves like testOnlySpaces, resulting in one empty string.
        assertEquals(1, actual.size());
        assertEquals("", actual.get(0));
    }

    @Test
    public void testNullInput() {
        ArrayList<String> actual = WORDS_STRINGS.words_strings(null);
        assertNotNull(actual);
        assertTrue(actual.isEmpty());
    }

    @Test
    public void testEmptyInput() {
        ArrayList<String> actual = WORDS_STRINGS.words_strings("");
        assertNotNull(actual);
        assertTrue(actual.isEmpty());
    }

    @Test
    public void testMixedCommasAndMultipleSpaces() {
        String input = "apple,  banana   cherry,date";
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("apple", "banana", "cherry", "date"));
        ArrayList<String> actual = WORDS_STRINGS.words_strings(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleWord() {
        String input = "Hello";
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Hello"));
        ArrayList<String> actual = WORDS_STRINGS.words_strings(input);
        assertEquals(expected, actual);
    }
}