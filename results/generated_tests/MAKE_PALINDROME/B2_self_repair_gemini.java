package humaneval;

import humaneval.correct.MAKE_PALINDROME;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MAKE_PALINDROMETest {

    @Test
    public void testEmptyString() {
        assertEquals("", MAKE_PALINDROME.make_palindrome(""));
    }

    @Test
    public void testAlreadyPalindrome() {
        assertEquals("racecar", MAKE_PALINDROME.make_palindrome("racecar"));
        assertEquals("aba", MAKE_PALINDROME.make_palindrome("aba"));
        assertEquals("a", MAKE_PALINDROME.make_palindrome("a"));
    }

    @Test
    public void testSingleCharacterAddition() {
        assertEquals("catac", MAKE_PALINDROME.make_palindrome("cat"));
        assertEquals("xyx", MAKE_PALINDROME.make_palindrome("xy"));
    }

    @Test
    public void testMultipleCharacterAddition() {
        // For "java", the longest palindromic suffix is "ava". 
        // The remaining prefix before the suffix is "j".
        // Appending the reverse of "j" gives "javaj".
        assertEquals("javaj", MAKE_PALINDROME.make_palindrome("java"));
        
        // For "cool", the longest palindromic suffix is "ool".
        // The remaining prefix before the suffix is "c".
        // Appending the reverse of "c" gives "coolc".
        assertEquals("coolc", MAKE_PALINDROME.make_palindrome("cool"));
    }

    @Test
    public void testIsPalindromeHelper() {
        assertTrue(MAKE_PALINDROME.is_palindrome("madam"));
        assertFalse(MAKE_PALINDROME.is_palindrome("hello"));
        assertTrue(MAKE_PALINDROME.is_palindrome(""));
        assertTrue(MAKE_PALINDROME.is_palindrome("a"));
    }
}