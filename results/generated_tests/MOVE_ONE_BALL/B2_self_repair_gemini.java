package humaneval;

import humaneval.correct.MOVE_ONE_BALL;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class MOVE_ONE_BALLTest {

    @Test
    public void testEmptyArray() {
        ArrayList<Integer> arr = new ArrayList<>();
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "An empty array should return true");
    }

    @Test
    public void testSingleElementArray() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "A single-element array should return true");
    }

    @Test
    public void testAlreadySortedArray() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "An already sorted array should return true");
    }

    @Test
    public void testSortedArrayWithOneRightShift() {
        // [3, 4, 5, 1, 2] is a sorted array [1, 2, 3, 4, 5] shifted right
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 4, 5, 1, 2));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "An array that can be sorted by right shifts should return true");
    }

    @Test
    public void testNotSortableByRightShifts() {
        // [1, 3, 2, 4, 5] cannot be sorted by right shifts
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 3, 2, 4, 5));
        assertFalse(MOVE_ONE_BALL.move_one_ball(arr), "An array that cannot be sorted by right shifts should return false");
    }

    @Test
    public void testReverseSortedArray() {
        // [5, 4, 3, 2, 1] cannot be sorted by right shifts
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 4, 3, 2, 1));
        assertFalse(MOVE_ONE_BALL.move_one_ball(arr), "A reverse sorted array of size > 1 should return false");
    }

    @Test
    public void testWithNegativeNumbersSortedAndShifted() {
        // [-3, -1, 0, 2] shifted -> [-1, 0, 2, -3]
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-1, 0, 2, -3));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "Shifted array with negative numbers should return true");
    }

    @Test
    public void testWithDuplicateElements() {
        // [2, 2, 1, 2] -> sorted is [1, 2, 2, 2], min is 1 at index 2
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 2, 1, 2));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "Array with duplicates that forms a valid shift should return true");
    }

    @Test
    public void testArrayWithMultipleMinValues() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 1, 3));
        assertFalse(MOVE_ONE_BALL.move_one_ball(arr), "An invalid rotation with duplicates should return false");
    }

    @Test
    public void testMinAtBoundaryIndices() {
        // Minimum at the very first index (index 0)
        ArrayList<Integer> arrStartMin = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arrStartMin), "Minimum at index 0 should return true");

        // Minimum at the very last index (index arr.size() - 1)
        ArrayList<Integer> arrEndMin = new ArrayList<>(Arrays.asList(4, 1, 2, 3));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arrEndMin), "Minimum at the last index should return true");
    }
}