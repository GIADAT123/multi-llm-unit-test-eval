package humaneval;

import humaneval.correct.MOVE_ONE_BALL;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

public class MOVE_ONE_BALLTest {

    @Test
    public void testMoveOneBall() {
        // Normal case: Array that can be sorted by right shifting (e.g., [3, 1, 2] -> shift by 1 becomes [1, 2, 3])
        ArrayList<Integer> arr1 = new ArrayList<>(Arrays.asList(3, 1, 2));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr1));

        // Already sorted array
        ArrayList<Integer> arrSorted = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arrSorted));

        // Boundary value: Array with one element
        ArrayList<Integer> arr2 = new ArrayList<>(Arrays.asList(5));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr2));

        // Edge case: Array with duplicate elements that can be sorted by moving
        ArrayList<Integer> arr3 = new ArrayList<>(Arrays.asList(2, 2, 1));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr3));

        // Empty array
        ArrayList<Integer> arr4 = new ArrayList<>();
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr4));

        // Null input
        ArrayList<Integer> arr5 = null;
        assertThrows(NullPointerException.class, () -> MOVE_ONE_BALL.move_one_ball(arr5));

        // Negative numbers that form a valid shift (e.g., [-1, -2, -3] sorted is [-3, -2, -1], shifting from index 2 gives [-3, -2, -1])
        ArrayList<Integer> arr6 = new ArrayList<>(Arrays.asList(-1, -2, -3));
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr6));

        // Invalid case: Array that cannot be sorted by one right shift (e.g., [1, 3, 2])
        ArrayList<Integer> arrInvalid = new ArrayList<>(Arrays.asList(1, 3, 2));
        assertFalse(MOVE_ONE_BALL.move_one_ball(arrInvalid));
    }
}