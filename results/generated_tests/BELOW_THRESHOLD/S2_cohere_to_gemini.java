package humaneval;

import humaneval.correct.BELOW_THRESHOLD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BELOW_THRESHOLDTest {

    @Test
    public void testBelowThreshold() {
        // Normal case: all elements are strictly below threshold
        int[] list = {1, 2, 3, 4};
        int threshold = 5;
        assertTrue(BELOW_THRESHOLD.below_threshold(list, threshold));

        // Boundary value: elements equal to threshold should return false (since condition is l[i] >= t)
        list = new int[] {100};
        threshold = 100;
        assertFalse(BELOW_THRESHOLD.below_threshold(list, threshold));

        // Edge case: empty list should return true
        list = new int[0];
        threshold = 10;
        assertTrue(BELOW_THRESHOLD.below_threshold(list, threshold));

        // Edge case: list with an element greater than or equal to threshold
        list = new int[] {1, 2, 11};
        threshold = 10;
        assertFalse(BELOW_THRESHOLD.below_threshold(list, threshold));

        // Negative numbers with threshold 0
        list = new int[] {-1, -2, -3};
        threshold = 0;
        assertTrue(BELOW_THRESHOLD.below_threshold(list, threshold));

        // Positive numbers with negative threshold (none should be below threshold)
        list = new int[] {1, 2, 3};
        threshold = -5;
        assertFalse(BELOW_THRESHOLD.below_threshold(list, threshold));
    }
}