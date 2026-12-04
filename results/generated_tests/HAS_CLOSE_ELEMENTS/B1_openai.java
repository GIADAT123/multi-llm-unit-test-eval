package humaneval;

import humaneval.correct.HAS_CLOSE_ELEMENTS;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class HAS_CLOSE_ELEMENTSTest {

    @Test
    void returnsTrueWhenA pairIsCloserThanThreshold() {
        List<Double> numbers = Arrays.asList(1.0, 1.5, 3.0);
        assertTrue(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, 0.6));
    }

    @Test
    void returnsFalseWhenNoPairIsCloserThanThreshold() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 4.0);
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, 0.5));
    }

    @Test
    void distanceEqualToThresholdIsNotClose() {
        List<Double> numbers = Arrays.asList(1.0, 2.0);
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, 1.0));
    }

    @Test
    void distanceJustBelowThresholdIsClose() {
        List<Double> numbers = Arrays.asList(1.0, 2.0);
        assertTrue(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, 1.000001));
    }

    @Test
    void handlesNegativeNumbers() {
        List<Double> numbers = Arrays.asList(-5.0, -4.8, 2.0);
        assertTrue(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, 0.3));
    }

    @Test
    void comparesNumbersAcrossZero() {
        List<Double> numbers = Arrays.asList(-0.1, 0.1);
        assertTrue(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, 0.3));
    }

    @Test
    void emptyListReturnsFalse() {
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(Collections.emptyList(), 1.0));
    }

    @Test
    void singleElementListReturnsFalse() {
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(Collections.singletonList(1.0), 1.0));
    }

    @Test
    void zeroThresholdReturnsFalseForDistinctElements() {
        List<Double> numbers = Arrays.asList(1.0, 1.0);
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, 0.0));
    }

    @Test
    void negativeThresholdReturnsFalse() {
        List<Double> numbers = Arrays.asList(1.0, 1.0);
        assertFalse(HAS_CLOSE_ELEMENTS.has_close_elements(numbers, -1.0));
    }

    @Test
    void nullListThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> HAS_CLOSE_ELEMENTS.has_close_elements(null, 1.0));
    }
}