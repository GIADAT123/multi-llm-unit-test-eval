package humaneval;

import humaneval.correct.TRI;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TRITest {

    @Test
    void returnsTheSpecifiedSequenceForExample() {
        assertArrayEquals(new int[]{1, 3, 2, 8}, TRI.tri(3));
    }

    @Test
    void handlesBoundaryValues() {
        assertArrayEquals(new int[]{1}, TRI.tri(0));
        assertArrayEquals(new int[]{1, 3}, TRI.tri(1));
        assertArrayEquals(new int[]{1, 3, 2}, TRI.tri(2));
    }

    @Test
    void returnsCorrectValuesForLargerInputs() {
        // According to the implementation, tri(6) produces:
        // i=0: 1
        // i=1: 3
        // i=2 (even): 2 / 2 + 1 = 2
        // i=3 (odd): tri(2) + tri(1) + (3+3)/2 = 2 + 3 + 3 = 8
        // i=4 (even): 4 / 2 + 1 = 3
        // i=5 (odd): tri(4) + tri(3) + (5+3)/2 = 3 + 8 + 4 = 15
        // i=6 (even): 6 / 2 + 1 = 4
        // So tri(6) = [1, 3, 2, 8, 3, 15, 4]
        assertArrayEquals(new int[]{1, 3, 2, 8, 3, 15, 4}, TRI.tri(6));
        assertArrayEquals(new int[]{1, 3, 2, 8, 3, 15, 4, 31}, TRI.tri(7));
    }

    @Test
    void resultContainsExactlyNPlusOneElements() {
        for (int n = 0; n <= 10; n++) {
            assertEquals(n + 1, TRI.tri(n).length);
        }
    }

    @Test
    void rejectsNegativeInput() {
        // The implementation attempts to allocate `new int[n + 1]` where n = -1 results in `new int[0]`,
        // then checks `if(n == 0)` (false) and attempts `sequence[1] = 3`, throwing `ArrayIndexOutOfBoundsException`.
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> TRI.tri(-1));
    }
}