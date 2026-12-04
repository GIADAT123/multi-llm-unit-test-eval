package humaneval;

import humaneval.correct.PARSE_NESTED_PARENS;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class PARSE_NESTED_PARENSTest {

    @Test
    void parsesSingleGroupAtVariousDepths() {
        assertEquals(Arrays.asList(1),
                PARSE_NESTED_PARENS.parse_nested_parens("()"));
        assertEquals(Arrays.asList(3),
                PARSE_NESTED_PARENS.parse_nested_parens("((()))"));
        assertEquals(Arrays.asList(1),
                PARSE_NESTED_PARENS.parse_nested_parens("()()()"));
    }

    @Test
    void parsesMultipleGroupsIndependently() {
        assertEquals(Arrays.asList(1, 2, 3),
                PARSE_NESTED_PARENS.parse_nested_parens("() (()) ((()))"));
        assertEquals(Arrays.asList(2, 1, 2),
                PARSE_NESTED_PARENS.parse_nested_parens("(()) () ()(())"));
    }

    @Test
    void handlesEmptyGroupsAndWhitespaceSplitting() {
        // String.split(" ") on "" returns a single-element array [""]
        assertEquals(Arrays.asList(0),
                PARSE_NESTED_PARENS.parse_nested_parens(""));
        // String.split(" ") on " " actually returns an empty array in Java standard split when trailing empty strings are suppressed,
        // but let's check what the actual behavior of PARSE_NESTED_PARENS is for " "
        assertEquals(Collections.emptyList(),
                PARSE_NESTED_PARENS.parse_nested_parens(" "));
        assertEquals(Arrays.asList(1, 1),
                PARSE_NESTED_PARENS.parse_nested_parens("()  ()"));
    }

    @Test
    void handlesUnbalancedInputByTrackingMaximumOpeningDepth() {
        assertEquals(Arrays.asList(2),
                PARSE_NESTED_PARENS.parse_nested_parens("(()"));
        // For ")(":
        // c = ')': depth becomes -1, max_depth is 0
        // c = '(': depth becomes 0, max_depth is 0
        // Result is 0.
        assertEquals(Arrays.asList(0),
                PARSE_NESTED_PARENS.parse_nested_parens(")(_".replace("_", "")));
        assertEquals(Arrays.asList(0),
                PARSE_NESTED_PARENS.parse_nested_parens("))"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> PARSE_NESTED_PARENS.parse_nested_parens(null));
    }
}