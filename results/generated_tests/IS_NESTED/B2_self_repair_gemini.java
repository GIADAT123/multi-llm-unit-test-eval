package humaneval;

import humaneval.correct.IS_NESTED;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_NESTEDTest {

    @Test
    public void testBasicNested() {
        // 'is_nested("[[]]") ➞ True'
        assertTrue(IS_NESTED.is_nested("[[]]"));
    }

    @Test
    public void testUnbalancedOrSingleValidPairs() {
        // 'is_nested("[]]]]]]][[[[[]") ➞ False'
        assertFalse(IS_NESTED.is_nested("[]]]]]]][[[[[]"));
    }

    @Test
    public void testMultipleUnnestedPairs() {
        // 'is_nested("[][]") ➞ False'
        assertFalse(IS_NESTED.is_nested("[][]"));
    }

    @Test
    public void testSinglePair() {
        // 'is_nested("[]") ➞ False'
        assertFalse(IS_NESTED.is_nested("[]"));
    }

    @Test
    public void testComplexNested() {
        // 'is_nested("[[][]]") ➞ True'
        assertTrue(IS_NESTED.is_nested("[[][]]"));
    }

    @Test
    public void testMultipleNestsAndExtra() {
        // 'is_nested("[[]][[") ➞ True'
        assertTrue(IS_NESTED.is_nested("[[]][["));
    }

    @Test
    public void testEmptyString() {
        // Empty string has no brackets, should be False
        assertFalse(IS_NESTED.is_nested(""));
    }
}