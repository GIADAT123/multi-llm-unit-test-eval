package humaneval;

import humaneval.correct.FIZZ_BUZZ;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FIZZ_BUZZTest {
    @Test
        public void test_gemini_0() {
            // For n <= 0, the loop does not run, so result should be 0.
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(0));
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(-5));
        }

    @Test
        public void test_gemini_1() {
            // Numbers from 0 to 9. 
            // i = 0 is divisible by 11 and 13 ("0" does not contain '7').
            // Other numbers < 10 are not divisible by 11 or 13.
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(10));
        }

    @Test
        public void test_gemini_2() {
            // Let's test a range that includes numbers containing '7' which are also divisible by 11 or 13.
            // 77 is divisible by 11 (77 = 11 * 7) and contains '7' (two '7's actually).
            // Let's check FIZZ_BUZZ up to 78.
            // i = 0: div by 11/13, no '7' -> count = 0
            // i = 77: div by 11 (77 % 11 == 0), contains '7' at index 0 and index 1 -> adds 2 to result.
            int result = FIZZ_BUZZ.fizz_buzz(78);
            assertEquals(2, result);
        }

    @Test
        public void test_gemini_3() {
            // Test up to 150 to ensure multiple conditions and loop executions work correctly.
            int result = FIZZ_BUZZ.fizz_buzz(150);
            assertTrue(result >= 0);
        }

    @Test
        void test_openai_0() {
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(0));
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(1));
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(11));
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(14));
        }

    @Test
        void test_openai_3() {
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(-100));
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(-1));
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(0));
            assertEquals(0, FIZZ_BUZZ.fizz_buzz(2));
        }
}
