package humaneval;

import humaneval.correct.ADD_EVEN_AT_ODD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ADD_EVEN_AT_ODDTest {

    @Test
    void testAddEvenAtOdd() {
        // Method under test is static, but can be instantiated or called directly
        
        // Normal cases from description and prompt
        // add([4, 2, 6, 7]) ==> 2 (indices: 0->4, 1->2 (even), 2->6, 3->7)
        int[] list1 = {4, 2, 6, 7};
        assertEquals(2, ADD_EVEN_AT_ODD.add_even_at_odd(list1));
        
        // list2 = {1, 2, 3, 4, 5} -> odd indices are 1, 3. Elements at 1, 3 are 2, 4. Both are even. Sum = 2 + 4 = 6.
        int[] list2 = {1, 2, 3, 4, 5};
        assertEquals(6, ADD_EVEN_AT_ODD.add_even_at_odd(list2));
        
        // Boundary values
        int[] list3 = {1, 2, 3, 4, 5, 6};
        // odd indices: 1 (val 2, even), 3 (val 4, even), 5 (val 6, even) -> sum = 2 + 4 + 6 = 12
        assertEquals(12, ADD_EVEN_AT_ODD.add_even_at_odd(list3));
        
        int[] list4 = {1, 2, 3, 4, 5, 6, 7};
        // odd indices: 1 (val 2), 3 (val 4), 5 (val 6) -> sum = 2 + 4 + 6 = 12
        assertEquals(12, ADD_EVEN_AT_ODD.add_even_at_odd(list4));
        
        // Edge cases with mixed even/odd values at odd indices
        int[] list5 = {1, 1, 3, 2, 5, 3, 7, 4};
        // odd indices: 1 (val 1, odd), 3 (val 2, even), 5 (val 3, odd), 7 (val 4, even) -> sum = 2 + 4 = 6
        assertEquals(6, ADD_EVEN_AT_ODD.add_even_at_odd(list5));
        
        // Empty list
        int[] emptyList = {};
        assertEquals(0, ADD_EVEN_AT_ODD.add_even_at_odd(emptyList));
        
        // Single element list (no odd index)
        int[] singleElementList = {5};
        assertEquals(0, ADD_EVEN_AT_ODD.add_even_at_odd(singleElementList));
        
        // Negative numbers
        int[] list7 = {-1, -2, -3, -4, -5};
        // odd indices: 1 (val -2, even), 3 (val -4, even) -> sum = -2 + -4 = -6
        assertEquals(-6, ADD_EVEN_AT_ODD.add_even_at_odd(list7));
        
        int[] list8 = {-1, 2, -3, 4, -5};
        // odd indices: 1 (val 2, even), 3 (val 4, even) -> sum = 2 + 4 = 6
        assertEquals(6, ADD_EVEN_AT_ODD.add_even_at_odd(list8));
    }
}