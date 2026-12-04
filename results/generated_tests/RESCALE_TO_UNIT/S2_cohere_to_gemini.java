package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import humaneval.correct.RESCALE_TO_UNIT;
import org.junit.jupiter.api.Test;

public class RESCALE_TO_UNITTest {

    @Test
    public void testRescaleToUnit() {
        // Normal case with positive numbers
        double[] input1 = {1.0, 2.0, 3.0, 4.0, 5.0};
        double[] expected1 = {0.0, 0.25, 0.5, 0.75, 1.0};
        double[] actual1 = RESCALE_TO_UNIT.rescale_to_unit(input1);
        assertArrayEquals(expected1, actual1, 1e-9);

        // Negative numbers
        double[] input4 = {-5.0, -3.0, -1.0, 0.0, 2.0};
        // min = -5.0, max = 2.0, range = 7.0
        // -5 -> 0.0, -3 -> 2/7 (~0.2857), -1 -> 4/7 (~0.5714), 0 -> 5/7 (~0.7143), 2 -> 1.0
        double[] expected4 = {0.0, 2.0 / 7.0, 4.0 / 7.0, 5.0 / 7.0, 1.0};
        double[] actual4 = RESCALE_TO_UNIT.rescale_to_unit(input4);
        assertArrayEquals(expected4, actual4, 1e-9);

        // Empty input
        double[] input5 = {};
        double[] expected5 = {};
        double[] actual5 = RESCALE_TO_UNIT.rescale_to_unit(input5);
        assertArrayEquals(expected5, actual5, 1e-9);

        // Null input
        double[] input6 = null;
        assertNull(RESCALE_TO_UNIT.rescale_to_unit(input6));
    }

    @Test
    public void testSingleElementArray() {
        // Edge case: single element array results in division by zero (min == max), producing NaN per standard implementation
        double[] input3 = {10.0};
        double[] actual3 = RESCALE_TO_UNIT.rescale_to_unit(input3);
        // The implementation computes (10.0 - 10.0) / (10.0 - 10.0) -> 0.0 / 0.0 -> NaN
        assertArrayEquals(new double[] { Double.NaN }, actual3, 1e-9);
    }
}