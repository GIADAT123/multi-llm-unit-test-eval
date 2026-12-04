package humaneval;

import humaneval.correct.WORDS_IN_SENTENCE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class WORDS_IN_SENTENCETest {
    @Test
        public void test_gemini_0() {
            String input = "This is a test";
            String expected = "is";
            assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
        }

    @Test
        public void test_gemini_1() {
            String input = "lets go for swimming";
            String expected = "go for";
            assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
        }

    @Test
        public void test_gemini_2() {
            // "it" (2 - prime), "am" (2 - prime), "bee" (3 - prime)
            String input = "it am bee";
            String expected = "it am bee";
            assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
        }

    @Test
        public void test_gemini_3() {
            // "a" (1 - not prime), "test" (4 - not prime)
            String input = "a test";
            String expected = "";
            assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
        }

    @Test
        public void test_gemini_4() {
            // "code" -> 4 (not prime)
            // "java" -> 4 (not prime)
            // "go" -> 2 (prime)
            assertEquals("go", WORDS_IN_SENTENCE.words_in_sentence("go"));
        }

    @Test
        public void test_gemini_5() {
            assertEquals("", WORDS_IN_SENTENCE.words_in_sentence("java"));
        }

    @Test
        public void test_gemini_6() {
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
        public void test_gemini_7() {
            // "python" -> 6 (not)
            // "is" -> 2 (prime)
            // "awesome" -> 7 (prime)
            String input = "python is awesome";
            String expected = "is awesome";
            assertEquals(expected, WORDS_IN_SENTENCE.words_in_sentence(input));
        }

    @Test
        void test_openai_0() {
            assertEquals("is", WORDS_IN_SENTENCE.words_in_sentence("This is a test"));
            assertEquals("go for", WORDS_IN_SENTENCE.words_in_sentence("lets go for swimming"));
        }

    @Test
        void test_openai_2() {
            assertEquals("", WORDS_IN_SENTENCE.words_in_sentence("a abcd abcdef"));
        }

    @Test
        void test_openai_3() {
            assertEquals("ab abc abcde", WORDS_IN_SENTENCE.words_in_sentence("ab abc abcde"));
        }

    @Test
        void test_openai_5() {
            String sentence = "a".repeat(100);
            assertEquals("", WORDS_IN_SENTENCE.words_in_sentence(sentence));
        }

    @Test
        void test_openai_6() {
            assertEquals("", WORDS_IN_SENTENCE.words_in_sentence("a"));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class,
                    () -> WORDS_IN_SENTENCE.words_in_sentence(null));
        }
}
