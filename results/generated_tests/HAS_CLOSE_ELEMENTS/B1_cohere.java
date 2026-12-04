package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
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
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        double threshold = 5.0;
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold));
    }

    @Test
    public void testHasCloseElements_EmptyInput() {
        List<Double> numbers = Arrays.asList();
        double threshold = 1.0;
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold));
    }

    @Test
    public void testHasCloseElements_NullInput() {
        List<Double> numbers = null;
        double threshold = 1.0;
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold));
    }

    @Test
    public void testHasCloseElements_NegativeNumbers() {
        List<Double> numbers = Arrays.asList(-1.0, -2.0, -3.0, -4.0, -5.0);
        double threshold = 1.5;
        assertTrue(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, threshold));
    }
}