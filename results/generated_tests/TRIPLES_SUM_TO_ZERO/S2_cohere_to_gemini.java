package humaneval;

import humaneval.correct.TRIPLES_SUM_TO_ZERO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TRIPLES_SUM_TO_ZEROTest {

    @Test
    public void testTriplesSumToZero() {
        // Normal case: True condition from docstring ([1, 3, -2, 1])
        int[] numbers1 = {1, 3, -2, 1};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers1));

        // Normal case: False condition from docstring ([1, 3, 5, 0])
        int[] numbers2 = {1, 3, 5, 0};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers2));

        // Normal case: False condition from docstring ([1, 2, 3, 7])
        int[] numbers3 = {1, 2, 3, 7};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers3));

        // Normal case: True condition from docstring ([2, 4, -5, 3, 9, 7])
        int[] numbers4 = {2, 4, -5, 3, 9, 7};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers4));

        // Boundary value: Larger array without triplet sum zero
        int[] numbers5 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers5));

        // Edge case: Single element list from docstring ([1])
        int[] numbers6 = {1};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers6));

        // Edge case: Two elements list
        int[] numbers7 = {1, 2};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers7));

        // Edge case: Negative numbers summing to zero
        int[] numbers8 = {-1, -3, 2, -1};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers8));

        // Empty list
        int[] numbers9 = new int[0];
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers9));

        // Null input
        int[] numbersNull = null;
        assertThrows(NullPointerException.class, () -> TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbersNull));
    }
}