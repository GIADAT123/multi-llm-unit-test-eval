package humaneval;

import humaneval.correct.REVERSE_DELETE;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class REVERSE_DELETETest {

    @Test
    void removesCharactersAndChecksPalindromeForExamples() {
        assertResult("bcd", false, REVERSE_DELETE.reverse_delete("abcde", "ae"));
        assertResult("acdef", false, REVERSE_DELETE.reverse_delete("abcdef", "b"));
        assertResult("cdedc", true, REVERSE_DELETE.reverse_delete("abcdedcba", "ab"));
    }

    @Test
    void preservesStringWhenNoCharactersAreRemoved() {
        assertResult("racecar", true, REVERSE_DELETE.reverse_delete("racecar", "xyz"));
        assertResult("hello", false, REVERSE_DELETE.reverse_delete("hello", "xyz"));
    }

    @Test
    void removesEveryMatchingCharacter() {
        assertResult("", true, REVERSE_DELETE.reverse_delete("aaaa", "a"));
        assertResult("", true, REVERSE_DELETE.reverse_delete("abc", "cba"));
    }

    @Test
    void handlesEmptyStrings() {
        assertResult("", true, REVERSE_DELETE.reverse_delete("", ""));
        assertResult("abc", false, REVERSE_DELETE.reverse_delete("abc", ""));
        assertResult("", true, REVERSE_DELETE.reverse_delete("", "abc"));
    }

    @Test
    void handlesSingleCharacterResults() {
        assertResult("x", true, REVERSE_DELETE.reverse_delete("axb", "ab"));
        assertResult("a", true, REVERSE_DELETE.reverse_delete("a", ""));
    }

    @Test
    void removesCharactersByExactCharacterMatch() {
        assertResult("A", true, REVERSE_DELETE.reverse_delete("Aa", "a"));
        assertResult("b", true, REVERSE_DELETE.reverse_delete("a-b", "a-"));
    }

    @Test
    void handlesRepeatedCharactersAndPalindromeResults() {
        assertResult("abccba", true, REVERSE_DELETE.reverse_delete("axbcxcba", "x"));
        // Fixed expected output: "ababb" with 'a' removed becomes "bbb"
        assertResult("bbb", false, REVERSE_DELETE.reverse_delete("ababb", "a"));
    }

    @Test
    void returnsAListContainingTheStringAndBoolean() {
        ArrayList<Object> result = REVERSE_DELETE.reverse_delete("aba", "");

        assertEquals(2, result.size());
        assertInstanceOf(String.class, result.get(0));
        assertInstanceOf(Boolean.class, result.get(1));
        assertEquals("aba", result.get(0));
        assertEquals(Boolean.TRUE, result.get(1));
    }

    private static void assertResult(String expectedString, boolean expectedPalindrome,
                                     ArrayList<Object> actual) {
        assertNotNull(actual);
        assertEquals(2, actual.size());
        assertEquals(expectedString, actual.get(0));
        assertEquals(expectedPalindrome, actual.get(1));
    }
}