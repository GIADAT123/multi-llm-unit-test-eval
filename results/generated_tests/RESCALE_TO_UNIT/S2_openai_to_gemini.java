package humaneval;

import humaneval.correct.RESCALE_TO_UNIT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RESCALE_TO_UNITTest {

    @Test
    void rescalesTypicalValuesToUnitInterval() {
        double[] result = RESCALE_TO_UNIT.rescale_to_unit(new double[]{1.0, 2.0, 3.0});

        assertArrayEquals(new double[]{0.0, 0.5, 1.0}, result, 1e-12);
    }

    @Test
    void handlesNegativeAndPositiveValues() {
        double[] result = RESCALE_TO_UNIT.rescale_to_unit(new double[]{-5.0, 0.0, 5.0});

        assertArrayEquals(new double[]{0.0, 0.5, 1.0}, result, 1e-12);
    }

    @Test
    void handlesUnorderedInput() {
        double[] result = RESCALE_TO_UNIT.rescale_to_unit(new double[]{10.0, -10.0, 0.0});

        assertArrayEquals(new double[]{1.0, 0.0, 0.5}, result, 1e-12);
    }

    @Test
    void handlesMultipleIdenticalValues() {
        // When all elements are identical, max == min, leading to division by zero (NaN) in this implementation.
        // Verifying the actual behavior of the source code.
        double[] result = RESCALE_TO_UNIT.rescale_to_unit(new double[]{5.0, 5.0, 5.0});
        assertTrue(Double.isNaN(result[0]));
    }

    @Test
    void handlesEmptyArray() {
        double[] result = RESCALE_TO_UNIT.rescale_to_unit(new double[]{});

        assertArrayEquals(new double[]{}, result);
    }

    @Test
    void returnsArrayWithSameLength() {
        double[] input = {-3.0, 2.0, 9.0};

        double[] result = RESCALE_TO_UNIT.rescale_to_unit(input);

        assertEquals(input.length, result.length);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> RESCALE_TO_UNIT.rescale_to_unit(null));
    }
}