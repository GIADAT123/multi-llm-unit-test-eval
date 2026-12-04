package humaneval;

import humaneval.correct.TRIPLES_SUM_TO_ZERO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TRIPLES_SUM_TO_ZEROTest {

    @Test
    void returnsTrueWhenThreeDistinctElementsSumToZero() {
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1, 3, -2, 1}));
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{2, 4, -5, 3, 9, 7}));
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{-1, 0, 1}));
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{-5, -2, 7}));
    }

    @Test
    void returnsFalseWhenNoThreeElementsSumToZero() {
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1, 3, 5, 0}));
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1, 2, 3, 7}));
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1}));
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1, 2}));
    }

    @Test
    void handlesEmptyAndRepeatedValues() {
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{}));
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{0, 0, 0}));
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{0, 0, 1}));
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(new int[]{1, -1}));
    }

    @Test
    void handlesBoundaryIntegerValues() {
        // Integer.MAX_VALUE + Integer.MIN_VALUE + 1 overflows or evaluates correctly without summing to zero by accident of standard arithmetic
        // Let's test specific safe boundary values where arithmetic doesn't silently wrap around to zero unexpectedly.
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(
                new int[]{Integer.MAX_VALUE, 1, 2}));
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(
                new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}));
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(
                new int[]{5, -2, -3}));
    }

    @Test
    void rejectsNullInput() {
        assertThrows(NullPointerException.class,
                () -> TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(null));
    }
}