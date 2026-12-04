package humaneval;

import humaneval.correct.SOLVE_STRING;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SOLVE_STRINGTest {

    @Test
    public void testSolveString() {
        assertEquals("AB", SOLVE_STRING.solve_string("ab"));
        assertEquals("4321", SOLVE_STRING.solve_string("1234"));
        assertEquals("#A@c", SOLVE_STRING.solve_string("#a@C"));
        assertEquals("1234", SOLVE_STRING.solve_string("4321"));
        assertEquals("", SOLVE_STRING.solve_string(""));
        assertEquals("1234", SOLVE_STRING.solve_string("1234567890"));
        assertEquals("9876543210", SOLVE_STRING.solve_string("0123456789"));
        assertEquals("!@#$%^&*()", SOLVE_STRING.solve_string("!@#$%^&*()"));
        assertEquals("1234567890", SOLVE_STRING.solve_string("0987654321"));
        assertEquals("1234567890", SOLVE_STRING.solve_string("1234567890"));
    }
}