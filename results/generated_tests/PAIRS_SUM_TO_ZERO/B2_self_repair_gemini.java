package humaneval;

import humaneval.correct.PAIRS_SUM_TO_ZERO;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PAIRS_SUM_TO_ZEROTest {

    @Test
    public void testPairsSumToZero_NormalCaseTrue() {
        List<Integer> list = Arrays.asList(1, 3, 5, 0, -1);
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
    }

    @Test
    public void testPairsSumToZero_NormalCaseFalse() {
        List<Integer> list = Arrays.asList(1, 3, 5, 2);
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
    }

    @Test
    public void testPairsSumToZero_MultipleZeros() {
        List<Integer> list = Arrays.asList(0, 0);
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
    }

    @Test
    public void testPairsSumToZero_SingleZero() {
        List<Integer> list = Collections.singletonList(0);
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
    }

    @Test
    public void testPairsSumToZero_NegativeNumbersTrue() {
        List<Integer> list = Arrays.asList(-2, 4, 2, 5);
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
    }

    @Test
    public void testPairsSumToZero_NegativeNumbersFalse() {
        List<Integer> list = Arrays.asList(-3, -2, -1);
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
    }

    @Test
    public void testPairsSumToZero_EmptyList() {
        List<Integer> list = Collections.emptyList();
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
    }

    @Test
    public void testPairsSumToZero_DistinctElementsRequired() {
        // A single element '0' at index 0 cannot form a pair with itself (distinct elements required)
        List<Integer> list = Collections.singletonList(0);
        assertFalse(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
    }

    @Test
    public void testPairsSumToZero_PairAtExactBoundaries() {
        // Targets loop boundary conditions (e.g., list of size 2 where elements sum to zero)
        List<Integer> list = Arrays.asList(-5, 5);
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
    }

    @Test
    public void testPairsSumToZero_PairAtLastElements() {
        // Ensures inner and outer loop conditions are fully tested at the boundary of the list size
        List<Integer> list = Arrays.asList(1, 2, -10, 10);
        assertTrue(PAIRS_SUM_TO_ZERO.pairs_sum_to_zero(list));
    }
}