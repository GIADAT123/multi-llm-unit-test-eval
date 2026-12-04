package humaneval;

import humaneval.correct.SELECT_WORDS;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class SELECT_WORDSTest {

    @Test
    public void testExample1() {
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("little"));
        ArrayList<String> actual = SELECT_WORDS.select_words("Mary had a little lamb", 4);
        assertEquals(expected, actual);
    }

    @Test
    public void testExample2() {
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Mary", "lamb"));
        ArrayList<String> actual = SELECT_WORDS.select_words("Mary had a little lamb", 3);
        assertEquals(expected, actual);
    }

    @Test
    public void testExample3() {
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = SELECT_WORDS.select_words("simple white space", 2);
        assertEquals(expected, actual);
    }

    @Test
    public void testExample4() {
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("world"));
        ArrayList<String> actual = SELECT_WORDS.select_words("Hello world", 4);
        assertEquals(expected, actual);
    }

    @Test
    public void testExample5() {
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Uncle"));
        ArrayList<String> actual = SELECT_WORDS.select_words("Uncle sam", 3);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyString() {
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = SELECT_WORDS.select_words("", 2);
        assertEquals(expected, actual);
    }

    @Test
    public void testZeroConsonants() {
        // "a" has 0 consonants
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("a", "A"));
        ArrayList<String> actual = SELECT_WORDS.select_words("a A b", 0);
        assertEquals(expected, actual);
    }

    @Test
    public void testMultipleSpacesAndCaseSensitivity() {
        // Checking uppercase and lowercase vowels handling
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("AEIOU"));
        ArrayList<String> actual = SELECT_WORDS.select_words("AEIOU bcdfgh", 0);
        assertEquals(expected, actual);
    }

    @Test
    public void testNegativeConsonants() {
        // A natural number or negative count should simply result in empty list since counts are non-negative
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = SELECT_WORDS.select_words("test string", -1);
        assertEquals(expected, actual);
    }
}