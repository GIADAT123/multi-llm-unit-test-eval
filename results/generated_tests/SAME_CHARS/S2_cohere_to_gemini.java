package humaneval;

import humaneval.correct.SAME_CHARS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SAME_CHARSTest {

    @Test
    public void testSameChars() {
        // Normal case
        assertTrue(SAME_CHARS.same_chars("eabcdzzzz", "dddzzzzzzzddeddabc"));
        assertTrue(SAME_CHARS.same_chars("abcd", "dddddddabc"));
        assertTrue(SAME_CHARS.same_chars("dddddddabc", "abcd"));

        // Edge case: different characters
        assertFalse(SAME_CHARS.same_chars("eabcd", "dddddddabc"));
        assertFalse(SAME_CHARS.same_chars("abcd", "dddddddabce"));

        // Edge case: different lengths
        assertFalse(SAME_CHARS.same_chars("eabcdzzzz", "dddzzzzzzzddddabc"));

        // Boundary value: empty strings
        assertTrue(SAME_CHARS.same_chars("", ""));

        // Boundary value: null inputs
        assertThrows(NullPointerException.class, () -> SAME_CHARS.same_chars(null, "abc"));
        assertThrows(NullPointerException.class, () -> SAME_CHARS.same_chars("abc", null));
    }
}