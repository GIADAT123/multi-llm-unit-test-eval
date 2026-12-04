package humaneval;

import humaneval.correct.WORDS_IN_SENTENCE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WORDS_IN_SENTENCETest {

    @Test
    public void testExample1() {
        String input = "This is a test";
        String expected = "is";
        assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
    }

    @Test
    public void testExample2() {
        String input = "lets go for swimming";
        String expected = "go for";
        assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
    }

    @Test
    public void testAllPrimeLengthWords() {
        // "it" (2 - prime), "am" (2 - prime), "bee" (3 - prime)
        String input = "it am bee";
        String expected = "it am bee";
        assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
    }

    @Test
    public void testNoPrimeLengthWords() {
        // "a" (1 - not prime), "test" (4 - not prime)
        String input = "a test";
        String expected = "";
        assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
    }

    @Test
    public void testSingleWordPrimeLength() {
        // "code" -> 4 (not prime)
        // "java" -> 4 (not prime)
        // "go" -> 2 (prime)
        assertEquals("go", WORDS_IN_SENTENCE.words_in_sentence("go"));
    }

    @Test
    public void testSingleWordNonPrimeLength() {
        assertEquals("", WORDS_IN_SENTENCE.words_in_sentence("java"));
    }

    @Test
    public void testVariousPrimeLengths() {
        // lengths:
        // "a" -> 1 (not prime)
        // "to" -> 2 (prime)
        // "be" -> 2 (prime)
        // "not" -> 3 (prime)
        // "to" -> 2 (prime)
        String input = "a to be not to";
        String expected = "to be not to";
        assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
    }

    @Test
    public void testLargerPrimeLengths() {
        // "python" -> 6 (not)
        // "is" -> 2 (prime)
        // "awesome" -> 7 (prime)
        String input = "python is awesome";
        String expected = "is awesome";
        assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
    }
}