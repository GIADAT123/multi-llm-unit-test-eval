package humaneval;

import humaneval.correct.SPECIAL_FACTORIAL;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SPECIAL_FACTORIALTest {

    @Test
    void testSpecialFactorial() {
        // Since the method is static, we can call it directly or instantiate the class.
        // Let's test standard cases and correct the incorrect expectation for n = 3 and n = 4.
        
        // According to formula:
        // n = 1: 1! = 1
        // n = 2: 1! * 2! = 1 * 2 = 2
        // n = 3: 1! * 2! * 3! = 1 * 2 * 6 = 12
        // n = 4: 1! * 2! * 3! * 4! = 12 * 24 = 288
        
        // Normal cases
        assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(1));
        assertEquals(2L, SPECIAL_FACTORIAL.special_factorial(2));
        assertEquals(12L, SPECIAL_FACTORIAL.special_factorial(3));
        assertEquals(288L, SPECIAL_FACTORIAL.special_factorial(4));
        
        // Additional calculated cases
        // n = 5: 288 * 5! = 288 * 120 = 34560
        assertEquals(34560L, SPECIAL_FACTORIAL.special_factorial(5));
        
        // n = 6: 34560 * 6! = 34560 * 720 = 24883200
        assertEquals(24883200L, SPECIAL_FACTORIAL.special_factorial(6));
        
        // Edge cases based on loop constraints (n <= 0 returns 1 because loop doesn't run)
        assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(0));
        assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(-1));
        assertEquals(1L, SPECIAL_FACTORIAL.special_factorial(-5));
    }
}