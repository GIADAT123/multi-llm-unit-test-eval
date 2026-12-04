package humaneval;

import humaneval.correct.MULTIPLY;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MULTIPLYTest {

    @Test
    public void testMultiplyPositiveNumbers() {
        assertEquals(16, MULTIPLY.multiply(148, 412));
    }

    @Test
    public void testMultiplyNegativeNumbers() {
        assertEquals(20, MULTIPLY.multiply(14, -15));
    }

    @Test
    public void testMultiplyZero() {
        assertEquals(0, MULTIPLY.multiply(2020, 1851));
    }

    @Test
    public void testMultiplyBoundaryValues() {
        assertEquals(72, MULTIPLY.multiply(19, 28));
    }
}