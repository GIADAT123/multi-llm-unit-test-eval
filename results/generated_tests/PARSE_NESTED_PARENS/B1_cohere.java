package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import humaneval.correct.PARSE_NESTED_PARENS;

public class PARSE_NESTED_PARENSTest {

    @Test
    public void testParseNestedParens() {
        PARSE_NESTED_PARENS parser = new PARSE_NESTED_PARENS();

        // Normal cases
        assertEquals(Arrays.asList(1), parser.parse_nested_parens("()"));
        assertEquals(Arrays.asList(2), parser.parse_nested_parens("(())"));
        assertEquals(Arrays.asList(3), parser.parse_nested_parens("(()())"));
        assertEquals(Arrays.asList(1, 2, 3), parser.parse_nested_parens("() () ()"));

        // Boundary values
        assertEquals(Arrays.asList(0), parser.parse_nested_parens(""));
        assertEquals(Arrays.asList(1), parser.parse_nested_parens("()()"));
        assertEquals(Arrays.asList(1), parser.parse_nested_parens("()()()"));

        // Edge cases
        assertEquals(Arrays.asList(1), parser.parse_nested_parens("(()"));
        assertEquals(Arrays.asList(1), parser.parse_nested_parens("())"));
        assertEquals(Arrays.asList(1), parser.parse_nested_parens("(()())()"));

        // Empty/null inputs
        assertEquals(Arrays.asList(), parser.parse_nested_parens(null));
        assertEquals(Arrays.asList(), parser.parse_nested_parens(""));

        // Negative numbers
        assertEquals(Arrays.asList(1), parser.parse_nested_parens("(-)"));
        assertEquals(Arrays.asList(1), parser.parse_nested_parens("(-)(-)"));
    }
}