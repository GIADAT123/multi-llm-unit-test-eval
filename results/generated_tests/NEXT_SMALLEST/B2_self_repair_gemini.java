package humaneval;

import humaneval.correct.NEXT_SMALLEST;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NEXT_SMALLESTTest {

    @Test
    public void testStandardListOrdered() {
        int[] input = {1, 2, 3, 4, 5};
        assertEquals(2, NEXT_SMALLEST.next_smallest(input));
    }

    @Test
    public void testStandardListUnordered() {
        int[] input = {5, 1, 4, 3, 2};
        assertEquals(2, NEXT_SMALLEST.next_smallest(input));
    }

    @Test
    public void testEmptyList() {
        int[] input = {};
        assertNull(NEXT_SMALLEST.next_smallest(input));
    }

    @Test
    public void testAllElementsIdentical() {
        int[] input = {1, 1};
        assertNull(NEXT_SMALLEST.next_smallest(input));
    }

    @Test
    public void testSingleElementList() {
        int[] input = {42};
        assertNull(NEXT_SMALLEST.next_smallest(input));
    }

    @Test
    public void testListWithDuplicates() {
        int[] input = {5, 1, 1, 3, 2, 2, 4};
        assertEquals(2, NEXT_SMALLEST.next_smallest(input));
    }

    @Test
    public void testNegativeNumbers() {
        int[] input = {-5, -1, -3, -2, -4};
        assertEquals(-4, NEXT_SMALLEST.next_smallest(input));
    }
}