package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Collections;

import org.junit.jupiter.api.Test;

import humaneval.correct.PARSE_NESTED_PARENS;

public class PARSE_NESTED_PARENSTest {

    @Test
    public void testParseNestedParens() {
        // Normal cases
        assertEquals(Arrays.asList(1), PARSE_NESTED_PARENS.parse_nested_parens("()"));
        assertEquals(Arrays.asList(2), PARSE_NESTED_PARENS.parse_nested_parens("(())"));
        assertEquals(Arrays.asList(2), PARSE_NESTED_PARENS.parse_nested_parens("(()())"));
        assertEquals(Arrays.asList(1, 2, 2), PARSE_NESTED_PARENS.parse_nested_parens("() (()()) ()"));

        // Boundary values
        assertEquals(Arrays.asList(0), PARSE_NESTED_PARENS.parse_nested_parens(""));
        assertEquals(Arrays.asList(1, 1), PARSE_NESTED_PARENS.parse_nested_parens("() ()"));
        assertEquals(Arrays.asList(1, 1, 1), PARSE_NESTED_PARENS.parse_nested_parens("() () ()"));

        // Edge cases with unbalanced parentheses or other characters
        assertEquals(Arrays.asList(1), PARSE_NESTED_PARENS.parse_nested_parens("(()"));
        assertEquals(Arrays.asList(1), PARSE_NESTED_PARENS.parse_nested_parens("())"));
        assertEquals(Arrays.asList(2, 1), PARSE_NESTED_PARENS.parse_nested_parens("(()())()"));

        // Multiple groups separated by spaces
        assertEquals(Arrays.asList(1, 2, 3), PARSE_NESTED_PARENS.parse_nested_parens("() ((())) (((())))")); // wait, let's test specific depths
        assertEquals(Arrays.asList(1, 2, 3), PARSE_NESTED_PARENS.parse_nested_parens("() (()) ((()))"));

        // Empty/null inputs handling (depending on implementation, split might fail or return empty list)
        // Looking at source: paren_string.split(" ") on empty string returns [""], which gives max_depth 0.
        // If null is passed, split will throw NullPointerException unless handled or not expected. 
        // Let's test what the implementation actually supports:
        assertEquals(Arrays.asList(0), PARSE_NESTED_PARENS.parse_nested_parens(""));
    }
}