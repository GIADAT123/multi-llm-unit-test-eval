package humaneval;

import humaneval.correct.CYCPATTERN_CHECK;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CYCPATTERN_CHECKTest {

    @Test
    void testCycpatternCheck() {
        // Provided examples from problem description
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("abcd", "abd"));
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("hello", "ell"));
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("whassup", "psus"));
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("abab", "baa"));
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("efef", "eeff"));
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("himenss", "simen"));

        // Additional thorough test cases
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("a", "a"));
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("a", "ab"));
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("hello", "hello"));
        assertTrue(CYCPATTERN_CHECK.cycpattern_check("abcde", "cdeab"));
        assertFalse(CYCPATTERN_CHECK.cycpattern_check("abcde", "edcba"));

        // Null inputs throwing NullPointerException based on implementation behavior
        assertThrows(NullPointerException.class, () -> CYCPATTERN_CHECK.cycpattern_check(null, "ell"));
        assertThrows(NullPointerException.class, () -> CYCPATTERN_CHECK.cycpattern_check("hello", null));
        assertThrows(NullPointerException.class, () -> CYCPATTERN_CHECK.cycpattern_check(null, null));
    }
}