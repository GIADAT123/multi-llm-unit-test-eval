package humaneval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import humaneval.correct.TRUNCATE_NUMBER;

public class TRUNCATE_NUMBERTest {

    @Test
    public void testPositiveDecimalNumber() {
        // Normal case with positive fractional part
        assertEquals(0.3, TRUNCATE_NUMBER.truncate_number(3.3), 1e-6);
    }

    @Test
    public void testWholeNumber() {
        // Boundary case where fractional part is zero
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(4.0), 1e-6);
    }

    @Test
    public void testZero() {
        // Edge case: zero
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(0.0), 1e-6);
    }

    @Test
    public void testNegativeDecimalNumber() {
        // Negative number case
        // Note: In Java, -3.5 % 1.0 evaluates to -0.5
        assertEquals(-0.5, TRUNCATE_NUMBER.truncate_number(-3.5), 1e-6);
    }

    @Test
    public void testSmallFractionalNumber() {
        // Edge case: number less than 1
        assertEquals(0.25, TRUNCATE_NUMBER.truncate_number(0.25), 1e-6);
    }
}