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
        // Violations at index 2 (4 < 5), index 3 (3 < 4 - wait: 1, 5, 4, 3, 6, 1, 9)
        // Let's trace explicitly:
        // i=1: arr[1]=5, arr[0]=1 (5 < 1 is false)
        // i=2: arr[2]=4, arr[1]=5 (4 < 5 is TRUE) -> ind = 2
        // i=3: arr[3]=3, arr[2]=4 (3 < 4 is TRUE) -> ind = 3
        // i=4: arr[4]=6, arr[3]=3 (6 < 3 is false)
        // i=5: arr[5]=1, arr[4]=6 (1 < 6 is TRUE) -> ind = 5
        // i=6: arr[6]=9, arr[5]=1 (9 < 1 is false)
        // Expected largest index = 5.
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

    @Test
    public void testEqualElementsBoundary() {
        // The problem statement says: "element which is not greater than or equal to the element immediately preceding it."
        // That means arr[i] < arr[i - 1].
        // Equal elements (arr[i] == arr[i - 1]) should NOT trigger a violation (since they are equal, not strictly less than).
        // Let's test with equal elements to kill the ConditionalsBoundaryMutator mutant (< changed to <=).
        int[] arr = {1, 2, 2, 3};
        assertEquals(-1, CAN_ARRANGE.can_arrange(arr));
    }
}