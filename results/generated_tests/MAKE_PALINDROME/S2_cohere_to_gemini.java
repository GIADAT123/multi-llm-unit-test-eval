package humaneval;

import humaneval.correct.MAKE_PALINDROME;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MAKE_PALINDROMETest {

    @Test
    public void testIsPalindrome() {
        assertTrue(MAKE_PALINDROME.is_palindrome("racecar"));
        assertFalse(MAKE_PALINDROME.is_palindrome("hello"));
        assertTrue(MAKE_PALINDROME.is_palindrome(""));
        assertTrue(MAKE_PALINDROME.is_palindrome("a"));
        assertFalse(MAKE_PALINDROME.is_palindrome("ab"));
    }

    @Test
    public void testMakePalindrome() {
        assertEquals("racecar", MAKE_PALINDROME.make_palindrome("racecar"));
        assertEquals("hellolleh", MAKE_PALINDROME.make_palindrome("hello"));
        assertEquals("", MAKE_PALINDROME.make_palindrome(""));
        assertEquals("a", MAKE_PALINDROME.make_palindrome("a"));
        assertEquals("level", MAKE_PALINDROME.make_palindrome("level"));
        assertEquals("catac", MAKE_PALINDROME.make_palindrome("cat"));
    }
}