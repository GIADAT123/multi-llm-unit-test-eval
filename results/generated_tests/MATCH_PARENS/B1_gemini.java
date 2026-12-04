package humaneval;

import humaneval.correct.MATCH_PARENS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MATCH_PARENSTest {

    @Test
    void testExample1() {
        String[] input = {"()(", ")"};
        assertEquals("Yes", MATCH_PARENS.match_parens(input));
    }

    @Test
    void testExample2() {
        String[] input = {")", ")"};
        assertEquals("No", MATCH_PARENS.match_parens(input));
    }

    @Test
    void testFirstOrderBalanced() {
        // S1 = "()()" + "" -> already good
        String[] input = {"()()", ""};
        assertEquals("Yes", MATCH_PARENS.match_parens(input));
    }

    @Test
    void testSecondOrderBalanced() {
        // S2 = "" + "()()" -> already good
        String[] input = {"", "()()"};
        assertEquals("Yes", MATCH_PARENS.match_parens(input));
    }

    @Test
    void testMatchWithConcatenationOrder1() {
        // lst[0] = "(", lst[1] = ")" -> S1 = "()" -> Yes
        String[] input = {"(", ")"};
        assertEquals("Yes", MATCH_PARENS.match_parens(input));
    }

    @Test
    void testMatchWithConcatenationOrder2() {
        // lst[0] = ")", lst[1] = "(" -> S2 = "()" -> Yes
        String[] input = {")", "("};
        assertEquals("Yes", MATCH_PARENS.match_parens(input));
    }

    @Test
    void testUnbalancedBothWays() {
        // S1 = ")(", S2 = ")(" -> Neither is good
        String[] input = {")", "("}; // Wait, ")(" reversed is "()", so S2 is "()". 
        // Let's use two opens or two closes that can never balance:
        // lst = {"((", "(("} -> S1 = "(((", S2 = "(((" -> No
        String[] input2 = {"((", "(("};
        assertEquals("No", MATCH_PARENS.match_parens(input2));
    }

    @Test
    void testMoreComplexMatch() {
        // lst[0] = "(()", lst[1] = ")" -> S1 = "(())", S2 = ")(()"
        // S1 is good "(())"
        String[] input = {"(()", ")"};
        assertEquals("Yes", MATCH_PARENS.match_parens(input));
    }

    @Test
    void testEmptyStrings() {
        String[] input = {"", ""};
        assertEquals("Yes", MATCH_PARENS.match_parens(input));
    }
}