package humaneval;

import humaneval.correct.ADD_EVEN_AT_ODD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ADD_EVEN_AT_ODDTest {

    @Test
    void testAddEvenAtOdd() {
        ADD_EVEN_AT_ODD addEvenAtOdd = new ADD_EVEN_AT_ODD();
        
        // Normal cases
        int[] list1 = {4, 2, 6, 7};
        assertEquals(2, addEvenAtOdd.add_even_at_odd(list1));
        
        int[] list2 = {1, 2, 3, 4, 5};
        assertEquals(2, addEvenAtOdd.add_even_at_odd(list2));
        
        // Boundary values
        int[] list3 = {1, 2, 3, 4, 5, 6};
        assertEquals(4, addEvenAtOdd.add_even_at_odd(list3));
        
        int[] list4 = {1, 2, 3, 4, 5, 6, 7};
        assertEquals(4, addEvenAtOdd.add_even_at_odd(list4));
        
        // Edge cases
        int[] list5 = {1, 2, 3, 4, 5, 6, 7, 8};
        assertEquals(8, addEvenAtOdd.add_even_at_odd(list5));
        
        int[] list6 = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        assertEquals(8, addEvenAtOdd.add_even_at_odd(list6));
        
        // Empty list
        int[] emptyList = {};
        assertEquals(0, addEvenAtOdd.add_even_at_odd(emptyList));
        
        // Null input
        int[] nullList = null;
        assertThrows(NullPointerException.class, () -> addEvenAtOdd.add_even_at_odd(nullList));
        
        // Negative numbers
        int[] list7 = {-1, -2, -3, -4, -5};
        assertEquals(0, addEvenAtOdd.add_even_at_odd(list7));
        
        int[] list8 = {-1, 2, -3, 4, -5};
        assertEquals(2, addEvenAtOdd.add_even_at_odd(list8));
    }
}