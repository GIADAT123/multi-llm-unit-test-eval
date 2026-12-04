package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import humaneval.correct.SELECT_WORDS;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class SELECT_WORDSTest {

    @Test
    public void testSelectWords() {
        assertEquals(SELECT_WORDS.select_words("Mary had a little lamb", 4), new ArrayList<String>() {{ add("little"); }});
    }

    @Test
    public void testMultipleWords() {
        assertEquals(SELECT_WORDS.select_words("Mary had a little lamb", 3), new ArrayList<String>() {{ add("Mary"); add("lamb"); }});
    }

    @Test
    public void testNoWords() {
        assertEquals(SELECT_WORDS.select_words("simple white space", 2), new ArrayList<String>());
    }

    @Test
    public void testSingleWord() {
        assertEquals(SELECT_WORDS.select_words("world", 4), new ArrayList<String>() {{ add("world"); }});
    }

    @Test
    public void testEmptyInput() {
        assertEquals(SELECT_WORDS.select_words("", 3), new ArrayList<String>());
    }

    @Test
    public void testNullInput() {
        assertEquals(SELECT_WORDS.select_words(null, 3), new ArrayList<String>());
    }

    @Test
    public void testNegativeNumber() {
        assertEquals(SELECT_WORDS.select_words("Hello world", -1), new ArrayList<String>());
    }

    @Test
    public void testBoundaryValue() {
        assertEquals(SELECT_WORDS.select_words("Uncle sam", 3), new ArrayList<String>() {{ add("Uncle"); }});
    }
}