package humaneval;

import humaneval.correct.INT_TO_MINI_ROMAN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class INT_TO_MINI_ROMANTest {

    @Test
    void testIntToMiniRoman() {
        INT_TO_MINI_ROMAN roman = new INT_TO_MINI_ROMAN();
        
        // Normal cases
        assertEquals("xix", roman.int_to_mini_roman(19));
        assertEquals("clii", roman.int_to_mini_roman(152));
        assertEquals("cdxxvi", roman.int_to_mini_roman(426));
        
        // Boundary values
        assertEquals("i", roman.int_to_mini_roman(1));
        assertEquals("m", roman.int_to_mini_roman(1000));
        
        // Edge cases
        assertEquals("x", roman.int_to_mini_roman(10));
        assertEquals("l", roman.int_to_mini_roman(50));
        assertEquals("c", roman.int_to_mini_roman(100));
        
        // Negative numbers
        assertThrows(IllegalArgumentException.class, () -> roman.int_to_mini_roman(-1));
        assertThrows(IllegalArgumentException.class, () -> roman.int_to_mini_roman(0));
        assertThrows(IllegalArgumentException.class, () -> roman.int_to_mini_roman(1001));
    }
}