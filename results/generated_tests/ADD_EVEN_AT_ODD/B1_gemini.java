package humaneval;

import humaneval.correct.ADD_EVEN_AT_ODD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ADD_EVEN_AT_ODDTest {

    @Test
    public void testExampleCase() {
        // Given example: add([4, 2, 6, 7]) ==> 2
        // Index 1: 2 (even -> added)
        // Index 3: 7 (odd -> ignored)
        int[] lst = {4, 2, 6, 7};
        assertEquals(2, ADD_EVEN_AT_ODD.add_even_at_odd(lst));
    }

    @Test
    public void testOddIndexEvenElementMultiple() {
        // Index 1: 4 (even -> added)
        // Index 3: 8 (even -> added)
        // Total = 4 + 8 = 12
        int[] lst = {1, 4, 3, 8, 5};
        assertEquals(12, ADD_EVEN_AT_ODD.add_even_at_odd(lst));
    }

    @Test
    public void testOddIndexOddElement() {
        // Index 1: 3 (odd -> not added)
        int[] lst = {1, 3, 5};
        assertEquals(0, ADD_EVEN_AT_ODD.add_even_at_odd(lst));
    }

    @Test
    public void testSingleElementList() {
        // Length 1 means loop condition i < 1 is false (no odd indices)
        int[] lst = {5};
        assertEquals(0, ADD_EVEN_AT_ODD.add_even_at_odd(lst));
    }

    @Test
    public void testTwoElementsEvenAtOdd() {
        // Index 1: 10 (even -> added)
        int[] lst = {1, 10};
        assertEquals(10, ADD_EVEN_AT_ODD.add_even_at_odd(lst));
    }

    @Test
    public void testNegativeNumbers() {
        // Index 1: -4 (even -> added)
        // Index 3: -6 (even -> added)
        // Total = -4 + (-6) = -10
        int[] lst = {1, -4, 3, -6, 5};
        assertEquals(-10, ADD_EVEN_AT_ODD.add_even_at_odd(lst));
    }
}