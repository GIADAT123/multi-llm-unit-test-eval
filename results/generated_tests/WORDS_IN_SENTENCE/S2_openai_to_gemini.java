package humaneval;

import humaneval.correct.WORDS_IN_SENTENCE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WORDS_IN_SENTENCETest {

    @Test
    void keepsWordsWithPrimeLengthsInOriginalOrder() {
        assertEquals("is", WORDS_IN_SENTENCE.words_in_sentence("This is a test"));
        assertEquals("go for", WORDS_IN_SENTENCE.words_in_sentence("lets go for swimming"));
    }

    @Test
    void handlesDifferentPrimeWordLengths() {
        // "ab" (length 2 - prime), "abc" (length 3 - prime), "abcd" (length 4 - not prime), 
        // "abcde" (length 5 - prime), "abcdef" (length 6 - not prime), "abcdefg" (length 7 - prime)
        // Based on the method implementation, length 2 is explicitly included via `word.length() == 2`.
        assertEquals("ab abc abcde abcdefg",
                WORDS_IN_SENTENCE.words_in_sentence("ab abc abcd abcde abcdef abcdefg"));
    }

    @Test
    void excludesWordsWithNonPrimeLengths() {
        assertEquals("", WORDS_IN_SENTENCE.words_in_sentence("a abcd abcdef"));
    }

    @Test
    void handlesSentenceContainingOnlyPrimeLengthWords() {
        assertEquals("ab abc abcde", WORDS_IN_SENTENCE.words_in_sentence("ab abc abcde"));
    }

    @Test
    void handlesSentenceContainingNoPrimeLengthWords() {
        assertEquals("", WORDS_IN_SENTENCE.words_in_sentence("a abcd abcdef"));
    }

    @Test
    void handlesMaximumSpecifiedSentenceLength() {
        String sentence = "a".repeat(100);
        assertEquals("", WORDS_IN_SENTENCE.words_in_sentence(sentence));
    }

    @Test
    void handlesSingleCharacterInput() {
        assertEquals("", WORDS_IN_SENTENCE.words_in_sentence("a"));
    }

    @Test
    void handlesNullInputAccordingToImplementation() {
        assertThrows(NullPointerException.class,
                () -> WORDS_IN_SENTENCE.words_in_sentence(null));
    }
}