package humaneval;

import humaneval.correct.MEAN_ABSOLUTE_DEVIATION;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MEAN_ABSOLUTE_DEVIATIONTest {

    @Test
    void computesDeviationForTypicalValues() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        assertEquals(1.2, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 1e-12);
    }

    @Test
    void computesDeviationForValuesWithFractionalMean() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 4.0);
        assertEquals(10.0 / 9.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 1e-12);
    }

    @Test
    void returnsZeroForSingleValue() {
        assertEquals(0.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(
                Collections.singletonList(7.5)), 0.0);
    }

    @Test
    void returnsZeroForIdenticalValues() {
        List<Double> numbers = Arrays.asList(-3.0, -3.0, -3.0);
        assertEquals(0.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 0.0);
    }

    @Test
    void handlesNegativeAndMixedValues() {
        List<Double> numbers = Arrays.asList(-5.0, -1.0, 3.0);
        assertEquals(32.0 / 9.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 1e-12);
    }

    @Test
    void handlesZeroAndNegativeValues() {
        List<Double> numbers = Arrays.asList(-2.0, 0.0, 2.0);
        assertEquals(4.0 / 3.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 1e-12);
    }

    @Test
    void handlesLargeValues() {
        List<Double> numbers = Arrays.asList(1.0e12, 1.0e12 + 2.0, 1.0e12 + 4.0);
        assertEquals(4.0 / 3.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 1e-9);
    }

    @Test
    void emptyListProducesNaN() {
        assertTrue(Double.isNaN(
                MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(Collections.emptyList())));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(null));
    }

    @Test
    void nullElementThrowsNullPointerException() {
        List<Double> numbers = Arrays.asList(1.0, null, 3.0);
        assertThrows(NullPointerException.class,
                () -> MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers));
    }
}