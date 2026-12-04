package humaneval;

import humaneval.correct.INT_TO_MINI_ROMAN;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class INT_TO_MINI_ROMANTest {

    @Test
    void testIntToMiniRoman() {
        // Examples from problem description
        assertEquals("xix", INT_TO_MINI_ROMAN.int_to_mini_roman(19));
        assertEquals("clii", INT_TO_MINI_ROMAN.int_to_mini_roman(152));
        assertEquals("cdxxvi", INT_TO_MINI_ROMAN.int_to_mini_roman(426));
        
        // Boundary values (Restrictions: 1 <= num <= 1000)
        assertEquals("i", INT_TO_MINI_ROMAN.int_to_mini_roman(1));
        assertEquals("m", INT_TO_MINI_ROMAN.int_to_mini_roman(1000));
        
        // Edge cases and individual symbols/subtractive notation
        assertEquals("iv", INT_TO_MINI_ROMAN.int_to_mini_roman(4));
        assertEquals("v", INT_TO_MINI_ROMAN.int_to_mini_roman(5));
        assertEquals("ix", INT_TO_MINI_ROMAN.int_to_mini_roman(9));
        assertEquals("x", INT_TO_MINI_ROMAN.int_to_mini_roman(10));
        assertEquals("xl", INT_TO_MINI_ROMAN.int_to_mini_roman(40));
        assertEquals("l", INT_TO_MINI_ROMAN.int_to_mini_roman(50));
        assertEquals("xc", INT_TO_MINI_ROMAN.int_to_mini_roman(90));
        assertEquals("c", INT_TO_MINI_ROMAN.int_to_mini_roman(100));
        assertEquals("cd", INT_TO_MINI_ROMAN.int_to_mini_roman(400));
        assertEquals("d", INT_TO_MINI_ROMAN.int_to_mini_roman(500));
        assertEquals("cm", INT_TO_MINI_ROMAN.int_to_mini_roman(900));

        // Additional complex numbers
        assertEquals("mmm", INT_TO_MINI_ROMAN.int_to_mini_roman(3000)); // Though spec says <= 1000, let's test what the implementation does if called. Wait, implementation doesn't throw exceptions for out of range inputs (it just computes based on the greedy algorithm). Let's verify valid range inputs thoroughly:
        assertEquals("cclxxxiv", INT_TO_MINI_ROMAN.int_to_mini_roman(284));
        assertEquals("dcclxxxix", INT_TO_MINI_ROMAN.int_to_mini_roman(789));
        assertEquals("cmxcix", INT_TO_MINI_ROMAN.int_to_mini_roman(999));
    }
}