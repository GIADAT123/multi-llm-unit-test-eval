package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import humaneval.correct.IS_SIMPLE_POWER;

public class IS_SIMPLE_POWERTest {

    @Test
    public void testIsSimplePower() {
        // Normal cases
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 4));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(2, 2));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(8, 2));

        // Boundary values
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 1));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 2));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(2, 1));

        // Edge cases
        assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 1));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(5, 3));

        // Negative numbers
        assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(1, -2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, -2));
    }
}