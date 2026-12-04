package humaneval;

import humaneval.correct.TRIPLES_SUM_TO_ZERO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TRIPLES_SUM_TO_ZEROTest {

    @Test
    public void testTriplesSumToZero() {
        // Normal case
        int[] numbers = {1, 3, -2, 1};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));

        // Boundary value
        numbers = new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));

        // Edge case: Single element list
        numbers = new int[] {1};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));

        // Edge case: Two elements list
        numbers = new int[] {1, 2};
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));

        // Edge case: Negative numbers
        numbers = new int[] {-1, -3, 2, -1};
        assertTrue(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));

        // Empty list
        numbers = new int[0];
        assertFalse(TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));

        // Null input
        numbers = null;
        assertThrows(NullPointerException.class, () -> TRIPLES_SUM_TO_ZERO.triples_sum_to_zero(numbers));
    }
}