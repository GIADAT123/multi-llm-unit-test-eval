package humaneval;

import humaneval.correct.DIGITS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DIGITSTest {

    @Test
    public void testDigits() {
        assertEquals(1, DIGITS.digits(1));
        assertEquals(0, DIGITS.digits(4));
        assertEquals(15, DIGITS.digits(235));
        assertEquals(0, DIGITS.digits(1248));
        assertEquals(0, DIGITS.digits(0));
        assertEquals(0, DIGITS.digits(1024));
        assertEquals(15, DIGITS.digits(1235));
        assertEquals(0, DIGITS.digits(10248));
        assertEquals(1, DIGITS.digits(11111));
        assertEquals(0, DIGITS.digits(22222));
        assertEquals(1, DIGITS.digits(12345));
        assertEquals(0, DIGITS.digits(24680));
        assertEquals(1, DIGITS.digits(1));
        assertEquals(0, DIGITS.digits(4));
        assertEquals(15, DIGITS.digits(235));
        assertEquals(0, DIGITS.digits(-1248));
        assertEquals(0, DIGITS.digits(-1024));
        assertEquals(1, DIGITS.digits(-11111));
        assertEquals(0, DIGITS.digits(-22222));
    }
}