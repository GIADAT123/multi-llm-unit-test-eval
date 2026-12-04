package humaneval;

import humaneval.correct.FIX_SPACES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FIX_SPACESTest {

    @Test
    void testFixSpaces() {
        // Examples from specification
        assertEquals("Example", FIX_SPACES.fix_spaces("Example"));
        assertEquals("Example_1", FIX_SPACES.fix_spaces("Example 1"));
        assertEquals("_Example_2", FIX_SPACES.fix_spaces(" Example 2"));
        assertEquals("_Example-3", FIX_SPACES.fix_spaces(" Example   3"));

        // Additional thorough cases for various consecutive space lengths
        assertEquals("Example-4", FIX_SPACES.fix_spaces("Example   4"));
        assertEquals("Example-5", FIX_SPACES.fix_spaces("Example    5"));

        // Edge cases: empty string and pure spaces of various lengths
        assertEquals("", FIX_SPACES.fix_spaces(""));
        assertEquals("_", FIX_SPACES.fix_spaces(" "));
        assertEquals("__", FIX_SPACES.fix_spaces("  "));
        assertEquals("-", FIX_SPACES.fix_spaces("   "));
        assertEquals("-", FIX_SPACES.fix_spaces("     "));
    }
}