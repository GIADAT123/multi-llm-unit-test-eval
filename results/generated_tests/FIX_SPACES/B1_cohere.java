package humaneval;

import humaneval.correct.FIX_SPACES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FIX_SPACESTest {

    @Test
    void testFixSpaces() {
        assertEquals("Example", FIX_SPACES.fix_spaces("Example"));
        assertEquals("Example_1", FIX_SPACES.fix_spaces("Example 1"));
        assertEquals("_Example_2", FIX_SPACES.fix_spaces(" Example 2"));
        assertEquals("_Example-3", FIX_SPACES.fix_spaces(" Example   3"));
        assertEquals("Example-4", FIX_SPACES.fix_spaces("Example   4"));
        assertEquals("Example-5", FIX_SPACES.fix_spaces("Example    5"));
        assertEquals("Example-6", FIX_SPACES.fix_spaces("Example     6"));
        assertEquals("Example-7", FIX_SPACES.fix_spaces("Example      7"));
        assertEquals("Example-8", FIX_SPACES.fix_spaces("Example       8"));
        assertEquals("Example-9", FIX_SPACES.fix_spaces("Example        9"));
        assertEquals("Example-10", FIX_SPACES.fix_spaces("Example         10"));

        assertEquals("", FIX_SPACES.fix_spaces(""));
        assertEquals("-", FIX_SPACES.fix_spaces("   "));
        assertEquals("-", FIX_SPACES.fix_spaces("     "));
        assertEquals("-", FIX_SPACES.fix_spaces("         "));

        assertNull(FIX_SPACES.fix_spaces(null));
    }
}