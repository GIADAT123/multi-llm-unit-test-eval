package humaneval;

import humaneval.correct.STARTS_ONE_ENDS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STARTS_ONE_ENDSTest {

    @Test
    public void testOneDigit() {
        // For n = 1, the 1-digit positive integers are 1 through 9.
        // Only the number 1 starts or ends with 1.
        assertEquals(1, STARTS_ONE_ENDS.starts_one_ends(1));
    }

    @Test
    public void testTwoDigits() {
        // For n = 2:
        // Starts with 1: 10-19 (10 numbers)
        // Ends with 1: 11, 21, 31, 41, 51, 61, 71, 81, 91 (9 numbers)
        // Overlap (starts and ends with 1): 11 (counted once)
        // Total = 10 + 9 - 1 = 18
        assertEquals(18, STARTS_ONE_ENDS.starts_one_ends(2));
    }

    @Test
    public void testThreeDigits() {
        // For n = 3: formula yields (10 + 9 - 1) * 10^(3-2) = 18 * 10 = 180
        assertEquals(180, STARTS_ONE_ENDS.starts_one_ends(3));
    }

    @Test
    public void testFourDigits() {
        // For n = 4: formula yields 18 * 10^2 = 1800
        assertEquals(1800, STARTS_ONE_ENDS.starts_one_ends(4));
    }

    @Test
    public void testFiveDigits() {
        // For n = 5: formula yields 18 * 10^3 = 18000
        assertEquals(18000, STARTS_ONE_ENDS.starts_one_ends(5));
    }
}