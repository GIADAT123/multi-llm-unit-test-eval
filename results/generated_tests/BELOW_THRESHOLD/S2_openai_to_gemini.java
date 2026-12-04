package humaneval;

import humaneval.correct.BELOW_THRESHOLD;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BELOW_THRESHOLDTest {

    @Test
    void allNumbersBelowThresholdReturnsTrue() {
        assertTrue(BELOW_THRESHOLD.below_threshold(new int[]{1, 2, 4, 10}, 100));
    }

    @Test
    void numberAtOrAboveThresholdReturnsFalse() {
        assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{1, 20, 4, 10}, 5));
        assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{5}, 5));
        assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{6}, 5));
    }

    @Test
    void valuesImmediatelyBelowThresholdReturnTrue() {
        assertTrue(BELOW_THRESHOLD.below_threshold(new int[]{4}, 5));
    }

    @Test
    void handlesNegativeNumbers() {
        assertTrue(BELOW_THRESHOLD.below_threshold(new int[]{-10, -5, -1}, 0));
        assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{-10, 0, -1}, 0));
        assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{-10, 2, -1}, 0));
    }

    @Test
    void emptyArrayReturnsTrue() {
        assertTrue(BELOW_THRESHOLD.below_threshold(new int[]{}, 0));
    }

    @Test
    void nullArrayThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> BELOW_THRESHOLD.below_threshold(null, 0));
    }

    @Test
    void handlesExtremeIntegerValues() {
        assertTrue(BELOW_THRESHOLD.below_threshold(new int[]{Integer.MIN_VALUE}, Integer.MAX_VALUE));
        assertFalse(BELOW_THRESHOLD.below_threshold(new int[]{Integer.MAX_VALUE}, Integer.MAX_VALUE));
    }
}