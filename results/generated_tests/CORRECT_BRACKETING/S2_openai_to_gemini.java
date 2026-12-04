package humaneval;

import humaneval.correct.CORRECT_BRACKETING;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CORRECT_BRACKETINGTest {

    @Test
    void acceptsBalancedBracketStrings() {
        assertTrue(CORRECT_BRACKETING.correct_bracketing(""));
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<>"));
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<<><>>"));
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<<<<>>>>"));
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<><><>"));
    }

    @Test
    void rejectsUnbalancedBracketStrings() {
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<<"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing("<>>"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing("><<>"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing("><"));
    }

    @Test
    void rejectsStringsThatCloseBeforeOpening() {
        assertFalse(CORRECT_BRACKETING.correct_bracketing(">"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing("><"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing("><>"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing(">>"));
    }

    @Test
    void treatsAnyNonOpeningCharacterAsAClosingBracket() {
        assertFalse(CORRECT_BRACKETING.correct_bracketing("x"));
        assertTrue(CORRECT_BRACKETING.correct_bracketing("<x"));
        assertFalse(CORRECT_BRACKETING.correct_bracketing("x<"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> CORRECT_BRACKETING.correct_bracketing(null));
    }
}