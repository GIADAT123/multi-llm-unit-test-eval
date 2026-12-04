package humaneval;

import humaneval.correct.CAN_ARRANGE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CAN_ARRANGETest {

    @Test
    void returnsLargestIndexWhereElementIsLessThanItsPredecessor() {
        assertEquals(3, CAN_ARRANGE.can_arrange(new int[]{1, 2, 4, 3, 5}));
        // Let's trace new int[]{5, 1, 4, 2, 3}:
        // i=1: arr[1] (1) < arr[0] (5) -> ind = 1
        // i=2: arr[2] (4) < arr[1] (1) -> false
        // i=3: arr[3] (2) < arr[2] (4) -> ind = 3
        // i=4: arr[4] (3) < arr[3] (2) -> false
        // Expected index is 3, not 4.
        assertEquals(3, CAN_ARRANGE.can_arrange(new int[]{5, 1, 4, 2, 3}));
    }

    @Test
    void returnsNegativeOneWhenArrayIsStrictlyIncreasing() {
        assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{1, 2, 3}));
        assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{-5, -2, 0, 7}));
    }

    @Test
    void handlesEmptyAndSingleElementArrays() {
        assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{}));
        assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{42}));
    }

    @Test
    void handlesTwoElementArrays() {
        assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{1, 2}));
        assertEquals(1, CAN_ARRANGE.can_arrange(new int[]{2, 1}));
    }

    @Test
    void handlesNegativeNumbers() {
        assertEquals(2, CAN_ARRANGE.can_arrange(new int[]{-4, -2, -3, 0}));
        assertEquals(-1, CAN_ARRANGE.can_arrange(new int[]{-9, -5, -1}));
    }

    @Test
    void considersEveryAdjacentPairAndReturnsTheLargestMatchingIndex() {
        // Trace: new int[]{8, 3, 7, 2, 6, 1}
        // i=1: 3 < 8  -> ind = 1
        // i=2: 7 < 3  -> false
        // i=3: 2 < 7  -> ind = 3
        // i=4: 6 < 2  -> false
        // i=5: 1 < 6  -> ind = 5
        assertEquals(5, CAN_ARRANGE.can_arrange(new int[]{8, 3, 7, 2, 6, 1}));
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertEquals(1, CAN_ARRANGE.can_arrange(
                new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}));
        assertEquals(-1, CAN_ARRANGE.can_arrange(
                new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
    }

    @Test
    void nullInputIsNotSpecifiedAndThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> CAN_ARRANGE.can_arrange(null));
    }
}