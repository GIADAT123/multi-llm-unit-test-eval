package humaneval;

import humaneval.correct.ALL_PREFIXES;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ALL_PREFIXESTest {
    @Test
        public void test_gemini_0() {
            List<String> expected = List.of("a", "ab", "abc");
            List<String> actual = ALL_PREFIXES.all_prefixes("abc");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            List<String> expected = List.of("x");
            List<String> actual = ALL_PREFIXES.all_prefixes("x");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            List<String> expected = List.of();
            List<String> actual = ALL_PREFIXES.all_prefixes("");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            List<String> expected = List.of("H", "He", "Hel", "Hell", "Hello", "Hello ", "Hello W", "Hello Wo", "Hello Wor", "Hello Worl", "Hello World");
            List<String> actual = ALL_PREFIXES.all_prefixes("Hello World");
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(
                    Arrays.asList("a", "ab", "abc", "abcd"),
                    ALL_PREFIXES.all_prefixes("abcd")
            );
        }

    @Test
        void test_openai_1() {
            assertEquals(Collections.singletonList("x"), ALL_PREFIXES.all_prefixes("x"));
        }

    @Test
        void test_openai_2() {
            assertEquals(Collections.emptyList(), ALL_PREFIXES.all_prefixes(""));
        }

    @Test
        void test_openai_3() {
            assertEquals(
                    Arrays.asList(" ", " !", " !?"),
                    ALL_PREFIXES.all_prefixes(" !?")
            );
        }

    @Test
        void test_openai_5() {
            List<String> prefixes = ALL_PREFIXES.all_prefixes("cat");
    
            prefixes.add("extra");
    
            assertEquals(Arrays.asList("c", "ca", "cat", "extra"), prefixes);
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> ALL_PREFIXES.all_prefixes(null));
        }

    @Test
        public void test_cohere_0() {
            // Normal case
            List<String> expected = List.of("a", "ab", "abc");
            assertEquals(expected, ALL_PREFIXES.all_prefixes("abc"));
    
            // Boundary value: empty string
            expected = List.of();
            assertEquals(expected, ALL_PREFIXES.all_prefixes(""));
    
            // Edge case: single character string
            expected = List.of("a");
            assertEquals(expected, ALL_PREFIXES.all_prefixes("a"));
    
            // Edge case: string with special characters
            expected = List.of("a", "ab", "abc", "abcd", "abcde");
            assertEquals(expected, ALL_PREFIXES.all_prefixes("abcde"));
    
            // Negative case: null input
            assertThrows(NullPointerException.class, () -> ALL_PREFIXES.all_prefixes(null));
        }
}
