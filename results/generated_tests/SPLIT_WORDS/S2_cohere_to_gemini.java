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
        // "abcdef" -> lower case letters with odd order:
        // 'a' (0 - even)
        // 'b' (1 - odd) -> count = 1
        // 'c' (2 - even)
        // 'd' (3 - odd) -> count = 2
        // 'e' (4 - even)
        // 'f' (5 - odd) -> count = 3
        // Method returns an array of length 1 containing the string representation of count ("3").
        String[] expected = {"3"};
        String[] actual = SPLIT_WORDS.split_words("abcdef");
        assertArrayEquals(expected, actual);
    }

    @Test
    void testBoundaryValue() {
        // alphabet length 26, odd indexes 1, 3, 5, 7, 9, 11, 13, 15, 17, 19, 21, 23, 25 -> 13 letters.
        String[] expected = {"13"};
        String[] actual = SPLIT_WORDS.split_words("abcdefghijklmnopqrstuvwxyz");
        assertArrayEquals(expected, actual);
    }

    @Test
    void testEdgeCase() {
        // Uppercase letters should not be counted as lowercase.
        String[] expected = {"0"};
        String[] actual = SPLIT_WORDS.split_words("ABCDEF");
        assertArrayEquals(expected, actual);
    }

    @Test
    void testEmptyInput() {
        // Empty input has no spaces and no commas, so it counts lowercase letters (0) and returns array {"0"}.
        String[] expected = {"0"};
        String[] actual = SPLIT_WORDS.split_words("");
        assertArrayEquals(expected, actual);
    }

    @Test
    void testNullInput() {
        // Based on implementation, passing null will throw NullPointerException.
        // Therefore, we verify that it throws NullPointerException.
        assertThrows(NullPointerException.class, () -> {
            SPLIT_WORDS.split_words(null);
        });
    }

    @Test
    void testNegativeNumber() {
        // "-12345" has no spaces or commas. It has 0 lowercase odd-order letters. Returns {"0"}.
        String[] expected = {"0"};
        String[] actual = SPLIT_WORDS.split_words("-12345");
        assertArrayEquals(expected, actual);
    }
}