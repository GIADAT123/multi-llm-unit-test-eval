package humaneval;

import humaneval.correct.CORRECT_BRACKETING;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CORRECT_BRACKETINGTest {

    @Test
    public void testSingleOpeningBracket() {
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<"));
    }

    @Test
    public void testSimpleCorrectPair() {
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<>"));
    }

    @Test
    public void testComplexCorrectBracketing() {
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<<><>>"));
    }

    @Test
    public void testIncorrectInitialClosingBracket() {
        assertFalse(CORRECT_BRACKETING.correct_bracketing("><<>"));
    }

    @Test
    public void testUnbalancedExtraClosingBracket() {
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<>>"));
    }

    @Test
    public void testEmptyString() {
        // An empty string has 0 depth and is balanced
        assertTrue(CORRECT_BRACKETING.correct_bracketing(""));
    }

    @Test
    public void testMultipleUnbalancedPairs() {
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<><><"));
    }
}