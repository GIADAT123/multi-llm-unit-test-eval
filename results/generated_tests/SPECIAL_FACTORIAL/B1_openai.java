package humaneval;

import humaneval.correct.SPECIAL_FACTORIAL;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SPECIAL_FACTORIALTest {

    @Test
    void computesSpecialFactorialForExample() {
        assertEquals(288L, SPECIAL_FACTORIAL.special_factorial(4));
    }

    @Test
    void computesSpecialFactorialForNormalInputs() {
        assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(1));
        assertEquals(2L, SPECIAL_FACTORIAL.special_factorial(2));
        assertEquals(12L, SPECIAL_FACTORIAL.special_factorial(3));
        assertEquals(34_560L, SPECIAL_FACTORIAL.special_factorial(5));
    }

    @Test
    void returnsOneForZero() {
        assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(0));
    }

    @Test
    void returnsOneForNegativeInput() {
        assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(-1));
        assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(-10));
    }
}