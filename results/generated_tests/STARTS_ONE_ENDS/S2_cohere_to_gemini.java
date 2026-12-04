package humaneval;

import humaneval.correct.STARTS_ONE_ENDS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class STARTS_ONE_ENDSTest {

    @Test
    void testStartsOneEnds() {
        // Edge case: n = 1
        // Numbers from 1 to 9 that start or end with 1: just [1] -> count = 1
        assertEquals(1, STARTS_ONE_ENDS.starts_one_ends(1));

        // Normal case: n = 2
        // Numbers from 10 to 99 starting with 1 (10-19: 10 numbers) 
        // or ending with 1 (11, 21, 31, 41, 51, 61, 71, 81, 91: 9 numbers)
        // Overlap: 11 is counted in both, so 10 + 9 - 1 = 18.
        assertEquals(18, STARTS_ONE_ENDS.starts_one_ends(2));

        // Boundary value: n = 3
        // (18) * 10^(3-2) = 18 * 10 = 180
        assertEquals(180, STARTS_ONE_ENDS.starts_one_ends(3));

        // Another case: n = 4
        // (18) * 10^(4-2) = 18 * 100 = 1800
        assertEquals(1800, STARTS_ONE_ENDS.starts_one_ends(4));
    }
}