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
        assertTrue(IS_PALINDROME.is_palindrome("A man, a plan, a canal: Panama"));
        assertTrue(IS_PALINDROME.is_palindrome("1234321"));
    }

    @Test
    public void testEmptyAndNull() {
        assertTrue(IS_PALINDROME.is_palindrome(""));
        assertFalse(IS_PALINDROME.is_palindrome(null));
    }
}