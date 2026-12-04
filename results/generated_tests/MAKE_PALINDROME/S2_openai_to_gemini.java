package humaneval;

import humaneval.correct.MAKE_PALINDROME;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MAKE_PALINDROMETest {

    @Test
    void isPalindromeRecognizesPalindromes() {
        assertTrue(MAKE_PALINDROME.is_palindrome(""));
        assertTrue(MAKE_PALINDROME.is_palindrome("a"));
        assertTrue(MAKE_PALINDROME.is_palindrome("abba"));
        assertTrue(MAKE_PALINDROME.is_palindrome("racecar"));
    }

    @Test
    void isPalindromeRejectsNonPalindromes() {
        assertFalse(MAKE_PALINDROME.is_palindrome("ab"));
        assertFalse(MAKE_PALINDROME.is_palindrome("hello"));
        assertFalse(MAKE_PALINDROME.is_palindrome("abcbaX"));
    }

    @Test
    void makePalindromeHandlesEmptyAndSingleCharacterStrings() {
        assertEquals("", MAKE_PALINDROME.make_palindrome(""));
        assertEquals("x", MAKE_PALINDROME.make_palindrome("x"));
    }

    @Test
    void makePalindromeLeavesPalindromesUnchanged() {
        assertEquals("abba", MAKE_PALINDROME.make_palindrome("abba"));
        assertEquals("racecar", MAKE_PALINDROME.make_palindrome("racecar"));
    }

    @Test
    void makePalindromeAppendsTheFewestCharactersNeeded() {
        // "aba" is already a palindrome, so making it a palindrome requires appending 0 characters.
        assertEquals("aba", MAKE_PALINDROME.make_palindrome("aba"));
        assertEquals("abacaba", MAKE_PALINDROME.make_palindrome("abac"));
        assertEquals("abcdcba", MAKE_PALINDROME.make_palindrome("abcd"));
        assertEquals("aacecaa", MAKE_PALINDROME.make_palindrome("aacec"));
    }

    @Test
    void makePalindromeHandlesRepeatedCharacters() {
        // "aaa" is already a palindrome, so making it a palindrome requires appending 0 characters.
        assertEquals("aaa", MAKE_PALINDROME.make_palindrome("aaa"));
        assertEquals("aabaa", MAKE_PALINDROME.make_palindrome("aab"));
    }

    @Test
    void nullInputsAreNotSupported() {
        assertThrows(NullPointerException.class,
                () -> MAKE_PALINDROME.is_palindrome(null));
        assertThrows(NullPointerException.class,
                () -> MAKE_PALINDROME.make_palindrome(null));
    }
}