package humaneval;

import humaneval.correct.MULTIPLY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MULTIPLYTest {

    @Test
    public void testExample1() {
        assertEquals(16, MULTIPLY.multiply(148, 412));
    }

    @Test
    public void testExample2() {
        assertEquals(72, MULTIPLY.multiply(19, 28));
    }

    @Test
    public void testExample3() {
        assertEquals(0, MULTIPLY.multiply(2020, 1851));
    }

    @Test
    public void testExample4() {
        assertEquals(20, MULTIPLY.multiply(14, -15));
    }

    @Test
    public void testBothNegative() {
        assertEquals(35, MULTIPLY.multiply(-5, -7));
    }

    @Test
    public void testFirstNegative() {
        assertEquals(24, MULTIPLY.multiply(-4, 6));
    }

    @Test
    public void testZeroInputs() {
        assertEquals(0, MULTIPLY.multiply(0, 0));
        assertEquals(0, MULTIPLY.multiply(10, 0));
        assertEquals(0, MULTIPLY.multiply(0, 15));
    }

    @Test
    public void testSingleDigitNumbers() {
        assertEquals(9, MULTIPLY.multiply(3, 3));
        assertEquals(8, MULTIPLY.multiply(2, 4));
    }
}