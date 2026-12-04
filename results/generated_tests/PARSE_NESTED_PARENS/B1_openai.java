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
        assertEquals(Arrays.asList(0),
                PARSE_NESTED_PARENS.parse_nested_parens(""));
        assertEquals(Arrays.asList(0),
                PARSE_NESTED_PARENS.parse_nested_parens(" "));
        assertEquals(Arrays.asList(1, 0, 1),
                PARSE_NESTED_PARENS.parse_nested_parens("()  ()"));
    }

    @Test
    void handlesUnbalancedInputByTrackingMaximumOpeningDepth() {
        assertEquals(Arrays.asList(2),
                PARSE_NESTED_PARENS.parse_nested_parens("(()"));
        assertEquals(Arrays.asList(1),
                PARSE_NESTED_PARENS.parse_nested_parens(")("));
        assertEquals(Arrays.asList(0),
                PARSE_NESTED_PARENS.parse_nested_parens("))"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> PARSE_NESTED_PARENS.parse_nested_parens(null));
    }
}