package humaneval;

import humaneval.correct.MEAN_ABSOLUTE_DEVIATION;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MEAN_ABSOLUTE_DEVIATIONTest {

    @Test
    public void testMeanAbsoluteDeviation() {
        // Normal case with positive numbers
        List<Double> positiveNumbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        double expectedPositive = 1.4;
        double actualPositive = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(positiveNumbers);
        assertEquals(expectedPositive, actualPositive, 0.001);

        // Normal case with negative numbers
        List<Double> negativeNumbers = Arrays.asList(-1.0, -2.0, -3.0, -4.0, -5.0);
        double expectedNegative = 1.4;
        double actualNegative = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(negativeNumbers);
        assertEquals(expectedNegative, actualNegative, 0.001);

        // Boundary value: single number
        List<Double> singleNumber = Arrays.asList(5.0);
        double expectedSingle = 0.0;
        double actualSingle = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(singleNumber);
        assertEquals(expectedSingle, actualSingle, 0.001);

        // Edge case: empty list
        List<Double> emptyList = Arrays.asList();
        assertThrows(ArithmeticException.class, () -> MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(emptyList));

        // Edge case: null input
        assertThrows(NullPointerException.class, () -> MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(null));
    }
}