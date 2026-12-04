package humaneval;

import humaneval.correct.IS_PALINDROME;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IS_PALINDROMETest {

    @Test
    void recognizesEmptyStringAsPalindrome() {
        assertTrue(IS_PALINDROME.is_palindrome(""));
    }

    @Test
    void recognizesSingleCharacterAsPalindrome() {
        assertTrue(IS_PALINDROME.is_palindrome("a"));
    }

    @Test
    void recognizesPalindromes() {
        assertTrue(IS_PALINDROME.is_palindrome("aba"));
        assertTrue(IS_PALINDROME.is_palindrome("aaaaa"));
        assertTrue(IS_PALINDROME.is_palindrome("abba"));
        assertTrue(IS_PALINDROME.is_palindrome("abccba"));
    }

    @Test
    void rejectsNonPalindromes() {
        assertFalse(IS_PALINDROME.is_palindrome("zbcd"));
        assertFalse(IS_PALINDROME.is_palindrome("ab"));
        assertFalse(IS_PALINDROME.is_palindrome("abca"));
    }

    @Test
    void comparesCharactersExactly() {
        assertFalse(IS_PALINDROME.is_palindrome("Aa"));
        assertFalse(IS_PALINDROME.is_palindrome("Aba"));
        // "AbaA": index 0 is 'A', index 3 is 'A' (match), index 1 is 'b', index 2 is 'a' (mismatch: b != a)
        // Therefore, "AbaA" is NOT a palindrome under exact character matching.
        assertFalse(IS_PALINDROME.is_palindrome("AbaA"));
        assertTrue(IS_PALINDROME.is_palindrome("ABBA"));
    }

    @Test
    void treatsWhitespaceAsOrdinaryCharacters() {
        assertTrue(IS_PALINDROME.is_palindrome("a a"));
        assertFalse(IS_PALINDROME.is_palindrome("a b"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> IS_PALINDROME.is_palindrome(null));
    }
}