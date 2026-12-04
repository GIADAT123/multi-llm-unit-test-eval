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
        // Normal case with positive numbers: [1.0, 2.0, 3.0, 4.0]
        // sum = 10.0, mean = 2.5
        // absolute deviations: |1-2.5| + |2-2.5| + |3-2.5| + |4-2.5| = 1.5 + 0.5 + 0.5 + 1.5 = 4.0
        // deviation_sum / size = 4.0 / 4 = 1.0
        List<Double> positiveNumbers = Arrays.asList(1.0, 2.0, 3.0, 4.0);
        double expectedPositive = 1.0;
        double actualPositive = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(positiveNumbers);
        assertEquals(expectedPositive, actualPositive, 0.001);

        // Another positive numbers case: [1.0, 2.0, 3.0, 4.0, 5.0]
        // sum = 15.0, mean = 3.0
        // deviations: |-2| + |-1| + |0| + |1| + |2| = 6.0
        // 6.0 / 5 = 1.2
        List<Double> positiveNumbers2 = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
        double expectedPositive2 = 1.2;
        double actualPositive2 = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(positiveNumbers2);
        assertEquals(expectedPositive2, actualPositive2, 0.001);

        // Normal case with negative numbers
        List<Double> negativeNumbers = Arrays.asList(-1.0, -2.0, -3.0, -4.0, -5.0);
        double expectedNegative = 1.2;
        double actualNegative = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(negativeNumbers);
        assertEquals(expectedNegative, actualNegative, 0.001);

        // Boundary value: single number
        List<Double> singleNumber = Arrays.asList(5.0);
        double expectedSingle = 0.0;
        double actualSingle = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(singleNumber);
        assertEquals(expectedSingle, actualSingle, 0.001);

        // Edge case: empty list (Division by zero leads to NaN in floating point arithmetic, or throws depending on implementation)
        // Looking at source code: numbers.size() is an int, sum / numbers.size() with double sum / int size results in NaN (not ArithmeticException for double).
        List<Double> emptyList = Arrays.asList();
        double resultEmpty = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(emptyList);
        assertEquals(Double.NaN, resultEmpty, 0.001);

        // Edge case: null input
        assertThrows(NullPointerException.class, () -> MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(null));
    }
}