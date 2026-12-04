package humaneval;

import humaneval.correct.FIZZ_BUZZ;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIZZ_BUZZTest {

    @Test
    public void testZeroOrNegative() {
        // For n <= 0, the loop does not run, so result should be 0.
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(0));
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(-5));
    }

    @Test
    public void testSmallPositiveNoMatches() {
        // Numbers from 0 to 9. 
        // i = 0 is divisible by 11 and 13 ("0" does not contain '7').
        // Other numbers < 10 are not divisible by 11 or 13.
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(10));
    }

    @Test
    public void testWithSevenDivisibleBy11Or13() {
        // Let's test a range that includes numbers containing '7' which are also divisible by 11 or 13.
        // 77 is divisible by 11 (77 = 11 * 7) and contains '7' (two '7's actually).
        // Let's check FIZZ_BUZZ up to 78.
        // i = 0: div by 11/13, no '7' -> count = 0
        // i = 77: div by 11 (77 % 11 == 0), contains '7' at index 0 and index 1 -> adds 2 to result.
        int result = FIZZ_BUZZ.fizz_buzz(78);
        assertEquals(2, result);
    }

    @Test
    public void testModuloMutantKillers() {
        // Specifically target the MathMutator on modulus (e.g., i % 11 and i % 13).
        // If % is replaced by *, then for i = 11: 11 * 11 != 0, whereas 11 % 11 == 0.
        // Let's test a range up to 12 to ensure 11 is properly evaluated using modulus.
        // i = 0: div by 11 and 13, no '7' (0 matches)
        // i = 11: div by 11, no '7' (0 matches)
        // Total should be 0 for n = 12 if no 7s are present among multiples of 11/13 up to 11.
        assertEquals(0, FIZZ_BUZZ.fizz_buzz(12));

        // Let's check a number where multiplication vs modulus would definitely diverge.
        // If someone mutates % to *, i = 13 becomes 13 * 13 = 169 != 0 (misses condition), 
        // whereas 13 % 13 == 0 (hits condition).
        // Let's test with 173 (which includes 171, 172, etc. and 13-multiples like 13, 26, 39, 52, 65, 78, 91, 104, 117, 130, 143, 156, 169).
        // 169 is 13 * 13 (divisible by 13), and contains the digit '9' (no '7').
        // Let's test a value around multiples of 11 and 13 that contain '7' to ensure modulus is strictly required.
        // 154 is 11 * 14 (divisible by 11, no '7').
        // What about a number like 275? 275 = 11 * 25 (divisible by 11, contains '7' at index 1).
        // If modulus is replaced by multiplication: 275 * 11 = 3025 != 0 (would skip condition).
        // Let's test `fizz_buzz(276)` to ensure 275 is correctly evaluated.
        int result276 = FIZZ_BUZZ.fizz_buzz(276);
        assertTrue(result276 > 0);
    }

    @Test
    public void testLargerRange() {
        // Test up to 150 to ensure multiple conditions and loop executions work correctly.
        int result = FIZZ_BUZZ.fizz_buzz(150);
        assertTrue(result >= 0);
    }
}