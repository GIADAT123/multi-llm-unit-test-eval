package humaneval;

import humaneval.correct.FIND_CLOSEST_ELEMENTS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FIND_CLOSEST_ELEMENTSTest {

    @Test
    void testFindClosestElements() {
        // Normal case with positive numbers
        double[] numbers = {1.0, 2.0, 3.0, 4.0, 5.0};
        double[] expected = {1.0, 2.0};
        double[] actual = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
        assertArrayEquals(expected, actual, 0.0001);

        // Boundary value case with a single number
        numbers = new double[] {1.0};
        expected = new double[] {1.0, 1.0};
        actual = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
        assertArrayEquals(expected, actual, 0.0001);

        // Edge case with negative numbers
        numbers = new double[] {-1.0, -2.0, -3.0, -4.0, -5.0};
        expected = new double[] {-1.0, -2.0};
        actual = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
        assertArrayEquals(expected, actual, 0.0001);

        // Empty input
        numbers = new double[0];
        expected = new double[2];
        actual = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
        assertArrayEquals(expected, actual, 0.0001);

        // Null input
        numbers = null;
        assertThrows(NullPointerException.class, () -> FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers));
    }
}