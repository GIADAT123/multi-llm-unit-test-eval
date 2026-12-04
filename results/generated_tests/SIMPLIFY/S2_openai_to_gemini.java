package humaneval;

import humaneval.correct.SIMPLIFY;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SIMPLIFYTest {

    @Test
    void returnsTrueWhenProductIsAWholeNumber() {
        assertTrue(SIMPLIFY.simplify("1/5", "5/1"));
        assertTrue(SIMPLIFY.simplify("2/3", "3/2"));
        assertTrue(SIMPLIFY.simplify("3/4", "8/3"));
        assertTrue(SIMPLIFY.simplify("7/10", "10/7"));
        assertTrue(SIMPLIFY.simplify("12/1", "3/2"));
    }

    @Test
    void returnsFalseWhenProductIsNotAWholeNumber() {
        assertFalse(SIMPLIFY.simplify("1/6", "2/1"));
        assertFalse(SIMPLIFY.simplify("7/10", "10/2"));
        assertFalse(SIMPLIFY.simplify("1/2", "1/2"));
        assertFalse(SIMPLIFY.simplify("2/3", "3/4"));
    }

    @Test
    void handlesSmallAndBoundaryValues() {
        assertTrue(SIMPLIFY.simplify("1/1", "1/1"));
        assertTrue(SIMPLIFY.simplify("1/2", "2/1"));
        assertTrue(SIMPLIFY.simplify("1/1", "100/1"));
        assertFalse(SIMPLIFY.simplify("1/100", "1/1"));
    }

    @Test
    void handlesValidFractionsWithLargeNumeratorsAndDenominators() {
        assertTrue(SIMPLIFY.simplify("1000/999", "999/1000"));
        assertFalse(SIMPLIFY.simplify("999/1000", "999/1000"));
    }

    @Test
    void rejectsEmptyAndNullInputs() {
        assertThrows(RuntimeException.class, () -> SIMPLIFY.simplify("", "1/1"));
        assertThrows(RuntimeException.class, () -> SIMPLIFY.simplify("1/1", ""));
        assertThrows(RuntimeException.class, () -> SIMPLIFY.simplify(null, "1/1"));
        assertThrows(RuntimeException.class, () -> SIMPLIFY.simplify("1/1", null));
    }
}