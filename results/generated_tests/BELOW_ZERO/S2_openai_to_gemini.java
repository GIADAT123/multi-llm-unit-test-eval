package humaneval;

import humaneval.correct.BELOW_ZERO;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BELOW_ZEROTest {

    @Test
    void returnsFalseWhenBalanceNeverFallsBelowZero() {
        assertFalse(BELOW_ZERO.below_zero(Arrays.asList(1, 2, 3)));
        assertFalse(BELOW_ZERO.below_zero(Arrays.asList(5, -2, -3)));
        assertFalse(BELOW_ZERO.below_zero(Arrays.asList(0, 0, 0)));
    }

    @Test
    void returnsTrueWhenBalanceFallsBelowZero() {
        assertTrue(BELOW_ZERO.below_zero(Arrays.asList(-1)));
        assertTrue(BELOW_ZERO.below_zero(Arrays.asList(3, -4)));
        assertTrue(BELOW_ZERO.below_zero(Arrays.asList(2, -1, -2, 5)));
    }

    @Test
    void reachingZeroDoesNotCountAsBelowZero() {
        assertFalse(BELOW_ZERO.below_zero(Arrays.asList(4, -4)));
        assertTrue(BELOW_ZERO.below_zero(Arrays.asList(4, -4, -1)));
    }

    @Test
    void handlesEmptyAndSingleElementInputs() {
        assertFalse(BELOW_ZERO.below_zero(Collections.emptyList()));
        assertFalse(BELOW_ZERO.below_zero(Arrays.asList(0)));
        assertFalse(BELOW_ZERO.below_zero(Arrays.asList(7)));
        assertTrue(BELOW_ZERO.below_zero(Arrays.asList(-7)));
    }

    @Test
    void handlesLargeIntegerOperationsAndCumulativeBalance() {
        // Adding two Integer.MAX_VALUE values overflows standard 32-bit signed integers,
        // wrapping around to a negative number, which correctly triggers below_zero under integer overflow.
        assertTrue(BELOW_ZERO.below_zero(Arrays.asList(Integer.MAX_VALUE, Integer.MAX_VALUE)));
        assertTrue(BELOW_ZERO.below_zero(Arrays.asList(Integer.MIN_VALUE)));
        assertFalse(BELOW_ZERO.below_zero(Arrays.asList(100, 200, 300)));
    }

    @Test
    void nullInputIsNotSupported() {
        assertThrows(NullPointerException.class, () -> BELOW_ZERO.below_zero(null));
    }

    @Test
    void nullElementIsNotSupported() {
        List<Integer> operations = Arrays.asList(1, null);
        assertThrows(NullPointerException.class, () -> BELOW_ZERO.below_zero(operations));
    }
}