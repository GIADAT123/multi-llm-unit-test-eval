package humaneval;

import humaneval.correct.WILL_IT_FLY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WILL_IT_FLYTest {

    @Test
    void testExample1() {
        // [1, 2] sum=3, w=5. Less than weight but unbalanced.
        int[] q = {1, 2};
        assertFalse(WILL_IT_FLY.will_it_fly(q, 5));
    }

    @Test
    void testExample2() {
        // [3, 2, 3] sum=8, w=1. Balanced, but sum > w.
        int[] q = {3, 2, 3};
        assertFalse(WILL_IT_FLY.will_it_fly(q, 1));
    }

    @Test
    void testExample3() {
        // [3, 2, 3] sum=8, w=9. Balanced, sum <= w.
        int[] q = {3, 2, 3};
        assertTrue(WILL_IT_FLY.will_it_fly(q, 9));
    }

    @Test
    void testExample4() {
        // [3] sum=3, w=5. Balanced, sum <= w.
        int[] q = {3};
        assertTrue(WILL_IT_FLY.will_it_fly(q, 5));
    }

    @Test
    void testSumEqualsWeight() {
        // [2, 2] sum=4, w=4. Balanced and sum equals w.
        // This targets the boundary condition `sum > w` vs `sum >= w` to kill the boundary mutant.
        int[] q = {2, 2};
        assertTrue(WILL_IT_FLY.will_it_fly(q, 4));
        
        // Also test exact equality when sum exceeds weight by 1 if we want strict boundary checking:
        // sum = 4, w = 3 -> should fail
        assertFalse(WILL_IT_FLY.will_it_fly(q, 3));
    }

    @Test
    void testEvenLengthPalindrome() {
        // [1, 2, 2, 1] sum=6, w=10. Balanced and sum <= w.
        int[] q = {1, 2, 2, 1};
        assertTrue(WILL_IT_FLY.will_it_fly(q, 10));
    }

    @Test
    void testEvenLengthUnbalanced() {
        // [1, 2, 3, 1] sum=7, w=10. Unbalanced.
        int[] q = {1, 2, 3, 1};
        assertFalse(WILL_IT_FLY.will_it_fly(q, 10));
    }

    @Test
    void testNegativeNumbersValid() {
        // [-1, 2, -1] sum=0, w=5. Balanced (palindromic), sum <= w.
        int[] q = {-1, 2, -1};
        assertTrue(WILL_IT_FLY.will_it_fly(q, 5));
    }

    @Test
    void testNegativeNumbersExceedWeight() {
        // [-5, -5] sum=-10, w=-15. Balanced, but sum (-10) > w (-15).
        int[] q = {-5, -5};
        assertFalse(WILL_IT_FLY.will_it_fly(q, -15));
    }

    @Test
    void testEmptyArray() {
        // [] sum=0, w=5. Empty array is vacuously palindromic, sum=0 <= 5.
        int[] q = {};
        assertTrue(WILL_IT_FLY.will_it_fly(q, 5));
    }
}