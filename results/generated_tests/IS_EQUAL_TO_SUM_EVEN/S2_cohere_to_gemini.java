package humaneval;

import humaneval.correct.IS_EQUAL_TO_SUM_EVEN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_EQUAL_TO_SUM_EVENTest {

    @Test
    public void testIsEqualToSumEven() {
        IS_EQUAL_TO_SUM_EVEN isEqualToSumEven = new IS_EQUAL_TO_SUM_EVEN();
        
        // Normal cases
        assertTrue(isEqualToSumEven.is_equal_to_sum_even(8));
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(4));
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(6));
        
        // Boundary values
        assertTrue(isEqualToSumEven.is_equal_to_sum_even(10));
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(7));
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(9));
        
        // Edge cases
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(0));
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(1));
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(2));
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(3));
        
        // Negative numbers
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(-1));
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(-2));
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(-4));
        assertFalse(isEqualToSumEven.is_equal_to_sum_even(-8));
    }
}