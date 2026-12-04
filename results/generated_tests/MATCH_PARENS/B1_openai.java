package humaneval;

import humaneval.correct.MATCH_PARENS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MATCH_PARENSTest {

    @Test
    void returnsYesWhenFirstConcatenationIsBalanced() {
        assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{"()(", ")"}));
        assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{"()", "()"}));
    }

    @Test
    void returnsYesWhenOnlyReverseConcatenationIsBalanced() {
        assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{")", "()("}));
        assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{")(", "()"}));
    }

    @Test
    void returnsNoWhenNeitherConcatenationIsBalanced() {
        assertEquals("No", MATCH_PARENS.match_parens(new String[]{")", ")"}));
        assertEquals("No", MATCH_PARENS.match_parens(new String[]{"(", "("}));
        assertEquals("No", MATCH_PARENS.match_parens(new String[]{"())", "("}));
    }

    @Test
    void handlesEmptyStrings() {
        assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{"", ""}));
        assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{"", "()"}));
        assertEquals("No", MATCH_PARENS.match_parens(new String[]{"", "("}));
    }

    @Test
    void checkValidatesBalancedParentheses() {
        assertTrue(MATCH_PARENS.check(""));
        assertTrue(MATCH_PARENS.check("()"));
        assertTrue(MATCH_PARENS.check("(())()"));
        assertTrue(MATCH_PARENS.check("()()"));
    }

    @Test
    void checkRejectsUnbalancedOrPrematurelyClosedParentheses() {
        assertFalse(MATCH_PARENS.check("())"));
        assertFalse(MATCH_PARENS.check(")("));
        assertFalse(MATCH_PARENS.check("("));
        assertFalse(MATCH_PARENS.check(")"));
    }
}