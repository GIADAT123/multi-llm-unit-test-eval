package humaneval;

import humaneval.correct.SMALLEST_CHANGE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SMALLEST_CHANGETest {

    @Test
    public void testNormalCase() {
        int[] arr = {1, 2, 3, 5, 4, 7, 9, 6};
        int expected = 4;
        int actual = SMALLEST_CHANGE.smallest_change(arr);
        assertEquals(expected, actual);
    }

    @Test
    public void testPalindromicArray() {
        int[] arr = {1, 2, 3, 2, 1};
        int expected = 0;
        int actual = SMALLEST_CHANGE.smallest_change(arr);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleElementArray() {
        int[] arr = {1};
        int expected = 0;
        int actual = SMALLEST_CHANGE.smallest_change(arr);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyArray() {
        int[] arr = {};
        int expected = 0;
        int actual = SMALLEST_CHANGE.smallest_change(arr);
        assertEquals(expected, actual);
    }

    @Test
    public void testNullArray() {
        int[] arr = null;
        assertThrows(NullPointerException.class, () -> SMALLEST_CHANGE.smallest_change(arr));
    }

    @Test
    public void testNegativeNumbers() {
        int[] arr = {-1, -2, -3, -5, -4, -7, -9, -6};
        int expected = 4;
        int actual = SMALLEST_CHANGE.smallest_change(arr);
        assertEquals(expected, actual);
    }

    @Test
    public void testBoundaryValues() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int expected = 4;
        int actual = SMALLEST_CHANGE.smallest_change(arr);
        assertEquals(expected, actual);
    }
}