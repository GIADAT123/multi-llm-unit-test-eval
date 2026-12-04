package humaneval;

import humaneval.correct.MULTIPLY;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MULTIPLYTest {

    @Test
    void multipliesUnitDigitsForExamples() {
        assertEquals(16, MULTIPLY.multiply(148, 412));
        assertEquals(72, MULTIPLY.multiply(19, 28));
        assertEquals(0, MULTIPLY.multiply(2020, 1851));
        assertEquals(20, MULTIPLY.multiply(14, -15));
    }

    @Test
    void handlesZeroAndUnitDigitsAtBoundaries() {
        assertEquals(0, MULTIPLY.multiply(0, 123));
        assertEquals(0, MULTIPLY.multiply(123, 0));
        assertEquals(0, MULTIPLY.multiply(0, 0));
        assertEquals(1, MULTIPLY.multiply(1, 1));
        assertEquals(81, MULTIPLY.multiply(9, 9));
    }

    @Test
    void handlesNegativeNumbersByMagnitudeOfUnitDigits() {
        assertEquals(72, MULTIPLY.multiply(-19, 28));
        assertEquals(72, MULTIPLY.multiply(19, -28));
        assertEquals(72, MULTIPLY.multiply(-19, -28));
        assertEquals(20, MULTIPLY.multiply(-14, -15));
    }

    @Test
    void handlesIntegerBoundaries() {
        assertEquals(56, MULTIPLY.multiply(Integer.MIN_VALUE, Integer.MAX_VALUE));
        assertEquals(64, MULTIPLY.multiply(Integer.MIN_VALUE, Integer.MIN_VALUE));
        assertEquals(49, MULTIPLY.multiply(Integer.MAX_VALUE, Integer.MAX_VALUE));
    }
}