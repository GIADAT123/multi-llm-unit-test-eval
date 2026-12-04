package humaneval;

import humaneval.correct.DIGITS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DIGITSTest {

    @Test
    public void testDigits() {
        // Examples from problem description
        assertEquals(1, DIGITS.digits(1));
        assertEquals(0, DIGITS.digits(4));
        assertEquals(15, DIGITS.digits(235));

        // Additional test cases matching positive integers specifications
        assertEquals(0, DIGITS.digits(1248));
        assertEquals(0, DIGITS.digits(1024));
        assertEquals(15, DIGITS.digits(1235));
        assertEquals(0, DIGITS.digits(10248));
        assertEquals(1, DIGITS.digits(11111));
        assertEquals(0, DIGITS.digits(22222));
        assertEquals(15, DIGITS.digits(1235)); // 3 * 5 = 15
        assertEquals(3, DIGITS.digits(3));
        assertEquals(9, DIGITS.digits(33));
        assertEquals(27, DIGITS.digits(333));
        assertEquals(0, DIGITS.digits(24680));
        
        // Note: The problem states "Given a positive integer n". 
        // For inputs <= 0, the loop `while(n > 0)` doesn't run, odd_count is 0, so it returns 0.
        assertEquals(0, DIGITS.digits(0));
        assertEquals(0, DIGITS.digits(-1));
        assertEquals(0, DIGITS.digits(-1248));
    }
}