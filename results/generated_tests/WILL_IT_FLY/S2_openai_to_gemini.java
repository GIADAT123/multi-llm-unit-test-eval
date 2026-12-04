package humaneval;

import humaneval.correct.WILL_IT_FLY;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class WILL_IT_FLYTest {

    @Test
    void returnsTrueForBalancedListsWithinWeightLimit() {
        assertTrue(WILL_IT_FLY.will_it_fly(new int[]{3, 2, 3}, 9));
        assertTrue(WILL_IT_FLY.will_it_fly(new int[]{3}, 5));
        assertTrue(WILL_IT_FLY.will_it_fly(new int[]{1, 2, 2, 1}, 6));
    }

    @Test
    void returnsFalseForUnbalancedLists() {
        assertFalse(WILL_IT_FLY.will_it_fly(new int[]{1, 2}, 5));
        assertFalse(WILL_IT_FLY.will_it_fly(new int[]{1, 2, 3}, 100));
    }

    @Test
    void returnsFalseWhenWeightLimitIsExceeded() {
        assertFalse(WILL_IT_FLY.will_it_fly(new int[]{3, 2, 3}, 1));
        assertFalse(WILL_IT_FLY.will_it_fly(new int[]{1, 2, 2, 1}, 5));
    }

    @Test
    void acceptsWeightExactlyAtLimit() {
        assertTrue(WILL_IT_FLY.will_it_fly(new int[]{2, 1, 2}, 5));
        // Boundary condition test: sum == w exactly, explicitly targeting conditionals boundary mutant on `sum > w`
        assertTrue(WILL_IT_FLY.will_it_fly(new int[]{5}, 5));
        assertFalse(WILL_IT_FLY.will_it_fly(new int[]{6}, 5));
    }

    @Test
    void handlesEmptyAndSingletonLists() {
        assertTrue(WILL_IT_FLY.will_it_fly(new int[]{}, 0));
        assertFalse(WILL_IT_FLY.will_it_fly(new int[]{}, -1));
        assertTrue(WILL_IT_FLY.will_it_fly(new int[]{0}, 0));
        assertFalse(WILL_IT_FLY.will_it_fly(new int[]{1}, 0));
    }

    @Test
    void handlesNegativeValuesAccordingToSumAndPalindromeRules() {
        assertTrue(WILL_IT_FLY.will_it_fly(new int[]{-2, 1, -2}, -3));
        assertFalse(WILL_IT_FLY.will_it_fly(new int[]{-2, 1, -2}, -4));
        assertFalse(WILL_IT_FLY.will_it_fly(new int[]{-1, 2, -3}, 100));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> WILL_IT_FLY.will_it_fly(null, 0));
    }
}