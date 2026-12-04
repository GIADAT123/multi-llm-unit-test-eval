package humaneval;

import humaneval.correct.HAS_CLOSE_ELEMENTS;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HAS_CLOSE_ELEMENTSTest {

    @Test
    public void testHasCloseElementsNormalTrue() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.9, 4.0, 5.0, 2.2);
        double threshold = 0.3;
        boolean result = HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold);
        assertTrue(result, "Should return true because 3.9 and 4.0 have a distance of 0.1, which is less than 0.3");
    }

    @Test
    public void testHasCloseElementsNormalFalse() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 5.9, 4.0, 5.0);
        double threshold = 0.3;
        boolean result = HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold);
        assertFalse(result, "Should return false because no two elements are closer than 0.3");
    }

    @Test
    public void testHasCloseElementsExactThresholdBoundary() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 2.5, 4.0);
        double threshold = 0.5;
        // Distance between 2.0 and 2.5 is exactly 0.5. Since the condition is distance < threshold, 0.5 < 0.5 is false.
        boolean result = HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold);
        assertFalse(result, "Should return false when distance equals the threshold strictly (0.5 < 0.5 is false)");
    }

    @Test
    public void testHasCloseElementsJustBelowThreshold() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 2.49, 4.0);
        double threshold = 0.5;
        // Distance between 2.0 and 2.49 is 0.49, which is < 0.5
        boolean result = HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold);
        assertTrue(result, "Should return true when distance is strictly less than threshold");
    }

    @Test
    public void testHasCloseElementsJustAboveThreshold() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 2.51, 4.0);
        double threshold = 0.5;
        // Distance between 2.0 and 2.51 is 0.51, which is NOT < 0.5
        boolean result = HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold);
        assertFalse(result, "Should return false when distance is strictly greater than threshold");
    }

    @Test
    public void testHasCloseElementsWithNegativeNumbers() {
        List<Double> numbers = Arrays.asList(-1.0, -2.0, -2.1, 4.0);
        double threshold = 0.2;
        // Distance between -2.0 and -2.1 is |-2.0 - (-2.1)| = 0.1, which is < 0.2
        boolean result = HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold);
        assertTrue(result, "Should correctly handle negative numbers and return true for close elements");
    }

    @Test
    public void testHasCloseElementsEmptyList() {
        List<Double> numbers = Collections.emptyList();
        double threshold = 0.5;
        boolean result = HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold);
        assertFalse(result, "Should return false for an empty list");
    }

    @Test
    public void testHasCloseElementsSingleElementList() {
        List<Double> numbers = Collections.singletonList(1.0);
        double threshold = 0.5;
        boolean result = HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold);
        assertFalse(result, "Should return false for a list with only one element");
    }
}