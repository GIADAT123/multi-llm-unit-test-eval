package humaneval;

import humaneval.correct.REMOVE_VOWELS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class REMOVE_VOWELSTest {
    @Test
        public void test_gemini_0() {
            assertEquals("", REMOVE_VOWELS.remove_vowels(""));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("bcdf\nghjklm", REMOVE_VOWELS.remove_vowels("abcdef\nghijklm"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals("bcdf", REMOVE_VOWELS.remove_vowels("abcdef"));
        }

    @Test
        public void test_gemini_3() {
            assertEquals("", REMOVE_VOWELS.remove_vowels("aaaaa"));
        }

    @Test
        public void test_gemini_4() {
            assertEquals("B", REMOVE_VOWELS.remove_vowels("aaBAA"));
        }

    @Test
        public void test_gemini_5() {
            assertEquals("zbcd", REMOVE_VOWELS.remove_vowels("zbcd"));
        }

    @Test
        public void test_gemini_6() {
            assertEquals("", REMOVE_VOWELS.remove_vowels("aEiOuAEIoU"));
        }

    @Test
        void test_openai_0() {
            assertEquals("bcdf", REMOVE_VOWELS.remove_vowels("abcdef"));
            assertEquals("", REMOVE_VOWELS.remove_vowels("aaaaa"));
            assertEquals("zbcd", REMOVE_VOWELS.remove_vowels("zbcd"));
        }

    @Test
        void test_openai_1() {
            assertEquals("B", REMOVE_VOWELS.remove_vowels("aaBAA"));
            assertEquals("Hll, Wrld!", REMOVE_VOWELS.remove_vowels("Hello, World!"));
        }

    @Test
        void test_openai_2() {
            assertEquals("bcdf\nghjklm", REMOVE_VOWELS.remove_vowels("abcdef\nghijklm"));
            assertEquals("123 !@#\t\n", REMOVE_VOWELS.remove_vowels("123 !@#\t\n"));
        }

    @Test
        void test_openai_4() {
            assertEquals("rhythm", REMOVE_VOWELS.remove_vowels("rhythm"));
            assertEquals("", REMOVE_VOWELS.remove_vowels("AEIOUaeiou"));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> REMOVE_VOWELS.remove_vowels(null));
        }

    @Test
        public void test_cohere_0() {
            assertEquals("", REMOVE_VOWELS.remove_vowels(""));
            assertEquals("bcdf\nghjklm", REMOVE_VOWELS.remove_vowels("abcdef\nghijklm"));
            assertEquals("bcdf", REMOVE_VOWELS.remove_vowels("abcdef"));
            assertEquals("", REMOVE_VOWELS.remove_vowels("aaaaa"));
            assertEquals("B", REMOVE_VOWELS.remove_vowels("aaBAA"));
            assertEquals("zbcd", REMOVE_VOWELS.remove_vowels("zbcd"));
        }
}
