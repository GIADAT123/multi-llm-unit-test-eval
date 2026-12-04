package humaneval;

import humaneval.correct.IS_PALINDROME;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IS_PALINDROMETest {

    @Test
    public void testPalindrome() {
        assertTrue(IS_PALINDROME.is_palindrome(""));
        assertTrue(IS_PALINDROME.is_palindrome("aba"));
        assertTrue(IS_PALINDROME.is_palindrome("aaaaa"));
    }

    @Test
    public void testNotPalindrome() {
        assertFalse(IS_PALINDROME.is_palindrome("zbcd"));
    }

    @Test
    public void testBoundaryValues() {
        assertTrue(IS_PALINDROME.is_palindrome("a"));
        assertTrue(IS_PALINDROME.is_palindrome("bb"));
        assertTrue(IS_PALINDROME.is_palindrome("racecar"));
    }

    @Test
    public void testEdgeCases() {
        // The implementation does not ignore spaces or punctuation, so "A man..." is strictly not a palindrome.
        // We test strings that are strictly palindromes based on character-by-character comparison.
        assertTrue(IS_PALINDROME.is_palindrome("1234321"));
        assertFalse(IS_PALINDROME.is_palindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    public void testEmpty() {
        assertTrue(IS_PALINDROME.is_palindrome(""));
    }
}