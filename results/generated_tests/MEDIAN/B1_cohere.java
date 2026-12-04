package humaneval;

import humaneval.correct.MEDIAN;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MEDIANTest {

    @Test
    public void testMedianOddLength() {
        int[] list = {3, 1, 2, 4, 5};
        double expected = 3;
        double actual = MEDIAN.median(list);
        assertEquals(expected, actual);
    }

    @Test
    public void testMedianEvenLength() {
        int[] list = {-10, 4, 6, 1000, 10, 20};
        double expected = 15.0;
        double actual = MEDIAN.median(list);
        assertEquals(expected, actual);
    }

    @Test
    public void testMedianWithNegativeNumbers() {
        int[] list = {-5, -10, -3, -2};
        double expected = -3;
        double actual = MEDIAN.median(list);
        assertEquals(expected, actual);
    }

    @Test
    public void testMedianWithEmptyList() {
        int[] list = {};
        double expected = 0;
        double actual = MEDIAN.median(list);
        assertEquals(expected, actual);
    }

    @Test
    public void testMedianWithNullInput() {
        int[] list = null;
        double expected = 0;
        double actual = MEDIAN.median(list);
        assertEquals(expected, actual);
    }
}