package humaneval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import humaneval.correct.RESCALE_TO_UNIT;

public class RESCALE_TO_UNITTest {

    @Test
    public void testStandardRescaling() {
        double[] input = {1.0, 2.0, 3.0, 4.0, 5.0};
        double[] expected = {0.0, 0.25, 0.5, 0.75, 1.0};
        double[] actual = RESCALE_TO_UNIT.rescale_to_unit(input);
        
        assertArrayEquals(expected, actual, 1e-5);
    }

    @Test
    public void testNegativeAndPositiveNumbers() {
        double[] input = {-10.0, 0.0, 10.0};
        double[] expected = {0.0, 0.5, 1.0};
        double[] actual = RESCALE_TO_UNIT.rescale_to_unit(input);
        
        assertArrayEquals(expected, actual, 1e-5);
    }

    @Test
    public void testAllNegativeNumbers() {
        double[] input = {-5.0, -3.0, -1.0};
        double[] expected = {0.0, 0.5, 1.0};
        double[] actual = RESCALE_TO_UNIT.rescale_to_unit(input);
        
        assertArrayEquals(expected, actual, 1e-5);
    }

    @Test
    public void testUnorderedNumbers() {
        double[] input = {2.5, 1.0, 5.5, 3.0};
        double[] expected = {0.3, 0.0, 1.0, 0.4};
        double[] actual = RESCALE_TO_UNIT.rescale_to_unit(input);
        
        assertArrayEquals(expected, actual, 1e-5);
    }

    @Test
    public void testTwoElements() {
        double[] input = {10.0, 20.0};
        double[] expected = {0.0, 1.0};
        double[] actual = RESCALE_TO_UNIT.rescale_to_unit(input);
        
        assertArrayEquals(expected, actual, 1e-5);
    }

    @Test
    public void testDecimalPrecision() {
        double[] input = {0.5, 1.25, 2.0};
        double[] expected = {0.0, 0.5, 1.0};
        double[] actual = RESCALE_TO_UNIT.rescale_to_unit(input);
        
        assertArrayEquals(expected, actual, 1e-5);
    }
}