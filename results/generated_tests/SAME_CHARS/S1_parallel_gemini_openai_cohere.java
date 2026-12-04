package humaneval;

import humaneval.correct.SAME_CHARS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SAME_CHARSTest {
    @Test
        public void test_gemini_0() {
            assertTrue(SAME_CHARS.same_chars("eabcdzzzz", "dddzzzzzzzddeddabc"));
        }

    @Test
        public void test_gemini_1() {
            assertTrue(SAME_CHARS.same_chars("abcd", "dddddddabc"));
        }

    @Test
        public void test_gemini_2() {
            assertTrue(SAME_CHARS.same_chars("dddddddabc", "abcd"));
        }

    @Test
        public void test_gemini_3() {
            assertFalse(SAME_CHARS.same_chars("eabcd", "dddddddabc"));
        }

    @Test
        public void test_gemini_4() {
            assertFalse(SAME_CHARS.same_chars("abcd", "dddddddabce"));
        }

    @Test
        public void test_gemini_5() {
            assertTrue(SAME_CHARS.same_chars("", ""));
        }

    @Test
        public void test_gemini_6() {
            assertFalse(SAME_CHARS.same_chars("abc", ""));
            assertFalse(SAME_CHARS.same_chars("", "abc"));
        }

    @Test
        public void test_gemini_7() {
            assertTrue(SAME_CHARS.same_chars("hello", "hello"));
            assertTrue(SAME_CHARS.same_chars("hello", "hhheeellllooo"));
        }

    @Test
        public void test_gemini_8() {
            assertFalse(SAME_CHARS.same_chars("abc", "xyz"));
        }

    @Test
        void test_openai_0() {
            assertTrue(SAME_CHARS.same_chars("eabcdzzzz", "dddzzzzzzzddeddabc"));
            assertTrue(SAME_CHARS.same_chars("abcd", "dddddddabc"));
            assertTrue(SAME_CHARS.same_chars("dddddddabc", "abcd"));
            assertFalse(SAME_CHARS.same_chars("eabcd", "dddddddabc"));
            assertFalse(SAME_CHARS.same_chars("abcd", "dddddddabce"));
            assertFalse(SAME_CHARS.same_chars("eabcdzzzz", "dddzzzzzzzddddabc"));
        }

    @Test
        void test_openai_1() {
            assertTrue(SAME_CHARS.same_chars("aabcc", "cbac"));
            assertTrue(SAME_CHARS.same_chars("xyz", "zyxxyz"));
            assertFalse(SAME_CHARS.same_chars("aab", "abbc"));
        }

    @Test
        void test_openai_2() {
            assertTrue(SAME_CHARS.same_chars("", ""));
            assertFalse(SAME_CHARS.same_chars("", "a"));
            assertFalse(SAME_CHARS.same_chars("a", ""));
        }

    @Test
        void test_openai_3() {
            assertTrue(SAME_CHARS.same_chars("a b", " ba "));
            assertFalse(SAME_CHARS.same_chars("A", "a"));
            assertTrue(SAME_CHARS.same_chars(" \t", "\t "));
        }

    @Test
        void test_openai_4() {
            assertTrue(SAME_CHARS.same_chars("a1!?", "?!1a"));
            assertFalse(SAME_CHARS.same_chars("a1", "a2"));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> SAME_CHARS.same_chars(null, ""));
            assertThrows(NullPointerException.class, () -> SAME_CHARS.same_chars("", null));
            assertThrows(NullPointerException.class, () -> SAME_CHARS.same_chars(null, null));
        }

    @Test
        public void test_cohere_0() {
            // Normal case
            assertTrue(SAME_CHARS.same_chars("eabcdzzzz", "dddzzzzzzzddeddabc"));
            assertTrue(SAME_CHARS.same_chars("abcd", "dddddddabc"));
            assertTrue(SAME_CHARS.same_chars("dddddddabc", "abcd"));
    
            // Edge case: different characters
            assertFalse(SAME_CHARS.same_chars("eabcd", "dddddddabc"));
            assertFalse(SAME_CHARS.same_chars("abcd", "dddddddabce"));
    
            // Edge case: different lengths
            assertFalse(SAME_CHARS.same_chars("eabcdzzzz", "dddzzzzzzzddddabc"));
    
            // Boundary value: empty strings
            assertTrue(SAME_CHARS.same_chars("", ""));
    
            // Boundary value: null inputs
            assertThrows(NullPointerException.class, () -> SAME_CHARS.same_chars(null, "abc"));
            assertThrows(NullPointerException.class, () -> SAME_CHARS.same_chars("abc", null));
        }
}
