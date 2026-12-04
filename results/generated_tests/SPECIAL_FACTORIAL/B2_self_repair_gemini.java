package humaneval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import humaneval.correct.SPECIAL_FACTORIAL;

public class SPECIAL_FACTORIALTest {

    @Test
    public void testSpecialFactorialOne() {
        // special_factorial(1) = 1! = 1
        assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(1));
    }

    @Test
    public void testSpecialFactorialTwo() {
        // special_factorial(2) = 2! * 1! = 2 * 1 = 2
        assertEquals(2L, SPECIAL_FACTORIAL.special_factorial(2));
    }

    @Test
    public void testSpecialFactorialThree() {
        // special_factorial(3) = 3! * 2! * 1! = 6 * 2 * 1 = 12
        assertEquals(12L, SPECIAL_FACTORIAL.special_factorial(3));
    }

    @Test
    public void testSpecialFactorialFour() {
        // As given in example: special_factorial(4) = 4! * 3! * 2! * 1! = 24 * 6 * 2 * 1 = 288
        assertEquals(288L, SPECIAL_FACTORIAL.special_factorial(4));
    }

    @Test
    public void testSpecialFactorialFive() {
        // special_factorial(5) = 5! * 4! * 3! * 2! * 1! = 120 * 288 = 34560
        assertEquals(34560L, SPECIAL_FACTORIAL.special_factorial(5));
    }
}