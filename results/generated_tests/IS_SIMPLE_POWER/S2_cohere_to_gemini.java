package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import humaneval.correct.IS_SIMPLE_POWER;

public class IS_SIMPLE_POWERTest {

    @Test
    public void testIsSimplePower() {
        // Normal cases from problem description
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 4));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(2, 2));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(8, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 1));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(5, 3));

        // Boundary values and specific implementation checks
        // n == 1 cases
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 1));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(2, 1)); // 2 cannot be reached by 1^int

        // x == 1 cases with different bases
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 2));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 10));

        // Additional power validation cases
        assertTrue(IS_SIMPLE_POWER.is_simple_power(27, 3));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(16, 4));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(15, 4));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(26, 3));

        // Negative numbers and edge cases
        assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(1, -2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, -2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(0, 2));
    }
}