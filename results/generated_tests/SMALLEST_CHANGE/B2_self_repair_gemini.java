package humaneval;

import humaneval.correct.SMALLEST_CHANGE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SMALLEST_CHANGETest {

    @Test
    public void testExample1() {
        int[] arr = {1, 2, 3, 5, 4, 7, 9, 6};
        assertEquals(4, SMALLEST_CHANGE.smallest_change(arr));
    }

    @Test
    public void testExample2() {
        int[] arr = {1, 2, 3, 4, 3, 2, 2};
        assertEquals(1, SMALLEST_CHANGE.smallest_change(arr));
    }

    @Test
    public void testExample3() {
        int[] arr = {1, 2, 3, 2, 1};
        assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
    }

    @Test
    public void testEmptyArray() {
        int[] arr = {};
        assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
    }

    @Test
    public void testSingleElementArray() {
        int[] arr = {42};
        assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
    }

    @Test
    public void testTwoElementsSame() {
        int[] arr = {5, 5};
        assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
    }

    @Test
    public void testTwoElementsDifferent() {
        int[] arr = {5, 6};
        assertEquals(1, SMALLEST_CHANGE.smallest_change(arr));
    }

    @Test
    public void testAlreadyPalindromicEvenLength() {
        int[] arr = {1, 2, 2, 1};
        assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
    }

    @Test
    public void testNegativeNumbers() {
        int[] arr = {-1, -2, 3, -2, -1};
        assertEquals(0, SMALLEST_CHANGE.smallest_change(arr));
    }

    @Test
    public void testNegativeNumbersRequiringChange() {
        // arr = {-1, -2, 3, 2, -1}
        // index 0: -1 vs index 4: -1 (Match)
        // index 1: -2 vs index 3: 2 (Mismatch -> 1 change needed)
        // index 2: 3 (Middle element, ignored)
        // Total changes needed = 1
        int[] arr = {-1, -2, 3, 2, -1};
        assertEquals(1, SMALLEST_CHANGE.smallest_change(arr));
    }
}