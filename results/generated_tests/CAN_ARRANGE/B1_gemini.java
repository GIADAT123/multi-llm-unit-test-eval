package humaneval;

import humaneval.correct.CAN_ARRANGE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CAN_ARRANGETest {

    @Test
    public void testExample1() {
        int[] arr = {1, 2, 4, 3, 5};
        assertEquals(3, CAN_ARRANGE.can_arrange(arr));
    }

    @Test
    public void testExample2() {
        int[] arr = {1, 2, 3};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr));
    }

    @Test
    public void testMultipleViolationsReturnsLargestIndex() {
        // Violations at index 3 (4 < 5) and index 5 (1 < 3). Largest is 5.
        int[] arr = {1, 5, 4, 3, 6, 1, 9};
        assertEquals(5, CAN_ARRANGE.can_arrange(arr));
    }

    @Test
    public void testStrictlyDecreasingArray() {
        int[] arr = {5, 4, 3, 2, 1};
        assertEquals(4, CAN_ARRANGE.can_arrange(arr));
    }

    @Test
    public void testViolationAtTheVeryEnd() {
        int[] arr = {1, 2, 3, 2};
        assertEquals(3, CAN_ARRANGE.can_arrange(arr));
    }

    @Test
    public void testViolationAtTheBeginning() {
        int[] arr = {2, 1, 3, 4};
        assertEquals(1, CAN_ARRANGE.can_arrange(arr));
    }

    @Test
    public void testNegativeNumbers() {
        int[] arr = {-1, -2, -3};
        assertEquals(2, CAN_ARRANGE.can_arrange(arr));
    }

    @Test
    public void testMixedNegativeAndPositiveNumbers() {
        int[] arr = {-5, -2, 0, -1, 3};
        assertEquals(3, CAN_ARRANGE.can_arrange(arr));
    }

    @Test
    public void testSingleElementArray() {
        int[] arr = {42};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr));
    }

    @Test
    public void testEmptyArray() {
        int[] arr = {};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr));
    }
}