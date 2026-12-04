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
        // match_parens checks S1 = lst[0] + lst[1] and S2 = lst[1] + lst[0].
        // If lst = {"()(", ")"}, S1 is "()()", which is balanced -> "Yes".
        // To test when only reverse (lst[1] + lst[0]) is balanced, lst[1] + lst[0] must be balanced.
        // Let lst[0] = ")", lst[1] = "()(". Then S1 = ")(()(" (unbalanced), S2 = "()()(" (unbalanced).
        // Wait, let's look at the source implementation:
        // S1 = lst[0] + lst[1]; S2 = lst[1] + lst[0];
        // If lst[0] = ")", lst[1] = "()(", then S1 = ")(()(" (check fails), S2 = "()()(" (check fails).
        // Let's test with lst[0] = ")", lst[1] = "(" -> S1 = ")(", S2 = "()". S2 is balanced!
        assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{")", "("}));
        assertEquals("Yes", MATCH_PARENS.match_parens(new String[]{"(", ")"}));
    }

    @Test
    void returnsNoWhenNeitherConcatenationIsBalanced() {
        assertEquals("No", MATCH_PARENS.match_parens(new String[]{")", ")"}));
        assertEquals("No", MATCH_PARENS.match_parens(new String[]{"(", "("}));
        // If lst[0] = "())", lst[1] = "(", then S1 = "())(", S2 = "(())". S2 is actually balanced!
        // So let's use inputs where neither S1 nor S2 is balanced:
        assertEquals("No", MATCH_PARENS.match_parens(new String[]{"))", "(("}));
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