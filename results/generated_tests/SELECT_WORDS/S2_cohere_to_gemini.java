package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.SELECT_WORDS;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class SELECT_WORDSTest {

    @Test
    public void testSelectWords() {
        assertEquals(List.of("little"), SELECT_WORDS.select_words("Mary had a little lamb", 4));
    }

    @Test
    public void testMultipleWords() {
        assertEquals(List.of("Mary", "lamb"), SELECT_WORDS.select_words("Mary had a little lamb", 3));
    }

    @Test
    public void testNoWords() {
        assertEquals(new ArrayList<String>(), SELECT_WORDS.select_words("simple white space", 2));
    }

    @Test
    public void testSingleWord() {
        assertEquals(List.of("world"), SELECT_WORDS.select_words("world", 4));
    }

    @Test
    public void testEmptyInput() {
        assertEquals(new ArrayList<String>(), SELECT_WORDS.select_words("", 3));
    }

    @Test
    public void testNullInput() {
        assertThrows(NullPointerException.class, () -> {
            SELECT_WORDS.select_words(null, 3);
        });
    }

    @Test
    public void testNegativeNumber() {
        assertEquals(new ArrayList<String>(), SELECT_WORDS.select_words("Hello world", -1));
    }

    @Test
    public void testBoundaryValue() {
        assertEquals(List.of("Uncle"), SELECT_WORDS.select_words("Uncle sam", 3));
    }

    @Test
    public void testAllVowelsWord() {
        assertEquals(new ArrayList<String>(), SELECT_WORDS.select_words("aeiouAEIOU", 2));
    }

    @Test
    public void testMultipleSpacesBetweenWords() {
        // The implementation uses s.split(" "), so multiple spaces will result in empty strings or affect matching
        List<String> expected = SELECT_WORDS.select_words("Hello  world", 4);
        // Let's verify how the implementation handles it (it produces empty string for intermediate space split, which won't match n=4)
        assertEquals(List.of("world"), expected);
    }
}