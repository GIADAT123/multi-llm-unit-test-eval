package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.TRUNCATE_NUMBER;

public class TRUNCATE_NUMBERTest {

    @Test
    public void testTruncateNumber() {
        // Delta for floating-point comparisons
        double delta = 1e-9;

        // Normal cases
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(1.0), delta, "Should return 0.0 for 1.0");
        assertEquals(0.5, TRUNCATE_NUMBER.truncate_number(1.5), delta, "Should return 0.5 for 1.5");
        assertEquals(0.75, TRUNCATE_NUMBER.truncate_number(2.75), delta, "Should return 0.75 for 2.75");

        // Boundary values
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(0.0), delta, "Should return 0.0 for 0.0");
        assertEquals(0.99999, TRUNCATE_NUMBER.truncate_number(1.99999), delta, "Should return 0.99999 for 1.99999");
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(1000000.0), delta, "Should return 0.0 for 1000000.0");

        // Edge cases
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(Double.MAX_VALUE), delta, "Should return 0.0 for Double.MAX_VALUE");
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(Double.MIN_VALUE), delta, "Should return 0.0 for Double.MIN_VALUE");

        // Negative numbers
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(-1.0), delta, "Should return 0.0 for -1.0");
        assertEquals(-0.5, TRUNCATE_NUMBER.truncate_number(-1.5), delta, "Should return -0.5 for -1.5");
        assertEquals(-0.25, TRUNCATE_NUMBER.truncate_number(-2.25), delta, "Should return -0.25 for -2.25");
    }
}