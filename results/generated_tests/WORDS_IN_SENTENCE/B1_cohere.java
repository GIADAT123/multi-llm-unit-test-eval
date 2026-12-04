package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import humaneval.correct.WORDS_IN_SENTENCE;
import org.junit.jupiter.api.Test;

public class WORDS_IN_SENTENCETest {

    @Test
    public void testWordsInSentence() {
        assertEquals("is", WORDS_IN_SENTENCE.words_in_sentence("This is a test"));
        assertEquals("go for", WORDS_IN_SENTENCE.words_in_sentence("lets go for swimming"));
        assertEquals("is a", WORDS_IN_SENTENCE.words_in_sentence("This is a test"));
        assertEquals("", WORDS_IN_SENTENCE.words_in_sentence(""));
        assertEquals("", WORDS_IN_SENTENCE.words_in_sentence(null));
        assertEquals("is", WORDS_IN_SENTENCE.words_in_sentence("This is"));
        assertEquals("is", WORDS_IN_SENTENCE.words_in_sentence("This is a"));
        assertEquals("is", WORDS_IN_SENTENCE.words_in_sentence("This is a test test"));
    }
}