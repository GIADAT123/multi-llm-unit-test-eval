package humaneval;

import humaneval.correct.BELOW_THRESHOLD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BELOW_THRESHOLDTest {

    @Test
    public void testNormalCaseTrue() {
        int[] l = {1, 2, 4, 10};
        int t = 100;
        assertTrue(BELOW_THRESHOLD.below_threshold(l, t));
    }

    @Test
    public void testNormalCaseFalse() {
        int[] l = {1, 20, 4, 10};
        int t = 5;
        assertFalse(BELOW_THRESHOLD.below_threshold(l, t));
    }

    @Test
    public void testExactBoundaryValue() {
        // Element is equal to threshold (should return false since it's not strictly below)
        int[] l = {5};
        int t = 5;
        assertFalse(BELOW_THRESHOLD.below_threshold(l, t));
    }

    @Test
    public void testJustBelowBoundary() {
        int[] l = {4};
        int t = 5;
        assertTrue(BELOW_THRESHOLD.below_threshold(l, t));
    }

    @Test
    public void testEmptyArray() {
        int[] l = {};
        int t = 10;
        assertTrue(BELOW_THRESHOLD.below_threshold(l, t));
    }

    @Test
    public void testNegativeNumbersTrue() {
        int[] l = {-10, -5, -1};
        int t = 0;
        assertTrue(BELOW_THRESHOLD.below_threshold(l, t));
    }

    @Test
    public void testNegativeNumbersFalse() {
        int[] l = {-10, -5, 0};
        int t = -2;
        assertFalse(BELOW_THRESHOLD.below_threshold(l, t));
    }
}