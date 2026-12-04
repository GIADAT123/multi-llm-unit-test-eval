package humaneval;

import humaneval.correct.MAKE_PALINDROME;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MAKE_PALINDROMETest {
    @Test
        public void test_gemini_0() {
            assertEquals("", MAKE_PALINDROME.make_palindrome(""));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("racecar", MAKE_PALINDROME.make_palindrome("racecar"));
            assertEquals("aba", MAKE_PALINDROME.make_palindrome("aba"));
            assertEquals("a", MAKE_PALINDROME.make_palindrome("a"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals("catac", MAKE_PALINDROME.make_palindrome("cat"));
            assertEquals("xyx", MAKE_PALINDROME.make_palindrome("xy"));
        }

    @Test
        public void test_gemini_4() {
            assertTrue(MAKE_PALINDROME.is_palindrome("madam"));
            assertFalse(MAKE_PALINDROME.is_palindrome("hello"));
            assertTrue(MAKE_PALINDROME.is_palindrome(""));
            assertTrue(MAKE_PALINDROME.is_palindrome("a"));
        }

    @Test
        void test_openai_0() {
            assertTrue(MAKE_PALINDROME.is_palindrome(""));
            assertTrue(MAKE_PALINDROME.is_palindrome("a"));
            assertTrue(MAKE_PALINDROME.is_palindrome("abba"));
            assertTrue(MAKE_PALINDROME.is_palindrome("racecar"));
        }

    @Test
        void test_openai_1() {
            assertFalse(MAKE_PALINDROME.is_palindrome("ab"));
            assertFalse(MAKE_PALINDROME.is_palindrome("hello"));
            assertFalse(MAKE_PALINDROME.is_palindrome("abcbaX"));
        }

    @Test
        void test_openai_2() {
            assertEquals("", MAKE_PALINDROME.make_palindrome(""));
            assertEquals("x", MAKE_PALINDROME.make_palindrome("x"));
        }

    @Test
        void test_openai_3() {
            assertEquals("abba", MAKE_PALINDROME.make_palindrome("abba"));
            assertEquals("racecar", MAKE_PALINDROME.make_palindrome("racecar"));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> MAKE_PALINDROME.is_palindrome(null));
            assertThrows(NullPointerException.class,
                    () -> MAKE_PALINDROME.make_palindrome(null));
        }

    @Test
        public void test_cohere_0() {
            assertTrue(MAKE_PALINDROME.is_palindrome("racecar"));
            assertFalse(MAKE_PALINDROME.is_palindrome("hello"));
            assertTrue(MAKE_PALINDROME.is_palindrome(""));
            assertTrue(MAKE_PALINDROME.is_palindrome("a"));
        }
}
