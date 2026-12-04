package humaneval;

import humaneval.correct.PROD_SIGNS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PROD_SIGNSTest {

    @Test
    void testProdSigns() {
        // Normal case
        int[] arr1 = {1, 2, 2, -4};
        int expected1 = -9;
        int actual1 = PROD_SIGNS.prod_signs(arr1);
        assertEquals(expected1, actual1);

        // Boundary value
        int[] arr2 = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        int expected2 = -1;
        int actual2 = PROD_SIGNS.prod_signs(arr2);
        assertEquals(expected2, actual2);

        // Edge case: single negative number
        int[] arr3 = {-1};
        int expected3 = 1;
        int actual3 = PROD_SIGNS.prod_signs(arr3);
        assertEquals(expected3, actual3);

        // Edge case: all zeros
        int[] arr4 = {0, 0, 0};
        int expected4 = 0;
        int actual4 = PROD_SIGNS.prod_signs(arr4);
        assertEquals(expected4, actual4);

        // Empty array
        int[] arr5 = {};
        int expected5 = -10;
        int actual5 = PROD_SIGNS.prod_signs(arr5);
        assertEquals(expected5, actual5);

        // Null input
        int[] arr6 = null;
        assertThrows(NullPointerException.class, () -> PROD_SIGNS.prod_signs(arr6));
    }
}