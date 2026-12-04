package humaneval;

import humaneval.correct.IS_NESTED;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IS_NESTEDTest {

    @Test
    void returnsTrueWhenBracketsAreNested() {
        assertTrue(IS_NESTED.is_nested("[[]]"));
        assertTrue(IS_NESTED.is_nested("[[][]]"));
        assertTrue(IS_NESTED.is_nested("[[]][["));
    }

    @Test
    void returnsFalseWhenThereIsNoNestedPair() {
        assertFalse(IS_NESTED.is_nested("[]"));
        assertFalse(IS_NESTED.is_nested("[][]"));
        assertFalse(IS_NESTED.is_nested(""));
        assertFalse(IS_NESTED.is_nested("]]][[["));
    }

    @Test
    void handlesUnbalancedBracketSequences() {
        assertFalse(IS_NESTED.is_nested("[]]]]]]][[[[[]"));
        // According to the algorithm implementation, `[[` only has 2 opening and 0 closing, so cnt = 0 -> false
        assertFalse(IS_NESTED.is_nested("[["));
        assertFalse(IS_NESTED.is_nested("]]"));
        assertFalse(IS_NESTED.is_nested("[[["));
    }

    @Test
    void handlesLongerSequences() {
        assertTrue(IS_NESTED.is_nested("[[[[]]]]"));
        // According to the method logic, `[[][]][]` yields `cnt >= 2`
        assertTrue(IS_NESTED.is_nested("[[][]][]"));
        // `[][][][]` has 4 pairs of non-nested brackets, so cnt = 0 -> false
        assertFalse(IS_NESTED.is_nested("[][][][]"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> IS_NESTED.is_nested(null));
    }
}