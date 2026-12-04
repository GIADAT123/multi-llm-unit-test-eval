package humaneval;

import humaneval.correct.SIMPLIFY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SIMPLIFYTest {

    @Test
    void testSimplifyPositive() {
        assertTrue(SIMPLIFY.simplify("1/5", "5/1"));
    }

    @Test
    void testSimplifyNegative() {
        assertFalse(SIMPLIFY.simplify("1/6", "2/1"));
    }

    @Test
    void testSimplifyBoundary() {
        assertFalse(SIMPLIFY.simplify("7/10", "10/2"));
    }

    @Test
    void testSimplifyEdgeCase() {
        assertTrue(SIMPLIFY.simplify("1/1", "1/1"));
    }

    @Test
    void testSimplifyWithNegativeNumbers() {
        assertFalse(SIMPLIFY.simplify("-1/5", "5/1"));
        assertFalse(SIMPLIFY.simplify("1/5", "-5/1"));
        assertFalse(SIMPLIFY.simplify("-1/5", "-5/1"));
    }

    @Test
    void testSimplifyWithEmptyInputs() {
        assertThrows(ArithmeticException.class, () -> SIMPLIFY.simplify("", "5/1"));
        assertThrows(ArithmeticException.class, () -> SIMPLIFY.simplify("1/5", ""));
        assertThrows(ArithmeticException.class, () -> SIMPLIFY.simplify("", ""));
    }
}