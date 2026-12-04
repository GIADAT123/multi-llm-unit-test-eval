package humaneval;

import humaneval.correct.IS_PALINDROME;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IS_PALINDROMETest {
    @Test
        public void test_gemini_0() {
            assertTrue(IS_PALINDROME.is_palindrome(""));
        }

    @Test
        public void test_gemini_1() {
            assertTrue(IS_PALINDROME.is_palindrome("a"));
        }

    @Test
        public void test_gemini_2() {
            assertTrue(IS_PALINDROME.is_palindrome("aba"));
        }

    @Test
        public void test_gemini_3() {
            assertTrue(IS_PALINDROME.is_palindrome("aaaaa"));
        }

    @Test
        public void test_gemini_4() {
            assertTrue(IS_PALINDROME.is_palindrome("abba"));
        }

    @Test
        public void test_gemini_5() {
            assertFalse(IS_PALINDROME.is_palindrome("zbcd"));
        }

    @Test
        public void test_gemini_6() {
            assertFalse(IS_PALINDROME.is_palindrome("abca"));
        }

    @Test
        void test_openai_2() {
            assertTrue(IS_PALINDROME.is_palindrome("aba"));
            assertTrue(IS_PALINDROME.is_palindrome("aaaaa"));
            assertTrue(IS_PALINDROME.is_palindrome("abba"));
            assertTrue(IS_PALINDROME.is_palindrome("abccba"));
        }

    @Test
        void test_openai_3() {
            assertFalse(IS_PALINDROME.is_palindrome("zbcd"));
            assertFalse(IS_PALINDROME.is_palindrome("ab"));
            assertFalse(IS_PALINDROME.is_palindrome("abca"));
        }

    @Test
        void test_openai_5() {
            assertTrue(IS_PALINDROME.is_palindrome("a a"));
            assertFalse(IS_PALINDROME.is_palindrome("a b"));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> IS_PALINDROME.is_palindrome(null));
        }

    @Test
        public void test_cohere_0() {
            assertTrue(IS_PALINDROME.is_palindrome(""));
            assertTrue(IS_PALINDROME.is_palindrome("aba"));
            assertTrue(IS_PALINDROME.is_palindrome("aaaaa"));
        }

    @Test
        public void test_cohere_2() {
            assertTrue(IS_PALINDROME.is_palindrome("a"));
            assertTrue(IS_PALINDROME.is_palindrome("bb"));
            assertTrue(IS_PALINDROME.is_palindrome("racecar"));
        }
}
