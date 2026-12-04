package humaneval;

import humaneval.correct.STARTS_ONE_ENDS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class STARTS_ONE_ENDSTest {

    @Test
    void testStartsOneEnds() {
        // Normal case
        assertEquals(10, STARTS_ONE_ENDS.starts_one_ends(2));

        // Boundary value
        assertEquals(100, STARTS_ONE_ENDS.starts_one_ends(3));

        // Edge case: n = 1
        assertEquals(1, STARTS_ONE_ENDS.starts_one_ends(1));

        // Negative number
        assertThrows(IllegalArgumentException.class, () -> STARTS_ONE_ENDS.starts_one_ends(-1));

        // Large number
        assertEquals(10000000000L, STARTS_ONE_ENDS.starts_one_ends(10));
    }
}