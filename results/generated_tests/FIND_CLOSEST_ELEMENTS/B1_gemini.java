package humaneval;

import humaneval.correct.FIND_CLOSEST_ELEMENTS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIND_CLOSEST_ELEMENTSTest {

    @Test
    public void testFindClosestElementsBasic() {
        double[] numbers = {1.0, 2.0, 3.9, 4.0, 5.0, 2.2};
        double[] result = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
        assertArrayEquals(new double[]{3.9, 4.0}, result, 1e-6);
    }

    @Test
    public void testFindClosestElementsNegativeNumbers() {
        double[] numbers = {-10.0, -5.0, -4.5, 2.0, 10.0};
        double[] result = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
        assertArrayEquals(new double[]{-5.0, -4.5}, result, 1e-6);
    }

    @Test
    public void testFindClosestElementsOrderIndependent() {
        // Elements should be returned in ascending order (result[0] <= result[1])
        double[] numbers = {5.0, 1.0, 4.0, 2.0};
        double[] result = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
        assertArrayEquals(new double[]{1.0, 2.0}, result, 1e-6);
    }

    @Test
    public void testFindClosestElementsDuplicates() {
        double[] numbers = {1.5, 2.0, 2.0, 3.5};
        double[] result = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
        assertArrayEquals(new double[]{2.0, 2.0}, result, 1e-6);
    }

    @Test
    public void testFindClosestElementsSmallArray() {
        // Minimum length assumed by method logic to be at least 2 elements
        double[] numbers = {10.5, 5.2};
        double[] result = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
        assertArrayEquals(new double[]{5.2, 10.5}, result, 1e-6);
    }
}