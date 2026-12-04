package humaneval;

import humaneval.correct.FIX_SPACES;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIX_SPACESTest {

    @Test
    public void testExampleString() {
        assertEquals("Example", FIX_SPACES.fix_spaces("Example"));
    }

    @Test
    public void testSingleSpace() {
        assertEquals("Example_1", FIX_SPACES.fix_spaces("Example 1"));
    }

    @Test
    public void testLeadingSingleSpace() {
        assertEquals("_Example_2", FIX_SPACES.fix_spaces(" Example 2"));
    }

    @Test
    public void testThreeConsecutiveSpaces() {
        assertEquals("_Example-3", FIX_SPACES.fix_spaces(" Example   3"));
    }

    @Test
    public void testNoSpaces() {
        assertEquals("HelloWorld", FIX_SPACES.fix_spaces("HelloWorld"));
    }

    @Test
    public void testOnlyOneSpace() {
        assertEquals("_", FIX_SPACES.fix_spaces(" "));
    }

    @Test
    public void testOnlyTwoSpaces() {
        assertEquals("__", FIX_SPACES.fix_spaces("  "));
    }

    @Test
    public void testOnlyThreeSpaces() {
        assertEquals("-", FIX_SPACES.fix_spaces("   "));
    }

    @Test
    public void testOnlyFourSpaces() {
        assertEquals("-", FIX_SPACES.fix_spaces("    "));
    }

    @Test
    public void testTrailingSpacesSingle() {
        assertEquals("Example_", FIX_SPACES.fix_spaces("Example "));
    }

    @Test
    public void testTrailingSpacesDouble() {
        assertEquals("Example__", FIX_SPACES.fix_spaces("Example  "));
    }

    @Test
    public void testTrailingSpacesTriple() {
        assertEquals("Example-", FIX_SPACES.fix_spaces("Example   "));
    }

    @Test
    public void testEmptyString() {
        assertEquals("", FIX_SPACES.fix_spaces(""));
    }

    @Test
    public void testBoundarySpaceCounts() {
        // Specifically targeting condition boundaries (end - start > 2 and end - start > 0)
        // With length 2 spaces -> "__"
        assertEquals("__", FIX_SPACES.fix_spaces("  "));
        // With length 3 spaces -> "-"
        assertEquals("-", FIX_SPACES.fix_spaces("   "));
        // With trailing length 2 spaces -> "a__"
        assertEquals("a__", FIX_SPACES.fix_spaces("a  "));
        // With trailing length 3 spaces -> "a-"
        assertEquals("a-", FIX_SPACES.fix_spaces("a   "));
    }
}