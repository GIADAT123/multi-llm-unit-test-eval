package humaneval;

import humaneval.correct.ANY_INT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ANY_INTTest {

    @Test
    void returnsTrueWhenOneNumberIsTheSumOfTheOtherTwo() {
        assertTrue(ANY_INT.any_int(5, 2, 7));
        assertTrue(ANY_INT.any_int(3, -2, 1));
        assertTrue(ANY_INT.any_int(1, 2, 3));
        assertTrue(ANY_INT.any_int(1, 3, 2));
        assertTrue(ANY_INT.any_int(3, 1, 2));
    }

    @Test
    void returnsFalseWhenNoPairSumsToTheThirdNumber() {
        assertFalse(ANY_INT.any_int(3, 2, 2));
        assertFalse(ANY_INT.any_int(4, 6, 9));
        assertFalse(ANY_INT.any_int(-2, -3, -6));
    }

    @Test
    void returnsFalseWhenAnyNumberIsNotAnInteger() {
        assertFalse(ANY_INT.any_int(3.6, -2.2, 2));
        assertFalse(ANY_INT.any_int(1.5, 2, 3));
        assertFalse(ANY_INT.any_int(1, 2.25, 3));
        assertFalse(ANY_INT.any_int(1, 2, 3.5));
    }

    @Test
    void handlesZeroAndNegativeValues() {
        assertTrue(ANY_INT.any_int(0, 0, 0));
        assertTrue(ANY_INT.any_int(5, -5, 0));
        assertTrue(ANY_INT.any_int(-4, 1, -3));
        assertFalse(ANY_INT.any_int(0, 2, 3));
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertTrue(ANY_INT.any_int(0, Integer.MAX_VALUE, Integer.MAX_VALUE));
        assertTrue(ANY_INT.any_int(0, Integer.MIN_VALUE, Integer.MIN_VALUE));
        assertFalse(ANY_INT.any_int(Integer.MAX_VALUE, 1, Integer.MIN_VALUE));
    }

    @Test
    void rejectsValuesOutsideTheIntRange() {
        assertFalse(ANY_INT.any_int(2147483648.0, 0, 2147483648.0));
        assertFalse(ANY_INT.any_int(-2147483649.0, 0, -2147483649.0));
    }
}