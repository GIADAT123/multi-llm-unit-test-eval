package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import humaneval.correct.IS_NESTED;

public class IS_NESTEDTest {

    @Test
    public void testIsNestedTrue() {
        assertTrue(IS_NESTED.is_nested("[[]]"));
        assertTrue(IS_NESTED.is_nested("[[][]]"));
        assertTrue(IS_NESTED.is_nested("[[]][["));
        assertTrue(IS_NESTED.is_nested("[[[]]]"));
        assertTrue(IS_NESTED.is_nested("[[[]]][[[[]]]"));
    }

    @Test
    public void testIsNestedFalse() {
        assertFalse(IS_NESTED.is_nested("[]]]]]]][[[[[]"));
        assertFalse(IS_NESTED.is_nested("[][]"));
        assertFalse(IS_NESTED.is_nested("[]"));
        assertFalse(IS_NESTED.is_nested(""));
    }

    @Test
    public void testIsNestedNullInput() {
        assertThrows(NullPointerException.class, () -> {
            IS_NESTED.is_nested(null);
        });
    }
}