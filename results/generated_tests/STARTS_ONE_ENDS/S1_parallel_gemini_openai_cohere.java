package humaneval;

import humaneval.correct.STARTS_ONE_ENDS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class STARTS_ONE_ENDSTest {
    @Test
        public void test_gemini_0() {
            // For n = 1, the 1-digit positive integers are 1 through 9.
            // Only the number 1 starts or ends with 1.
            assertEquals(1, STARTS_ONE_ENDS.starts_one_ends(1));
        }

    @Test
        public void test_gemini_1() {
            // For n = 2:
            // Starts with 1: 10-19 (10 numbers)
            // Ends with 1: 11, 21, 31, 41, 51, 61, 71, 81, 91 (9 numbers)
            // Overlap (starts and ends with 1): 11 (counted once)
            // Total = 10 + 9 - 1 = 18
            assertEquals(18, STARTS_ONE_ENDS.starts_one_ends(2));
        }

    @Test
        public void test_gemini_2() {
            // For n = 3: formula yields (10 + 9 - 1) * 10^(3-2) = 18 * 10 = 180
            assertEquals(180, STARTS_ONE_ENDS.starts_one_ends(3));
        }

    @Test
        public void test_gemini_3() {
            // For n = 4: formula yields 18 * 10^2 = 1800
            assertEquals(1800, STARTS_ONE_ENDS.starts_one_ends(4));
        }

    @Test
        public void test_gemini_4() {
            // For n = 5: formula yields 18 * 10^3 = 18000
            assertEquals(18000, STARTS_ONE_ENDS.starts_one_ends(5));
        }

    @Test
        void test_openai_0() {
            assertEquals(1, STARTS_ONE_ENDS.starts_one_ends(1));
        }

    @Test
        void test_openai_1() {
            // 10 through 19 start with 1; 11, 21, ..., 91 end with 1.
            // The overlap at 11 is counted once.
            assertEquals(18, STARTS_ONE_ENDS.starts_one_ends(2));
        }

    @Test
        void test_openai_2() {
            assertEquals(180, STARTS_ONE_ENDS.starts_one_ends(3));
        }

    @Test
        void test_openai_3() {
            assertEquals(1_800, STARTS_ONE_ENDS.starts_one_ends(4));
            assertEquals(18_000, STARTS_ONE_ENDS.starts_one_ends(5));
        }

    @Test
        void test_openai_4() {
            // The specification applies only to positive n, so no result is asserted.
            assertDoesNotThrow(() -> STARTS_ONE_ENDS.starts_one_ends(0));
            assertDoesNotThrow(() -> STARTS_ONE_ENDS.starts_one_ends(-1));
        }
}
