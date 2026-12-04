package humaneval;

import humaneval.correct.STARTS_ONE_ENDS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class STARTS_ONE_ENDSTest {

    @Test
    void countsOneDigitPositiveIntegers() {
        assertEquals(1, STARTS_ONE_ENDS.starts_one_ends(1));
    }

    @Test
    void countsTwoDigitPositiveIntegers() {
        // 10 through 19 start with 1; 11, 21, ..., 91 end with 1.
        // The overlap at 11 is counted once.
        assertEquals(18, STARTS_ONE_ENDS.starts_one_ends(2));
    }

    @Test
    void countsThreeDigitPositiveIntegers() {
        assertEquals(180, STARTS_ONE_ENDS.starts_one_ends(3));
    }

    @Test
    void countsLargerDigitLengths() {
        assertEquals(1_800, STARTS_ONE_ENDS.starts_one_ends(4));
        assertEquals(18_000, STARTS_ONE_ENDS.starts_one_ends(5));
    }

    @Test
    void zeroAndNegativeLengthsAreOutsideTheSpecifiedDomain() {
        // The specification applies only to positive n, so no result is asserted.
        assertDoesNotThrow(() -> STARTS_ONE_ENDS.starts_one_ends(0));
        assertDoesNotThrow(() -> STARTS_ONE_ENDS.starts_one_ends(-1));
    }
}