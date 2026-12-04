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
    }

    @Test
    public void testMakePalindrome() {
        assertEquals(MAKE_PALINDROME.make_palindrome("racecar"), "racecar");
        assertEquals(MAKE_PALINDROME.make_palindrome("hello"), "helloolléh");
        assertEquals(MAKE_PALINDROME.make_palindrome(""), "");
        assertEquals(MAKE_PALINDROME.make_palindrome("a"), "a");
        assertEquals(MAKE_PALINDROME.make_palindrome("level"), "level");
        assertEquals(MAKE_PALINDROME.make_palindrome("A man, a plan, a canal: Panama"), "A man, a plan, a canal: Panamaaman, a plan, a canal, Pana");
    }
}