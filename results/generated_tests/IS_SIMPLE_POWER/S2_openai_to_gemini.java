package humaneval;

import humaneval.correct.IS_SIMPLE_POWER;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IS_SIMPLE_POWERTest {

    @Test
    void recognizesDocumentedPowers() {
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 4));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(2, 2));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(8, 2));
    }

    @Test
    void rejectsDocumentedNonPowers() {
        assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 1));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(5, 3));
    }

    @Test
    void handlesOneAndZero() {
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 1));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(0, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(0, 1));
    }

    @Test
    void handlesNegativeInputs() {
        assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(-8, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(2, -2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, -1));
    }

    @Test
    void recognizesPowersWithLargerBases() {
        assertTrue(IS_SIMPLE_POWER.is_simple_power(9, 3));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(27, 3));
        assertTrue(IS_SIMPLE_POWER.is_simple_power(16, 4));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(10, 3));
    }

    @Test
    void handlesEdgeCasesAndBoundaryValues() {
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, Integer.MAX_VALUE));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(Integer.MAX_VALUE, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(Integer.MIN_VALUE, 2));
        // Base 1 with x != 1
        assertFalse(IS_SIMPLE_POWER.is_simple_power(2, 1));
        // Base 0 cases
        assertFalse(IS_SIMPLE_POWER.is_simple_power(0, 0));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(1, 0));
    }
}