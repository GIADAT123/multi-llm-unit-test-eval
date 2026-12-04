package humaneval;

import humaneval.correct.MOVE_ONE_BALL;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class MOVE_ONE_BALLTest {

    private ArrayList<Integer> list(Integer... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    @Test
    void emptyListIsMovable() {
        assertTrue(MOVE_ONE_BALL.move_one_ball(new ArrayList<>()));
    }

    @Test
    void alreadySortedListIsMovable() {
        assertTrue(MOVE_ONE_BALL.move_one_ball(list(1, 2, 3, 4)));
    }

    @Test
    void rotatedSortedListsAreMovable() {
        assertTrue(MOVE_ONE_BALL.move_one_ball(list(3, 4, 1, 2)));
        assertTrue(MOVE_ONE_BALL.move_one_ball(list(4, 1, 2, 3)));
        assertTrue(MOVE_ONE_BALL.move_one_ball(list(2, 3, 4, 1)));
    }

    @Test
    void singletonAndRepeatedValuesAreMovable() {
        assertTrue(MOVE_ONE_BALL.move_one_ball(list(7)));
        assertTrue(MOVE_ONE_BALL.move_one_ball(list(2, 2, 2)));
        assertTrue(MOVE_ONE_BALL.move_one_ball(list(1, 2, 1)));
    }

    @Test
    void negativeNumbersAreHandled() {
        assertTrue(MOVE_ONE_BALL.move_one_ball(list(-3, -1, 0, -5)));
        assertFalse(MOVE_ONE_BALL.move_one_ball(list(-2, -5, -3, -4)));
    }

    @Test
    void nonRotatedSortedOrderIsNotMovable() {
        assertFalse(MOVE_ONE_BALL.move_one_ball(list(3, 1, 4, 2)));
        assertFalse(MOVE_ONE_BALL.move_one_ball(list(2, 1, 3)));
    }

    @Test
    void duplicateMinimumValuesAreChecked() {
        assertTrue(MOVE_ONE_BALL.move_one_ball(list(1, 2, 1)));
        assertFalse(MOVE_ONE_BALL.move_one_ball(list(1, 3, 1, 2)));
    }

    @Test
    void inputListIsNotModified() {
        ArrayList<Integer> input = list(3, 4, 1, 2);
        ArrayList<Integer> original = new ArrayList<>(input);

        MOVE_ONE_BALL.move_one_ball(input);

        assertEquals(original, input);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> MOVE_ONE_BALL.move_one_ball(null));
    }
}