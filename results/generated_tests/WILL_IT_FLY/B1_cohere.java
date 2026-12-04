package humaneval;

import humaneval.correct.WILL_IT_FLY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WILL_IT_FLYTest {

    @Test
    public void testWillItFly() {
        // Normal case: Balanced and sum is less than or equal to max weight
        int[] q1 = {3, 2, 3};
        int w1 = 9;
        assertTrue(WILL_IT_FLY.will_it_fly(q1, w1));

        // Normal case: Unbalanced, sum is less than max weight
        int[] q2 = {1, 2};
        int w2 = 5;
        assertFalse(WILL_IT_FLY.will_it_fly(q2, w2));

        // Normal case: Balanced, sum is equal to max weight
        int[] q3 = {3, 3};
        int w3 = 6;
        assertTrue(WILL_IT_FLY.will_it_fly(q3, w3));

        // Edge case: Empty array
        int[] q4 = {};
        int w4 = 5;
        assertTrue(WILL_IT_FLY.will_it_fly(q4, w4));

        // Edge case: Single element array, balanced and sum is less than max weight
        int[] q5 = {3};
        int w5 = 5;
        assertTrue(WILL_IT_FLY.will_it_fly(q5, w5));

        // Boundary value: Max weight is 0, should return false
        int[] q6 = {1, 2, 3};
        int w6 = 0;
        assertFalse(WILL_IT_FLY.will_it_fly(q6, w6));

        // Boundary value: Max weight is 1, should return false for unbalanced array
        int[] q7 = {1, 2};
        int w7 = 1;
        assertFalse(WILL_IT_FLY.will_it_fly(q7, w7));

        // Negative numbers: Array with negative elements, sum is less than max weight
        int[] q8 = {-1, -2, -3};
        int w8 = 5;
        assertTrue(WILL_IT_FLY.will_it_fly(q8, w8));

        // Negative numbers: Array with negative elements, sum is greater than max weight
        int[] q9 = {-1, -2, -3};
        int w9 = -5;
        assertFalse(WILL_IT_FLY.will_it_fly(q9, w9));
    }
}