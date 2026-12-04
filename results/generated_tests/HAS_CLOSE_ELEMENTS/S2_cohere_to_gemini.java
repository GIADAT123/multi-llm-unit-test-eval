package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

import humaneval.correct.HAS_CLOSE_ELEMENTS;

public class HAS_CLOSE_ELEMENTSTest {

    @Test
    public void testHasCloseElements_NormalCase() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        double threshold = 1.5;
        assertTrue(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold));
    }

    @Test
    public void testHasCloseElements_BoundaryValue() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        double threshold = 0.0;
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold));
    }

    @Test
    public void testHasCloseElements_EdgeCase() {
        // With numbers [1.0, 2.0, 3.0, 4.0, 5.0] and threshold 5.0, 
        // the distance between 1.0 and 5.0 is 4.0, which is strictly less than 5.0.
        // Therefore, it returns true, making threshold 0.9 or 1.0 a better false test case, 
        // or expecting true for a threshold of 5.0. Let's test with threshold 0.9 (no elements closer than 1.0)
        // or test that threshold 5.0 correctly detects elements closer than 5.0.
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        double threshold = 0.9;
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold));
    }

    @Test
    public void testHasCloseElements_ThresholdMetTrue() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        double threshold = 5.0;
        assertTrue(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold));
    }

    @Test
    public void testHasCloseElements_EmptyInput() {
        List<Double> numbers = Collections.emptyList();
        double threshold = 1.0;
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold));
    }

    @Test
    public void testHasCloseElements_NullInput() {
        List<Double> numbers = null;
        double threshold = 1.0;
        assertThrows(NullPointerException.class, () -> {
            HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold);
        });
    }

    @Test
    public void testHasCloseElements_NegativeNumbers() {
        List<Double> numbers = Arrays.asList(-1.0, -2.0, -3.0, -4.0, -5.0);
        double threshold = 1.5;
        assertTrue(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold));
    }
}