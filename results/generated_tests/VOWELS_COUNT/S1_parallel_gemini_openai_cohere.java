package humaneval;

import humaneval.correct.VOWELS_COUNT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VOWELS_COUNTTest {
    @Test
        public void test_gemini_0() {
            // "abcde" -> 'a', 'e' are vowels = 2
            assertEquals(2, VOWELS_COUNT.vowels_count("abcde"));
        }

    @Test
        public void test_gemini_1() {
            // "ACEDY" -> 'A', 'E' are vowels, and 'Y' is at the end = 3
            assertEquals(3, VOWELS_COUNT.vowels_count("ACEDY"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals(5, VOWELS_COUNT.vowels_count("aeiou"));
        }

    @Test
        public void test_gemini_3() {
            assertEquals(5, VOWELS_COUNT.vowels_count("AEIOU"));
        }

    @Test
        public void test_gemini_4() {
            // 'y' at the end counts as a vowel, 'a' counts as a vowel -> total 2
            assertEquals(2, VOWELS_COUNT.vowels_count("aby"));
        }

    @Test
        public void test_gemini_5() {
            // 'Y' at the end counts as a vowel, 'A' counts as a vowel -> total 2
            assertEquals(2, VOWELS_COUNT.vowels_count("ABY"));
        }

    @Test
        public void test_gemini_6() {
            // 'y' is in the middle, so it should not be counted as a vowel
            assertEquals(1, VOWELS_COUNT.vowels_count("ayb"));
        }

    @Test
        public void test_gemini_7() {
            assertEquals(0, VOWELS_COUNT.vowels_count("bcdfgh"));
        }

    @Test
        public void test_gemini_8() {
            assertEquals(1, VOWELS_COUNT.vowels_count("a"));
        }

    @Test
        public void test_gemini_9() {
            assertEquals(1, VOWELS_COUNT.vowels_count("y"));
        }

    @Test
        public void test_gemini_10() {
            assertEquals(0, VOWELS_COUNT.vowels_count("b"));
        }

    @Test
        void test_openai_0() {
            assertEquals(2, VOWELS_COUNT.vowels_count("abcde"));
            assertEquals(5, VOWELS_COUNT.vowels_count("aeiou"));
            assertEquals(0, VOWELS_COUNT.vowels_count("bcdfg"));
        }

    @Test
        void test_openai_1() {
            assertEquals(3, VOWELS_COUNT.vowels_count("ACEDY"));
            assertEquals(5, VOWELS_COUNT.vowels_count("AEIOU"));
        }

    @Test
        void test_openai_2() {
            assertEquals(1, VOWELS_COUNT.vowels_count("y"));
            assertEquals(1, VOWELS_COUNT.vowels_count("Y"));
            assertEquals(1, VOWELS_COUNT.vowels_count("by"));
            assertEquals(0, VOWELS_COUNT.vowels_count("yb"));
            assertEquals(2, VOWELS_COUNT.vowels_count("ay"));
            assertEquals(1, VOWELS_COUNT.vowels_count("Ya"));
        }

    @Test
        void test_openai_4() {
            assertEquals(1, VOWELS_COUNT.vowels_count("a"));
            assertEquals(1, VOWELS_COUNT.vowels_count("U"));
            assertEquals(0, VOWELS_COUNT.vowels_count("b"));
        }

    @Test
        void test_openai_5() {
            // The implementation accesses the final character, so an empty string throws.
            assertThrows(ArrayIndexOutOfBoundsException.class,
                    () -> VOWELS_COUNT.vowels_count(""));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> VOWELS_COUNT.vowels_count(null));
        }

    @Test
        void test_cohere_0() {
            assertEquals(2, VOWELS_COUNT.vowels_count("abcde"));
        }

    @Test
        void test_cohere_1() {
            assertEquals(3, VOWELS_COUNT.vowels_count("ACEDY"));
        }

    @Test
        void test_cohere_2() {
            assertEquals(5, VOWELS_COUNT.vowels_count("aeiou"));
            assertEquals(5, VOWELS_COUNT.vowels_count("AEIOU"));
        }
}
