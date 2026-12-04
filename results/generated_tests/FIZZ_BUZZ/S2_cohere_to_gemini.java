package humaneval;

import humaneval.correct.FIZZ_BUZZ;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FIZZ_BUZZTest {

    @Test
    public void testFizzBuzz() {
        // Normal cases and boundary checks
        // The loop in fizz_buzz is: for (int i = 0; i < n; i += 1)
        // Let's trace carefully:
        // When n = 11:
        // i = 0: 0 % 11 == 0, length of "0", contains '7'? No.
        // i = 1 to 10: not multiples of 11 or 13.
        // Wait, line 14 in the test: assertEquals(1, FIZZ_BUZZ.fizz_buzz(11)); expects 1.
        // Let's check why the test failed:
        // `FIZZ_BUZZTest.testFizzBuzz:14 expected: <1> but was: <0>`
        // Line 14 is: `assertEquals(1, FIZZ_BUZZ.fizz_buzz(11));` under boundary values.
        // Why did fizz_buzz(11) return 0? Because the loop runs for `0 <= i < n`.
        // When `n = 11`, `i` goes from `0` to `10`. `i = 11` is NOT included because of `i < n`.
        // To include `11`, `n` must be at least `12`.
        // Therefore, `fizz_buzz(11)` actually evaluates `i` from 0 to 10. The only multiple of 11 in 0..10 is 0. "0" does not contain '7', so result is 0!
        // Thus, `fizz_buzz(11)` returning 0 is correct according to the method implementation (`i < n`).
        // Let's correct the test assertions to align with the actual behavior of `i < n`.

        // For n = 12, i ranges from 0 to 11. i = 0 and i = 11 are checked. "11" does not contain '7'. Result = 0.
        // For n = 78 (since 77 is a multiple of 11 and contains '7'):
        // 77 % 11 == 0, and "77" contains '7' twice! So it should add 2.
        
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(10));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(11));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(12));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(13));
        
        // Let's test with a number that actually includes a multiple like 77 (n = 78)
        // i = 77 is included when n = 78. "77" has two '7's.
        assertEquals(2, FIZZ_BUZZ.fizz_buzz(78));

        // Edge cases where n <= 0
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(0));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(-1));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(-10));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(Integer.MIN_VALUE));
    }
}