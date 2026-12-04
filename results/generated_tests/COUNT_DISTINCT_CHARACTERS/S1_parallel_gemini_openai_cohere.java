package humaneval;

import humaneval.correct.COUNT_DISTINCT_CHARACTERS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class COUNT_DISTINCT_CHARACTERSTest {
    @Test
        public void test_gemini_0() {
            assertEquals(0, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(""));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("a"));
            assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("Z"));
        }

    @Test
        public void test_gemini_2() {
            // 'a' and 'A' should be treated as the same character
            assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("aA"));
            assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("aAbBcC"));
        }

    @Test
        public void test_gemini_3() {
            assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("banana"));
            assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("aaaaa"));
        }

    @Test
        public void test_gemini_4() {
            assertEquals(4, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("a b c"));
            assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("a!a@a#"));
        }

    @Test
        public void test_gemini_5() {
            assertEquals(5, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("JerryXYZ"));
            // 'j'/'J', 'e'/'E', 'r', 'y'
            assertEquals(4, COUNT_DISTINCT_CHARACTERST_helper("JerryJerry"));
        }

    @Test
        void test_openai_0() {
            assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("AaBbCc"));
            assertEquals(4, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("Hello"));
            assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("aAaA"));
        }

    @Test
        void test_openai_1() {
            assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("xxxxx"));
            assertEquals(5, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("abcde"));
            assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("a!A?"));
        }

    @Test
        void test_openai_2() {
            assertEquals(0, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(""));
            assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(" "));
            assertEquals(2, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(" \t "));
        }

    @Test
        void test_openai_3() {
            assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("!?!!"));
            assertEquals(2, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("Éé"));
            assertEquals(2, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("🙂🙂"));
        }

    @Test
        void test_openai_4() {
            assertThrows(NullPointerException.class,
                    () -> COUNT_DISTINCT_CHARACTERS.count_distinct_characters(null));
        }

    @Test
        public void test_cohere_0() {
            // Normal case: Distinct characters in a string
            assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("abc"));
    
            // Boundary value: Single character string
            assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("a"));
    
            // Edge case: Empty string
            assertEquals(0, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(""));
    
            // Edge case: String with only one distinct character
            assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("aaaa"));
    
            // Edge case: String with all uppercase characters
            assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("ABC"));
    
            // Edge case: String with special characters
            assertEquals(4, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("!@#$"));
    
            // Negative case: Null input
            assertEquals(0, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(null));
        }
}
