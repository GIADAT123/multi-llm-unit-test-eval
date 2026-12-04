package humaneval;

import humaneval.correct.BELOW_THRESHOLD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BELOW_THRESHOLDTest {

    @Test
    public void testBelowThreshold() {
        // Normal case
        int[] list = {1, 2, 3, 4};
        int threshold = 5;
        assertTrue(BELOW_THRESHOLD.below_threshold(list, threshold));

        // Boundary value
        list = new int[] {100};
        threshold = 100;
        assertTrue(BELOW_THRESHOLD.below_threshold(list, threshold));

        // Edge case: empty list
        list = new int[0];
        threshold = 10;
        assertTrue(BELOW_THRESHOLD.below_threshold(list, threshold));

        // Edge case: list with only one element above threshold
        list = new int[] {1, 2, 11};
        threshold = 10;
        assertFalse(BELOW_THRESHOLD.below_threshold(list, threshold));

        // Negative numbers
        list = new int[] {-1, -2, -3};
        threshold = 0;
        assertTrue(BELOW_THRESHOLD.below_threshold(list, threshold));

        // Negative threshold
        list = new int[] {1, 2, 3};
        threshold = -5;
        assertTrue(BELOW_THRESHOLD.below_threshold(list, threshold));
    }
}