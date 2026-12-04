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
        // 'a' is index 0 (even), 'B' is uppercase and ignored, 'c' is index 2 (even), 
        // 'D' is uppercase and ignored, '123!' are digits/punctuation.
        // Therefore, the count of lowercase odd-index letters is 0.
        assertArrayEquals(new String[]{"0"}, SPLIT_WORDS.split_words("aBcD123!"));
    }

    @Test
    void handlesEmptyString() {
        assertArrayEquals(new String[]{"0"}, SPLIT_WORDS.split_words(""));
    }

    @Test
    void preservesEmptyFieldsFromSeparators() {
        // String.split(regex) by default drops trailing empty strings, 
        // so " a".split(" ") produces ["", "a"] (length 2), 
        // but "a ".split(" ") produces ["a"] (length 1 because trailing empty string is discarded).
        // Similarly ",a".split(",") produces ["", "a"].
        assertArrayEquals(new String[]{"", "a"},
                SPLIT_WORDS.split_words(" a"));
        assertArrayEquals(new String[]{"a"},
                SPLIT_WORDS.split_words("a "));
        assertArrayEquals(new String[]{"", "a"},
                SPLIT_WORDS.split_words(",a"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SPLIT_WORDS.split_words(null));
    }
}