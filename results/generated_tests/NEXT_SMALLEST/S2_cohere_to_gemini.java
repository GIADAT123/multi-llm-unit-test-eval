package humaneval;

import humaneval.correct.NEXT_SMALLEST;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NEXT_SMALLESTTest {

    @Test
    void testNextSmallest() {
        // Normal case
        int[] list1 = {1, 2, 3, 4, 5};
        assertEquals(Integer.valueOf(2), NEXT_SMALLEST.next_smallest(list1));

        // Unordered normal case from problem description
        int[] list1_unordered = {5, 1, 4, 3, 2};
        assertEquals(Integer.valueOf(2), NEXT_SMALLEST.next_smallest(list1_unordered));

        // Edge case: list with one element
        int[] list2 = {1};
        assertNull(NEXT_SMALLEST.next_smallest(list2));

        // Edge case: list with duplicate elements making all elements identical
        int[] list3 = {1, 1};
        assertNull(NEXT_SMALLEST.next_smallest(list3));

        // Edge case: list with multiple duplicate elements
        int[] list4 = {5, 1, 4, 3, 2, 2};
        assertEquals(Integer.valueOf(2), NEXT_SMALLEST.next_smallest(list4));

        // Boundary value: empty list
        int[] list5 = {};
        assertNull(NEXT_SMALLEST.next_smallest(list5));

        // Boundary value: list with negative numbers
        int[] list6 = {-5, -10, -3, -2};
        assertEquals(Integer.valueOf(-5), NEXT_SMALLEST.next_smallest(list6));
        
        // Kill boundary mutation on length check (< 2 vs <= 1) by testing length exactly 2
        int[] list7 = {10, 5};
        assertEquals(Integer.valueOf(10), NEXT_SMALLEST.next_smallest(list7));
        
        int[] list8 = {10, 10};
        assertNull(NEXT_SMALLEST.next_smallest(list8));
    }
}