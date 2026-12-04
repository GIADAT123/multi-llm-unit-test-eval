package humaneval;

import humaneval.correct.MOVE_ONE_BALL;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class MOVE_ONE_BALLTest {

    @Test
    public void testMoveOneBall() {
        // Normal case: Array with multiple elements
        ArrayList<Integer> arr1 = new ArrayList<>();
        arr1.add(3);
        arr1.add(1);
        arr1.add(2);
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr1));

        // Boundary value: Array with one element
        ArrayList<Integer> arr2 = new ArrayList<>();
        arr2.add(5);
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr2));

        // Edge case: Array with duplicate elements
        ArrayList<Integer> arr3 = new ArrayList<>();
        arr3.add(2);
        arr3.add(2);
        arr3.add(1);
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr3));

        // Empty array
        ArrayList<Integer> arr4 = new ArrayList<>();
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr4));

        // Null input
        ArrayList<Integer> arr5 = null;
        assertThrows(NullPointerException.class, () -> MOVE_ONE_BALL.move_one_ball(arr5));

        // Negative numbers
        ArrayList<Integer> arr6 = new ArrayList<>();
        arr6.add(-3);
        arr6.add(-1);
        arr6.add(-2);
        assertTrue(MOVE_ONE_BALL.move_one_ball(arr6));
    }
}