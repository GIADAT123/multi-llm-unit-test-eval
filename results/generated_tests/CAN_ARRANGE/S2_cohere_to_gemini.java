package humaneval;

import humaneval.correct.CAN_ARRANGE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CAN_ARRANGETest {

    @Test
    void testCanArrange() {
        // Normal case from description: [1, 2, 4, 3, 5] -> index 3 is where 3 < 4
        int[] arr1 = {1, 2, 4, 3, 5};
        assertEquals(3, CAN_ARRANGE.can_arrange(arr1));

        // Edge case: No element satisfies the condition (strictly increasing)
        int[] arr2 = {1, 2, 3};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr2));

        // Boundary value: Single element array
        int[] arr3 = {5};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr3));

        // Test with strictly increasing negative numbers (should return -1)
        int[] arr4 = {-3, -2, -1, 0};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr4));

        // Test with multiple violations to ensure the *largest* index is returned
        int[] arr5 = {5, 4, 3, 2, 1};
        // At i=1: 4 < 5 (ind=1)
        // At i=2: 3 < 4 (ind=2)
        // At i=3: 2 < 3 (ind=3)
        // At i=4: 1 < 2 (ind=4)
        assertEquals(4, CAN_ARRANGE.can_arrange(arr5));

        // Boundary value: Empty array
        int[] arr6 = {};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr6));

        // Null input
        int[] arr7 = null;
        assertThrows(NullPointerException.class, () -> CAN_ARRANGE.can_arrange(arr7));
    }
}