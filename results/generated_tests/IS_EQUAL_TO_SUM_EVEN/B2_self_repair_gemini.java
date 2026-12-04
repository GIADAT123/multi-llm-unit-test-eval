package humaneval;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import humaneval.correct.IS_EQUAL_TO_SUM_EVEN;

public class IS_EQUAL_TO_SUM_EVENTest {

    @Test
    public void testLessThanEightOdd() {
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(1));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(3));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(5));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(7));
    }

    @Test
    public void testLessThanEightEven() {
        // Examples and boundary cases below 8
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(2));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(4)); // Example: 4 == False
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(6)); // Example: 6 == False
    }

    @Test
    public void testBoundaryEight() {
        // Exact boundary where n >= 8 becomes true for even numbers
        assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(8)); // Example: 8 == True
    }

    @Test
    public void testGreaterThanEightEven() {
        assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(10));
        assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(12));
        assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(100));
    }

    @Test
    public void testGreaterThanEightOdd() {
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(9));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(11));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(101));
    }

    @Test
    public void testNegativeNumbers() {
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(-2));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(-8));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(-10));
    }

    @Test
    public void testZero() {
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(0));
    }
}