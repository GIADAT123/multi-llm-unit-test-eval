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
        assertEquals("abc abcde abcdefg",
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