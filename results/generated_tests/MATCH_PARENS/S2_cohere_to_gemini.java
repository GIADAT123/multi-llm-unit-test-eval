package humaneval;

import humaneval.correct.MATCH_PARENS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MATCH_PARENSTest {

    @Test
    void testMatchParens_ValidOrder() {
        String[] input = {"()(", ")"};
        String expected = "Yes";
        String actual = MATCH_PARENS.match_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    void testMatchParens_InvalidOrder() {
        String[] input = {")", ")"};
        String expected = "No";
        String actual = MATCH_PARENS.match_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    void testMatchParens_EmptyStrings() {
        String[] input = {"", ""};
        String expected = "Yes";
        String actual = MATCH_PARENS.match_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    void testMatchParens_BoundaryValues() {
        String[] input = {"((", "))"};
        String expected = "Yes";
        String actual = MATCH_PARENS.match_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    void testMatchParens_EdgeCase_Unbalanced() {
        String[] input = {"((", ")"};
        String expected = "No";
        String actual = MATCH_PARENS.match_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    void testMatchParens_RequiresS2Order() {
        // S1 = lst[0] + lst[1] = ")(" (invalid)
        // S2 = lst[1] + lst[0] = "()" (valid)
        // This ensures the second branch `check(S2)` is fully exercised when `check(S1)` is false.
        String[] input = {")", "("};
        String expected = "Yes";
        String actual = MATCH_PARENS.match_parens(input);
        assertEquals(expected, actual);
    }

    @Test
    void testMatchParens_CheckNegateConditionals() {
        // Specifically targets line 22 (`if(s.charAt(i) == '(')`) by ensuring 
        // that both '(' and ')' are independently tested to kill the NegateConditionalsMutator.
        assertTrue(MATCH_PARENS.check("()"));
        assertFalse(MATCH_PARENS.check(")("));
    }
}