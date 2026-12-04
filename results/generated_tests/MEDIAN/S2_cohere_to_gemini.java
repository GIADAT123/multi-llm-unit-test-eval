package humaneval;

import humaneval.correct.MEDIAN;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MEDIANTest {

    @Test
    public void testMedianOddLength() {
        int[] list = {3, 1, 2, 4, 5};
        double expected = 3.0;
        double actual = MEDIAN.median(list);
        assertEquals(expected, actual);
    }

    @Test
    public void testMedianEvenLength() {
        // Sorted order of {-10, 4, 6, 1000, 10, 20} is:
        // {-10, 4, 6, 10, 20, 1000}
        // Middle elements are 6 and 10.
        // Median = (6 + 10) / 2.0 = 8.0.
        int[] list = {-10, 4, 6, 1000, 10, 20};
        double expected = 8.0;
        double actual = MEDIAN.median(list);
        assertEquals(expected, actual);
    }

    @Test
    public void testMedianWithNegativeNumbers() {
        // Sorted order of {-5, -10, -3, -2} is:
        // {-10, -5, -3, -2}
        // Middle elements are -5 and -3.
        // Median = (-5 + -3) / 2.0 = -4.0.
        int[] list = {-5, -10, -3, -2};
        double expected = -4.0;
        double actual = MEDIAN.median(list);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleElementList() {
        int[] list = {42};
        double expected = 42.0;
        double actual = MEDIAN.median(list);
        assertEquals(expected, actual);
    }
}