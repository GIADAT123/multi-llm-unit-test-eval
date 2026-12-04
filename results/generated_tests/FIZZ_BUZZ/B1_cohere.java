package humaneval;

import humaneval.correct.FIZZ_BUZZ;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FIZZ_BUZZTest {

    @Test
    public void testFizzBuzz() {
        // Normal cases
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(10));
        assertEquals(1, FIZZ_BUZZ.fizz_buzz(11));
        assertEquals(2, FIZZ_BUZZ.fizz_buzz(13));
        assertEquals(3, FIZZ_BUZZ.fizz_buzz(27));

        // Boundary values
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(0));
        assertEquals(1, FIZZ_BUZZ.fizz_buzz(11));
        assertEquals(2, FIZZ_BUZZ.fizz_buzz(13));
        assertEquals(3, FIZZ_BUZZ.fizz_buzz(26));

        // Edge cases
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(-1));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(-10));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(Integer.MIN_VALUE));

        // Empty/null inputs
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(0));
    }
}