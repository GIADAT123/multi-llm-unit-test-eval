package humaneval;

import humaneval.correct.FIND_CLOSEST_ELEMENTS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FIND_CLOSEST_ELEMENTSTest {

    @Test
    void testFindClosestElements() {
        // Normal case with positive numbers
        double[] numbers1 = {1.0, 2.0, 3.0, 4.0, 5.0};
        double[] expected1 = {1.0, 2.0};
        double[] actual1 = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers1);
        assertArrayEquals(expected1, actual1, 0.0001);

        // Boundary value case with fewer than 2 numbers (single number)
        double[] numbers2 = new double[] {1.0};
        double[] expected2 = new double[] {0.0, 0.0}; // result array default values initialized to 0.0
        double[] actual2 = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers2);
        assertArrayEquals(expected2, actual2, 0.0001);

        // Edge case with negative numbers
        double[] numbers3 = new double[] {-1.0, -2.0, -3.0, -4.0, -5.0};
        double[] expected3 = new double[] {-2.0, -1.0}; // -2.0 is smaller than -1.0, sorted order
        double[] actual3 = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers3);
        assertArrayEquals(expected3, actual3, 0.0001);

        // Empty input
        double[] numbers4 = new double[0];
        double[] expected4 = new double[2];
        double[] actual4 = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers4);
        assertArrayEquals(expected4, actual4, 0.0001);

        // Duplicate elements with very close distance
        double[] numbers5 = new double[] {1.0, 2.0, 1.0001, 5.0};
        double[] expected5 = new double[] {1.0, 1.0001};
        double[] actual5 = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers5);
        assertArrayEquals(expected5, actual5, 0.0001);

        // Null input
        assertThrows(NullPointerException.class, () -> FIND_CLOSEST_ELEMENTS.find_closest_elements(null));
    }
}