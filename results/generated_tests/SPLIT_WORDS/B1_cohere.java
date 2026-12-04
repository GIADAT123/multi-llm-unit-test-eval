package humaneval;

import humaneval.correct.SPLIT_WORDS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SPLIT_WORDSTest {

    @Test
    void testSplitWordsWithSpaces() {
        String[] expected = {"Hello", "world!"};
        String[] actual = SPLIT_WORDS.split_words("Hello world!");
        assertArrayEquals(expected, actual);
    }

    @Test
    void testSplitWordsWithCommas() {
        String[] expected = {"Hello", "world!"};
        String[] actual = SPLIT_WORDS.split_words("Hello,world!");
        assertArrayEquals(expected, actual);
    }

    @Test
    void testCountLowerCaseOddLetters() {
        int expected = 3;
        int actual = SPLIT_WORDS.split_words("abcdef").length;
        assertEquals(expected, actual);
    }

    @Test
    void testBoundaryValue() {
        int expected = 13;
        int actual = SPLIT_WORDS.split_words("abcdefghijklmnopqrstuvwxyz").length;
        assertEquals(expected, actual);
    }

    @Test
    void testEdgeCase() {
        int expected = 0;
        int actual = SPLIT_WORDS.split_words("ABCDEF").length;
        assertEquals(expected, actual);
    }

    @Test
    void testEmptyInput() {
        String[] expected = {};
        String[] actual = SPLIT_WORDS.split_words("");
        assertArrayEquals(expected, actual);
    }

    @Test
    void testNullInput() {
        String[] expected = {};
        String[] actual = SPLIT_WORDS.split_words(null);
        assertArrayEquals(expected, actual);
    }

    @Test
    void testNegativeNumber() {
        int expected = 0;
        int actual = SPLIT_WORDS.split_words("-12345").length;
        assertEquals(expected, actual);
    }
}