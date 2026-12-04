package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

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

        // Boundary values: min and max values
        double[] input2 = {Double.MIN_VALUE, Double.MAX_VALUE};
        double[] expected2 = {0.0, 1.0};
        double[] actual2 = RESCALE_TO_UNIT.rescale_to_unit(input2);
        assertArrayEquals(expected2, actual2, 1e-9);

        // Edge case: single element array
        double[] input3 = {10.0};
        double[] expected3 = {1.0};
        double[] actual3 = RESCALE_TO_UNIT.rescale_to_unit(input3);
        assertArrayEquals(expected3, actual3, 1e-9);

        // Negative numbers
        double[] input4 = {-5.0, -3.0, -1.0, 0.0, 2.0};
        double[] expected4 = {0.0, 0.25, 0.5, 0.5, 1.0};
        double[] actual4 = RESCALE_TO_UNIT.rescale_to_unit(input4);
        assertArrayEquals(expected4, actual4, 1e-9);

        // Empty input
        double[] input5 = {};
        double[] expected5 = {};
        double[] actual5 = RESCALE_TO_UNIT.rescale_to_unit(input5);
        assertArrayEquals(expected5, actual5, 1e-9);

        // Null input
        double[] input6 = null;
        assertEquals(null, RESCALE_TO_UNIT.rescale_to_unit(input6));
    }
}