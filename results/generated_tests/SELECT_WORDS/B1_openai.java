package humaneval;

import humaneval.correct.SELECT_WORDS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class SELECT_WORDSTest {

    @Test
    void selectsWordsWithExactlyTheRequestedNumberOfConsonants() {
        assertEquals(Arrays.asList("little"),
                SELECT_WORDS.select_words("Mary had a little lamb", 4));
        assertEquals(Arrays.asList("Mary", "lamb"),
                SELECT_WORDS.select_words("Mary had a little lamb", 3));
        assertEquals(Collections.emptyList(),
                SELECT_WORDS.select_words("simple white space", 2));
        assertEquals(Arrays.asList("world"),
                SELECT_WORDS.select_words("Hello world", 4));
        assertEquals(Arrays.asList("Uncle"),
                SELECT_WORDS.select_words("Uncle sam", 3));
    }

    @Test
    void preservesWordOrderAndRepeatedMatches() {
        assertEquals(Arrays.asList("cat", "dog", "cat"),
                SELECT_WORDS.select_words("cat dog cat", 2));
    }

    @Test
    void handlesWordsWithNoConsonants() {
        assertEquals(Arrays.asList("a", "E", "Iou"),
                SELECT_WORDS.select_words("a E Iou", 0));
    }

    @Test
    void handlesZeroAndNegativeRequestedCounts() {
        assertEquals(Arrays.asList("a", "I"),
                SELECT_WORDS.select_words("a I", 0));
        assertEquals(Collections.emptyList(),
                SELECT_WORDS.select_words("a cat", -1));
    }

    @Test
    void handlesEmptyString() {
        assertEquals(Collections.emptyList(), SELECT_WORDS.select_words("", 0));
        assertEquals(Collections.emptyList(), SELECT_WORDS.select_words("", 3));
    }

    @Test
    void handlesWordsSeparatedBySpaces() {
        assertEquals(Arrays.asList("cat"),
                SELECT_WORDS.select_words("  cat  ", 2));
    }

    @Test
    void nullInputIsNotSupported() {
        assertThrows(NullPointerException.class,
                () -> SELECT_WORDS.select_words(null, 0));
    }
}