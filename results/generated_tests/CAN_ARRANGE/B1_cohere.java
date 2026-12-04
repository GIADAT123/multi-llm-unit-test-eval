package humaneval;

import humaneval.correct.CAN_ARRANGE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CAN_ARRANGETest {

    @Test
    void testCanArrange() {
        // Normal case
        int[] arr1 = {1, 2, 4, 3, 5};
        assertEquals(3, CAN_ARRANGE.can_arrange(arr1));

        // Edge case: No element satisfies the condition
        int[] arr2 = {1, 2, 3};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr2));

        // Boundary value: Single element array
        int[] arr3 = {5};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr3));

        // Edge case: Negative numbers
        int[] arr4 = {-3, -2, -1, 0};
        assertEquals(3, CAN_ARRANGE.can_arrange(arr4));

        // Boundary value: Empty array
        int[] arr5 = {};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr5));

        // Null input
        int[] arr6 = null;
        assertThrows(NullPointerException.class, () -> CAN_ARRANGE.can_arrange(arr6));
    }
}