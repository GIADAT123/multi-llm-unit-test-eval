package humaneval;

import humaneval.correct.SORT_ARRAY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SORT_ARRAYTest {

    @Test
    public void testEmptyArray() {
        int[] input = new int[] {};
        int[] result = SORT_ARRAY.sort_array(input);
        assertNotNull(result);
        assertEquals(0, result.length);
    }

    @Test
    public void testSingleElementArray() {
        int[] input = new int[] { 5 };
        int[] result = SORT_ARRAY.sort_array(input);
        assertArrayEquals(new int[] { 5 }, result);
    }

    @Test
    public void testAscendingSortOddSum() {
        // [2, 4, 3, 0, 1, 5]
        // First sorted would be: min=0, max=5. Sum = 5 (odd) -> Ascending order
        int[] input = new int[] { 2, 4, 3, 0, 1, 5 };
        int[] result = SORT_ARRAY.sort_array(input);
        assertArrayEquals(new int[] { 0, 1, 2, 3, 4, 5 }, result);
    }

    @Test
    public void testDescendingSortEvenSum() {
        // [2, 4, 3, 0, 1, 5, 6]
        // First sorted would be: min=0, max=6. Sum = 6 (even) -> Descending order
        int[] input = new int[] { 2, 4, 3, 0, 1, 5, 6 };
        int[] result = SORT_ARRAY.sort_array(input);
        assertArrayEquals(new int[] { 6, 5, 4, 3, 2, 1, 0 }, result);
    }

    @Test
    public void testTwoElementsOddSum() {
        // min=1, max=4, sum=5 (odd) -> Ascending
        int[] input = new int[] { 4, 1 };
        int[] result = SORT_ARRAY.sort_array(input);
        assertArrayEquals(new int[] { 1, 4 }, result);
    }

    @Test
    public void testTwoElementsEvenSum() {
        // min=1, max=3, sum=4 (even) -> Descending
        int[] input = new int[] { 1, 3 };
        int[] result = SORT_ARRAY.sort_array(input);
        assertArrayEquals(new int[] { 3, 1 }, result);
    }
}