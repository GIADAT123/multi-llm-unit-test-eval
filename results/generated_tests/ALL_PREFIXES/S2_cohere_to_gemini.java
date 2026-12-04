package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.junit.jupiter.api.Test;

import humaneval.correct.ALL_PREFIXES;

public class ALL_PREFIXESTest {

    @Test
    public void testAllPrefixes() {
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