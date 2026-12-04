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
    void testMatchParens_NullInput() {
        String[] input = {null, null};
        String expected = "No";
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
}