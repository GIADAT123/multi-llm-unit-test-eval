package humaneval;

import humaneval.correct.PAIRS_SUM_TO_ZERO;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PAIRS_SUM_TO_ZEROTest {

    @Test
    public void testPairsSumToZero() {
        PAIRS_SUM_TO_ZERO pairsSumToZero = new PAIRS_SUM_TO_ZERO();
        
        // Normal case: Two elements sum to zero
        List<Integer> list1 = Arrays.asList(1, -1);
        assertTrue(pairsSumToZero.pairs_sum_to_zero(list1));
        
        // Boundary value: Single element list
        List<Integer> list2 = Collections.singletonList(0);
        assertTrue(pairsSumToZero.pairs_sum_to_zero(list2));
        
        // Edge case: Large list with no pairs summing to zero
        List<Integer> list3 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        assertFalse(pairsSumToZero.pairs_sum_to_zero(list3));
        
        // Edge case: Negative numbers
        List<Integer> list4 = Arrays.asList(-1, 1, -2, 2, -3, 3);
        assertTrue(pairsSumToZero.pairs_sum_to_zero(list4));
        
        // Empty list
        List<Integer> emptyList = Collections.emptyList();
        assertFalse(pairsSumToZero.pairs_sum_to_zero(emptyList));
        
        // Null input
        List<Integer> nullList = null;
        assertFalse(pairsSumToZero.pairs_sum_to_zero(nullList));
    }
}