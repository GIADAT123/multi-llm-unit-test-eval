package humaneval;

import humaneval.correct.CHANGE_BASE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CHANGE_BASETest {

    @Test
    void convertsExamplesFromSpecification() {
        assertEquals("22", CHANGE_BASE.change_base(8, 3));
        assertEquals("1000", CHANGE_BASE.change_base(8, 2));
        assertEquals("111", CHANGE_BASE.change_base(7, 2));
    }

    @Test
    void convertsOtherPositiveNumbers() {
        assertEquals("10", CHANGE_BASE.change_base(9, 9));
        assertEquals("100", CHANGE_BASE.change_base(16, 4));
        assertEquals("123", CHANGE_BASE.change_base(38, 5));
        assertEquals("10", CHANGE_BASE.change_base(2, 2));
    }

    @Test
    void zeroProducesAnEmptyString() {
        assertEquals("", CHANGE_BASE.change_base(0, 2));
        assertEquals("", CHANGE_BASE.change_base(0, 9));
    }

    @Test
    void negativeNumberProducesAnEmptyString() {
        assertEquals("", CHANGE_BASE.change_base(-1, 2));
        assertEquals("", CHANGE_BASE.change_base(-25, 3));
    }

    @Test
    void baseOneProducesRepeatedZeroDigitsForPositiveInput() {
        assertEquals("000", CHANGE_BASE.change_base(3, 1));
    }
}