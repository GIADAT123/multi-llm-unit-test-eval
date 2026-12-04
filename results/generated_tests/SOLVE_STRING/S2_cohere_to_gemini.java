package humaneval;

import humaneval.correct.SOLVE_STRING;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SOLVE_STRINGTest {

    @Test
    public void testSolveString() {
        // Examples from problem description
        assertEquals("AB", SOLVE_STRING.solve_string("ab"));
        assertEquals("4321", SOLVE_STRING.solve_string("1234"));
        assertEquals("#A@c", SOLVE_STRING.solve_string("#a@C"));

        // Additional test cases for mixed letters and non-letters (case toggling)
        assertEquals("aBcD", SOLVE_STRING.solve_string("AbCd"));
        assertEquals("HeLlO wOrLd!", SOLVE_STRING.solve_string("hElLo WoRlD!"));
        assertEquals("cAsE", SOLVE_STRING.solve_string("CaSe"));

        // Test cases for strings with NO letters (should reverse the entire string)
        assertEquals("4321", SOLVE_STRING.solve_string("1234"));
        assertEquals("9876543210", SOLVE_STRING.solve_string("0123456789"));
        assertEquals("!@#$%^&*()", SOLVE_STRING.solve_string("()*)&^%$#@!"));
        assertEquals("0987654321", SOLVE_STRING.solve_string("1234567890"));

        // Edge cases
        assertEquals("", SOLVE_STRING.solve_string(""));
        assertEquals("A", SOLVE_STRING.solve_string("a"));
        assertEquals("a", SOLVE_STRING.solve_string("A"));
        assertEquals("1", SOLVE_STRING.solve_string("1"));
        assertEquals("!", SOLVE_STRING.solve_string("!"));
    }
}