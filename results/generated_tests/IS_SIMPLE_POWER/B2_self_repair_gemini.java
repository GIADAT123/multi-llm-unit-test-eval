package humaneval;

import humaneval.correct.IS_SIMPLE_POWER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_SIMPLE_POWERTest {

    @Test
    public void testExamplesFromSpecification() {
        // is_simple_power(1, 4) => true (4^0 = 1)
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 4));
        
        // is_simple_power(2, 2) => true (2^1 = 2)
        assertTrue(IS_SIMPLE_POWER.is_simple_power(2, 2));
        
        // is_simple_power(8, 2) => true (2^3 = 8)
        assertTrue(IS_SIMPLE_POWER.is_simple_power(8, 2));
        
        // is_simple_power(3, 2) => false
        assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 2));
        
        // is_simple_power(3, 1) => false
        assertFalse(IS_SIMPLE_POWER.is_simple_power(3, 1));
        
        // is_simple_power(5, 3) => false
        assertFalse(IS_SIMPLE_POWER.is_simple_power(5, 3));
    }

    @Test
    public void testBaseCasesWithOne() {
        // n = 1, x = 1 => true (1^int = 1)
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 1));
        
        // n = 1, x != 1 => false
        assertFalse(IS_SIMPLE_POWER.is_simple_power(0, 1));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(2, 1));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, 1));
    }

    @Test
    public void testZeroAndNegativeInputs() {
        // x = 0 with various n
        assertFalse(IS_SIMPLE_POWER.is_simple_power(0, 2));
        
        // x < 0 with various n
        assertFalse(IS_SIMPLE_POWER.is_simple_power(-8, 2));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(-1, 2));
        
        // n <= 0 with various x
        assertFalse(IS_SIMPLE_POWER.is_simple_power(4, 0));
        assertFalse(IS_SIMPLE_POWER.is_simple_power(4, -2));
    }

    @Test
    public void testHigherPowers() {
        // Powers of 3
        assertTrue(IS_SIMPLE_POWER.is_simple_power(1, 3)); // 3^0 = 1
        assertTrue(IS_SIMPLE_POWER.is_simple_power(3, 3)); // 3^1 = 3
        assertTrue(IS_SIMPLE_POWER.is_simple_power(9, 3)); // 3^2 = 9
        assertTrue(IS_SIMPLE_POWER.is_simple_power(27, 3)); // 3^3 = 27
        assertFalse(IS_SIMPLE_POWER.is_simple_power(18, 3));
    }
}