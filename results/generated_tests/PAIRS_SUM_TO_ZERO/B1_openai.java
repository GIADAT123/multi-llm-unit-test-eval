package humaneval;

import humaneval.correct.PAIRS_SUM_TO_ZERO;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PAIRS_SUM_TO_ZEROTest {

    @Test
    void returnsTrueForPositiveAndNegativePairs() {
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(3, -3)));
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(-8, 5, 8)));
    }

    @Test
    void returnsTrueForTwoZeroes() {
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(0, 0)));
    }

    @Test
    void returnsFalseForOneZero() {
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Collections.singletonList(0)));
    }

    @Test
    void returnsFalseWhenNoDistinctElementsSumToZero() {
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(1, 2, 3)));
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(-1, -2, -3)));
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(-2, 1, 4)));
    }

    @Test
    void handlesEmptyAndSingleElementLists() {
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Collections.emptyList()));
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Collections.singletonList(7)));
    }

    @Test
    void findsPairAmongRepeatedAndUnrelatedValues() {
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(4, 4, -4)));
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(Arrays.asList(6, 1, -1, 9)));
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(
                Arrays.asList(Integer.MAX_VALUE, -Integer.MAX_VALUE)));
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(
                Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE)));
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(
                Arrays.asList(Integer.MIN_VALUE, 0)));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(null));
    }
}