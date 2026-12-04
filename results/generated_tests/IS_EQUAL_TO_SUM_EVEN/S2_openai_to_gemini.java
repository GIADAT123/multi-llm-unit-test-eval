package humaneval;

import humaneval.correct.IS_EQUAL_TO_SUM_EVEN;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IS_EQUAL_TO_SUM_EVENTest {

    @Test
    void returnsFalseBelowMinimum() {
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(4));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(6));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(7));
    }

    @Test
    void returnsTrueForEvenNumbersAtOrAboveEight() {
        assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(8));
        assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(10));
        assertTrue(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(100));
    }

    @Test
    void returnsFalseForOddNumbers() {
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(9));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(11));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(Integer.MAX_VALUE));
    }

    @Test
    void returnsFalseForNegativeNumbersAndZero() {
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(0));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(-2));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(-8));
        assertFalse(IS_EQUAL_TO_SUM_EVEN.is_equal_to_sum_even(Integer.MIN_VALUE));
    }
}