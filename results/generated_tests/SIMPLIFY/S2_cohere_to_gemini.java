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
    void testSimplifyWithValidIntegerResult() {
        assertTrue(SIMPLIFY.simplify("2/3", "3/2"));
        assertTrue(SIMPLIFY.simplify("4/2", "3/1"));
    }

    @Test
    void testSimplifyWithNonIntegerResult() {
        assertFalse(SIMPLIFY.simplify("1/3", "1/3"));
        assertFalse(SIMPLIFY.simplify("2/5", "3/4"));
    }

    @Test
    void testSimplifyWithInvalidInputsThrowsException() {
        assertThrows(NumberFormatException.class, () -> SIMPLIFY.simplify("", "5/1"));
        assertThrows(NumberFormatException.class, () -> SIMPLIFY.simplify("1/5", ""));
        assertThrows(NumberFormatException.class, () -> SIMPLIFY.simplify("", ""));
    }
}