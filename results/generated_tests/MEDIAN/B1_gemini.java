package humaneval;

import humaneval.correct.MEDIAN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MEDIANTest {

    @Test
    public void testMedianOddLength() {
        int[] input = {3, 1, 2, 4, 5};
        assertEquals(3.0, MEDIAN.median(input), 0.0001);
    }

    @Test
    public void testMedianEvenLength() {
        int[] input = {-10, 4, 6, 1000, 10, 20};
        assertEquals(15.0, MEDIAN.median(input), 0.0001);
    }

    @Test
    public void testMedianSingleElement() {
        int[] input = {42};
        assertEquals(42.0, MEDIAN.median(input), 0.0001);
    }

    @Test
    public void testMedianTwoElements() {
        int[] input = {10, 20};
        assertEquals(15.0, MEDIAN.median(input), 0.0001);
    }

    @Test
    public void testMedianAlreadySorted() {
        int[] input = {1, 2, 3, 4, 5, 6};
        assertEquals(3.5, MEDIAN.median(input), 0.0001);
    }

    @Test
    public void testMedianReverseSorted() {
        int[] input = {6, 5, 4, 3, 2, 1};
        assertEquals(3.5, MEDIAN.median(input), 0.0001);
    }

    @Test
    public void testMedianWithNegativesOnly() {
        int[] input = {-5, -1, -3, -4, -2};
        assertEquals(-3.0, MEDIAN.median(input), 0.0001);
    }
}