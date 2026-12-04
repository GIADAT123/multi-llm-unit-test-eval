package humaneval;

import humaneval.correct.GET_CLOSET_VOWEL;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GET_CLOSET_VOWELTest {
    @Test
        public void test_gemini_0() {
            assertEquals("u", GET_CLOSET_VOWEL.get_closet_vowel("yogurt"));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("U", GET_CLOSET_VOWEL.get_closet_vowel("FULL"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("quick"));
        }

    @Test
        public void test_gemini_3() {
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("ab"));
        }

    @Test
        public void test_gemini_4() {
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("a"));
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel(""));
        }

    @Test
        public void test_gemini_5() {
            // "abacaba" from right:
            // index 5: 'a' between 'b' and 'a' (wait, 'a' is a vowel)
            // Let's trace "rteiotr" -> 'e', 'i', 'o'
            // "rteiotr" -> length 7
            // i=5: 't' (cons), i=4: 'o' (vowel), i=3: 'i' (vowel) -> 'o' is between 't' and 'r' (both consonants)
            // Let's test a simpler one: "abecid" -> 'e' is between 'b' and 'c', 'i' is between 'c' and 'd'
            // From right: index 4 is 'i', between 'c' and 'd' (both consonants).
            assertEquals("i", GET_CLOSET_VOWEL.get_closet_vowel("abecid"));
        }

    @Test
        public void test_gemini_6() {
            // "aeiou" -> all vowels, none between two consonants
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("aeiou"));
            // "breathes" -> 'a' is between 'r' and 'e' (vowel, so invalid), 'e' is between 't' and 'h' (both consonants)
            assertEquals("e", GET_CLOSET_VOWEL.get_closet_vowel("breathes"));
        }

    @Test
        public void test_gemini_7() {
            // Uppercase and lowercase vowels
            assertEquals("E", GET_CLOSET_VOWEL.get_closet_vowel("bEt"));
        }

    @Test
        void test_openai_0() {
            assertEquals("u", GET_CLOSET_VOWEL.get_closet_vowel("yogurt"));
            assertEquals("U", GET_CLOSET_VOWEL.get_closet_vowel("FULL"));
        }

    @Test
        void test_openai_1() {
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("quick"));
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("ab"));
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("bcdf"));
        }

    @Test
        void test_openai_2() {
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("apple"));
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("ba"));
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("a"));
        }

    @Test
        void test_openai_4() {
            assertEquals("A", GET_CLOSET_VOWEL.get_closet_vowel("bAc"));
            assertEquals("a", GET_CLOSET_VOWEL.get_closet_vowel("bac"));
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("bA"));
        }

    @Test
        void test_openai_5() {
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel(""));
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("x"));
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("xy"));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> GET_CLOSET_VOWEL.get_closet_vowel(null));
        }

    @Test
        public void test_cohere_4() {
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel("apple"));
        }

    @Test
        public void test_cohere_6() {
            assertEquals("", GET_CLOSET_VOWEL.get_closet_vowel(""));
        }
}
