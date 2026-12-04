package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import humaneval.correct.WORDS_IN_SENTENCE;
import org.junit.jupiter.api.Test;

public class WORDS_IN_SENTENCETest {

    @Test
    public void testWordsInSentence() {
        // Example 1 from specification
        assertEquals("is", WORDS_IN_SENTENCE.words_in_sentence("This is a test"));
        
        // Example 2 from specification
        assertEquals("go for", WORDS_IN_SENTENCE.words_in_sentence("lets go for swimming"));
        
        // Additional edge cases and tests covering various word lengths and primes
        // Word lengths: "This" (4 - comp), "is" (2 - prime), "a" (1 - not prime), "test" (4 - comp) -> expecting "is"
        assertEquals("is", WORDS_IN_SENTENCE.words_in_sentence("This is a test"));
        
        // "This" (4), "is" (2 - prime), "a" (1 - not prime) -> lengths: 4, 2, 1 -> "is"
        assertEquals("is", WORDS_IN_SENTENCE.words_in_sentence("This is a"));
        
        // "abc" (3 - prime), "de" (2 - prime), "f" (1 - not prime), "ghij" (4 - comp), "abcde" (5 - prime)
        assertEquals("abc de abcde", WORDS_IN_SENTENCE.words_in_sentence("abc de f ghij abcde"));
        
        // Single word prime length
        assertEquals("to", WORDS_IN_SENTENCE.words_in_sentence("to"));
        
        // Single word non-prime length (1)
        assertEquals("", WORDS_IN_SENTENCE.words_in_sentence("a"));
        
        // Single word non-prime length (4)
        assertEquals("", WORDS_IN_SENTENCE.words_in_sentence("test"));
        
        // Multiple spaces and various prime/non-prime combinations
        assertEquals("go for", WORDS_IN_SENTENCE.words_in_sentence("lets go for swimming"));
    }
}