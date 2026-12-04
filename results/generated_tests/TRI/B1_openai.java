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
        assertArrayEquals(new int[]{1, 3, 2, 8, 3, 16, 4}, TRI.tri(6));
        assertArrayEquals(new int[]{1, 3, 2, 8, 3, 16, 4, 31}, TRI.tri(7));
    }

    @Test
    void resultContainsExactlyNPlusOneElements() {
        for (int n = 0; n <= 10; n++) {
            assertEquals(n + 1, TRI.tri(n).length);
        }
    }

    @Test
    void rejectsNegativeInput() {
        assertThrows(NegativeArraySizeException.class, () -> TRI.tri(-1));
    }
}