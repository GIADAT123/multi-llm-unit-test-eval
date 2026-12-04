package humaneval;

import humaneval.correct.MEAN_ABSOLUTE_DEVIATION;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MEAN_ABSOLUTE_DEVIATIONTest {

    @Test
    public void testStandardList() {
        List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0);
        // Mean = 2.5
        // Deviations = |1-2.5| + |2-2.5| + |3-2.5| + |4-2.5| = 1.5 + 0.5 + 0.5 + 1.5 = 4.0
        // MAD = 4.0 / 4 = 1.0
        double result = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers);
        assertEquals(1.0, result, 1e-6);
    }

    @Test
    public void testIdenticalElements() {
        List<Double> numbers = Arrays.asList(5.0, 5.0, 5.0, 5.0);
        // Mean = 5.0
        // Deviations = 0.0
        // MAD = 0.0
        double result = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers);
        assertEquals(0.0, result, 1e-6);
    }

    @Test
    public void testSingleElement() {
        List<Double> numbers = Arrays.asList(42.0);
        // Mean = 42.0
        // Deviation = 0.0
        // MAD = 0.0
        double result = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers);
        assertEquals(0.0, result, 1e-6);
    }

    @Test
    public void testNegativeNumbers() {
        List<Double> numbers = Arrays.asList(-1.0, -2.0, -3.0, -4.0);
        // Mean = -2.5
        // Deviations = |-1 - (-2.5)| + |-2 - (-2.5)| + |-3 - (-2.5)| + |-4 - (-2.5)|
        //            = 1.5 + 0.5 + 0.5 + 1.5 = 4.0
        // MAD = 4.0 / 4 = 1.0
        double result = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers);
        assertEquals(1.0, result, 1e-6);
    }

    @Test
    public void testMixedPositiveAndNegativeNumbers() {
        List<Double> numbers = Arrays.asList(-10.0, 0.0, 10.0);
        // Mean = 0.0
        // Deviations = |-10 - 0| + |0 - 0| + |10 - 0| = 10 + 0 + 10 = 20
        // MAD = 20 / 3 = 6.666666666666667
        double result = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers);
        assertEquals(20.0 / 3.0, result, 1e-6);
    }
}