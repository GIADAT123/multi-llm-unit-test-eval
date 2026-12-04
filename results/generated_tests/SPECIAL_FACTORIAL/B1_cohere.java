package humaneval;

import humaneval.correct.SPECIAL_FACTORIAL;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SPECIAL_FACTORIALTest {

    @Test
    void testSpecialFactorial() {
        SPECIAL_FACTORIAL sf = new SPECIAL_FACTORIAL();
        
        // Normal cases
        assertEquals(288, sf.special_factorial(4));
        assertEquals(1, sf.special_factorial(1));
        assertEquals(362880, sf.special_factorial(6));
        
        // Boundary values
        assertEquals(1, sf.special_factorial(2));
        assertEquals(1, sf.special_factorial(3));
        assertEquals(1, sf.special_factorial(5));
        
        // Edge cases
        assertEquals(1, sf.special_factorial(0));
        assertEquals(1, sf.special_factorial(10));
        
        // Negative numbers
        assertThrows(ArithmeticException.class, () -> sf.special_factorial(-1));
        assertThrows(ArithmeticException.class, () -> sf.special_factorial(-5));
    }
}