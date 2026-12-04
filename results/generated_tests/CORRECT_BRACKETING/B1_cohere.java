package humaneval;

import humaneval.correct.CORRECT_BRACKETING;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CORRECT_BRACKETINGTest {

    @Test
    public void testCorrectBracketing() {
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<>"));
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<<><>>"));
        assertTrue(CORRECT_BRACKETING.correct_bracketing(""));
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<><><")); // Boundary case: depth never goes negative

        assertFalse(CORRECT_BRACKETING.correct_bracketing("<"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing(">"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<<>>")); // Edge case: extra closing bracket
        assertFalse(CORRECT_BRACKETING.correct_bracketing("><<>"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing(null)); // Null input
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<<<>>>")); // Negative depth
    }
}