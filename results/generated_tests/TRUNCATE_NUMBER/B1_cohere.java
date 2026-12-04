package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.TRUNCATE_NUMBER;

public class TRUNCATE_NUMBERTest {

    @Test
    public void testTruncateNumber() {
        // Normal cases
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(1.0), "Should return 0.0 for 1.0");
        assertEquals(0.5, TRUNCATE_NUMBER.truncate_number(1.5), "Should return 0.5 for 1.5");
        assertEquals(0.75, TRUNCATE_NUMBER.truncate_number(2.75), "Should return 0.75 for 2.75");

        // Boundary values
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(0.0), "Should return 0.0 for 0.0");
        assertEquals(0.99999, TRUNCATE_NUMBER.truncate_number(1.99999), "Should return 0.99999 for 1.99999");
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(1000000.0), "Should return 0.0 for 1000000.0");

        // Edge cases
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(Double.MAX_VALUE), "Should return 0.0 for Double.MAX_VALUE");
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(Double.MIN_VALUE), "Should return 0.0 for Double.MIN_VALUE");

        // Negative numbers
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(-1.0), "Should return 0.0 for -1.0");
        assertEquals(0.5, TRUNCATE_NUMBER.truncate_number(-1.5), "Should return 0.5 for -1.5");
        assertEquals(0.25, TRUNCATE_NUMBER.truncate_number(-2.25), "Should return 0.25 for -2.25");

        // Empty/null inputs (not applicable for this function)
    }
}