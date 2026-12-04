package humaneval;

import humaneval.correct.WORDS_STRINGS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class WORDS_STRINGSTest {

    @Test
    void splitsWordsSeparatedBySpaces() {
        assertEquals(
                Arrays.asList("Hi", "my", "name", "is", "John"),
                WORDS_STRINGS.words_strings("Hi my name is John")
        );
    }

    @Test
    void splitsWordsSeparatedByCommas() {
        assertEquals(
                Arrays.asList("One", "two", "three", "four", "five", "six"),
                WORDS_STRINGS.words_strings("One, two, three, four, five, six")
        );
    }

    @Test
    void handlesMixedCommasAndSpaces() {
        assertEquals(
                Arrays.asList("red", "green", "blue"),
                WORDS_STRINGS.words_strings("red, green blue")
        );
    }

    @Test
    void handlesRepeatedWhitespaceAndCommas() {
        assertEquals(
                Arrays.asList("alpha", "beta", "gamma"),
                WORDS_STRINGS.words_strings("  alpha,,  beta   gamma, ")
        );
    }

    @Test
    void preservesWordsContainingPunctuationAndNumbers() {
        assertEquals(
                Arrays.asList("don't", "well-known", "-12", "3.5"),
                WORDS_STRINGS.words_strings("don't, well-known -12 3.5")
        );
    }

    @Test
    void handlesSingleWord() {
        assertEquals(
                Collections.singletonList("word"),
                WORDS_STRINGS.words_strings("word")
        );
    }

    @Test
    void handlesEmptyString() {
        assertEquals(new ArrayList<>(), WORDS_STRINGS.words_strings(""));
    }

    @Test
    void handlesNullInput() {
        assertEquals(new ArrayList<>(), WORDS_STRINGS.words_strings(null));
    }

    @Test
    void handlesWhitespaceOnlyInput() {
        assertEquals(new ArrayList<>(), WORDS_STRINGS.words_strings(" \t\n "));
    }

    @Test
    void handlesCommaOnlyInput() {
        assertEquals(new ArrayList<>(), WORDS_STRINGS.words_strings(",,,"));
    }
}