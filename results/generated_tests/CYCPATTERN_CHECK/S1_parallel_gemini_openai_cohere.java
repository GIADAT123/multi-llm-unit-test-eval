package humaneval;

import humaneval.correct.CYCPATTERN_CHECK;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CYCPATTERN_CHECKTest {
    @Test
        public void test_gemini_0() {
            // cycpattern_check("abcd","abd") => False
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("abcd", "abd"));
        }

    @Test
        public void test_gemini_1() {
            // cycpattern_check("hello","ell") => True
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("hello", "ell"));
        }

    @Test
        public void test_gemini_2() {
            // cycpattern_check("whassup","psus") => False
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("whassup", "psus"));
        }

    @Test
        public void test_gemini_3() {
            // cycpattern_check("abab","baa") => True
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("abab", "baa"));
        }

    @Test
        public void test_gemini_4() {
            // cycpattern_check("efef","eeff") => False
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("efef", "eeff"));
        }

    @Test
        public void test_gemini_5() {
            // cycpattern_check("himenss","simen") => True
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("himenss", "simen"));
        }

    @Test
        public void test_gemini_6() {
            // Word matches first string entirely
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("test", "test"));
        }

    @Test
        public void test_gemini_7() {
            // Rotation of 'b' (e.g., "abcd" rotated is "bcda", "cdab", etc.) found in 'a'
            // "bcda" rotations: bcda, cdab, dabc, abcd
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("abcdef", "cdefab"));
        }

    @Test
        public void test_gemini_8() {
            // Second word is longer than the first word
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("abc", "abcd"));
        }

    @Test
        public void test_gemini_9() {
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("a", "a"));
        }

    @Test
        public void test_gemini_10() {
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("a", "b"));
        }

    @Test
        void test_openai_0() {
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("abcd", "abd"));
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("hello", "ell"));
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("whassup", "psus"));
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("abab", "baa"));
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("efef", "eeff"));
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("himenss", "simen"));
        }

    @Test
        void test_openai_1() {
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("xxabcxx", "bca"));
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("xxcabxx", "abc"));
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("xxacbxx", "abc"));
        }

    @Test
        void test_openai_2() {
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("abc", "abc"));
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("abc", "abcd"));
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("a", "a"));
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("a", "b"));
        }

    @Test
        void test_openai_4() {
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("", ""));
            assertTrue(CYCPATTERN_CHECK.cycpattern_check("abc", ""));
            assertFalse(CYCPATTERN_CHECK.cycpattern_check("", "a"));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class,
                    () -> CYCPATTERN_CHECK.cycpattern_check(null, "a"));
            assertThrows(NullPointerException.class,
                    () -> CYCPATTERN_CHECK.cycpattern_check("a", null));
            assertThrows(NullPointerException.class,
                    () -> CYCPATTERN_CHECK.cycpattern_check(null, null));
        }
}
