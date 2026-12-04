package humaneval;

import humaneval.correct.BELOW_ZERO;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BELOW_ZEROTest {

    @Test
    public void testBelowZero() {
        BELOW_ZERO belowZero = new BELOW_ZERO();

        // Normal case: Balance goes below zero
        List<Integer> operations1 = Arrays.asList(1, -2, 3, -4);
        assertTrue(belowZero.below_zero(operations1));

        // Boundary value: Balance is exactly zero
        List<Integer> operations2 = Arrays.asList(1, -1);
        assertFalse(belowZero.below_zero(operations2));

        // Edge case: Single operation that makes balance negative
        List<Integer> operations3 = Arrays.asList(-1);
        assertTrue(belowZero.below_zero(operations3));

        // Edge case: Multiple operations, balance never goes below zero
        List<Integer> operations4 = Arrays.asList(1, 2, 3);
        assertFalse(belowZero.below_zero(operations4));

        // Empty input
        List<Integer> emptyList = Arrays.asList();
        assertFalse(belowZero.below_zero(emptyList));

        // Null input should throw NullPointerException based on implementation
        List<Integer> nullList = null;
        assertThrows(NullPointerException.class, () -> {
            belowZero.below_zero(nullList);
        });
    }
}