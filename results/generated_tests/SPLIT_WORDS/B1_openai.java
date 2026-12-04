package humaneval;

import humaneval.correct.SPLIT_WORDS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SPLIT_WORDSTest {

    @Test
    void splitsOnWhitespaceWhenPresent() {
        assertArrayEquals(new String[]{"Hello", "world!"},
                SPLIT_WORDS.split_words("Hello world!"));
        assertArrayEquals(new String[]{"one", "two,three"},
                SPLIT_WORDS.split_words("one two,three"));
    }

    @Test
    void splitsOnCommasWhenThereIsNoWhitespace() {
        assertArrayEquals(new String[]{"Hello", "world!"},
                SPLIT_WORDS.split_words("Hello,world!"));
        assertArrayEquals(new String[]{"a", "b", "c"},
                SPLIT_WORDS.split_words("a,b,c"));
    }

    @Test
    void whitespaceTakesPrecedenceOverCommas() {
        assertArrayEquals(new String[]{"a,b", "c"},
                SPLIT_WORDS.split_words("a,b c"));
    }

    @Test
    void countsLowercaseLettersWithOddAlphabeticalIndex() {
        assertArrayEquals(new String[]{"3"}, SPLIT_WORDS.split_words("abcdef"));
        assertArrayEquals(new String[]{"0"}, SPLIT_WORDS.split_words("ace"));
        assertArrayEquals(new String[]{"13"}, SPLIT_WORDS.split_words("abcdefghijklmnopqrstuvwxyz"));
    }

    @Test
    void countIgnoresUppercaseDigitsAndPunctuation() {
        assertArrayEquals(new String[]{"2"}, SPLIT_WORDS.split_words("aBcD123!"));
    }

    @Test
    void handlesEmptyString() {
        assertArrayEquals(new String[]{"0"}, SPLIT_WORDS.split_words(""));
    }

    @Test
    void preservesEmptyFieldsFromSeparators() {
        assertArrayEquals(new String[]{"", "a"},
                SPLIT_WORDS.split_words(" a"));
        assertArrayEquals(new String[]{"a", ""},
                SPLIT_WORDS.split_words("a "));
        assertArrayEquals(new String[]{"", "a"},
                SPLIT_WORDS.split_words(",a"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SPLIT_WORDS.split_words(null));
    }
}