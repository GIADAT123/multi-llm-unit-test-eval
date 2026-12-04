package humaneval;

import humaneval.correct.CYCPATTERN_CHECK;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CYCPATTERN_CHECKTest {

    @Test
    void testCycpatternCheck() {
        // Normal case
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("hello", "ell"));

        // Boundary value
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("abab", "baa"));

        // Edge case: empty string
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("", ""));

        // Edge case: null input
        assertThrows(NullPointerException.class, () -> CYCPATTERN_CHECK.cycpattern_check(null, "ell"));
        assertThrows(NullPointerException.class, () -> CYCPATTERN_CHECK.cycpattern_check("hello", null));

        // Negative case: no match
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("abcd", "abd"));

        // Boundary value: single character
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("a", "a"));

        // Edge case: same string
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("hello", "hello"));

        // Negative case: different lengths
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("whassup", "psus"));

        // Edge case: substring with rotation
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("himenss", "simen"));
    }
}