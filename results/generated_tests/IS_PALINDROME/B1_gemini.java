package humaneval;

import humaneval.correct.IS_PALINDROME;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_PALINDROMETest {

    @Test
    public void testEmptyString() {
        assertTrue(IS_PALINDROME.is_palindrome(""));
    }

    @Test
    public void testSingleCharacterString() {
        assertTrue(IS_PALINDROME.is_palindrome("a"));
    }

    @Test
    public void testSimplePalindrome() {
        assertTrue(IS_PALINDROME.is_palindrome("aba"));
    }

    @Test
    public void testAllSameCharactersPalindrome() {
        assertTrue(IS_PALINDROME.is_palindrome("aaaaa"));
    }

    @Test
    public void testEvenLengthPalindrome() {
        assertTrue(IS_PALINDROME.is_palindrome("abba"));
    }

    @Test
    public void testNonPalindrome() {
        assertFalse(IS_PALINDROME.is_palindrome("zbcd"));
    }

    @Test
    public void testAlmostPalindrome() {
        assertFalse(IS_PALINDROME.is_palindrome("abca"));
    }
}