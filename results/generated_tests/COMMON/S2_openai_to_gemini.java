package humaneval;

import humaneval.correct.COMMON;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class COMMONTest {

    @Test
    void returnsSortedUniqueCommonElements() {
        assertArrayEquals(
                new int[]{1, 5, 653},
                COMMON.common(
                        new int[]{1, 4, 3, 34, 653, 2, 5},
                        new int[]{5, 7, 1, 5, 9, 653, 121}
                )
        );
    }

    @Test
    void handlesExampleWithUnsortedInputs() {
        assertArrayEquals(
                new int[]{2, 3},
                COMMON.common(new int[]{5, 3, 2, 8}, new int[]{3, 2})
        );
    }

    @Test
    void returnsEmptyWhenThereAreNoCommonElements() {
        assertArrayEquals(
                new int[0],
                COMMON.common(new int[]{1, 2, 3}, new int[]{4, 5, 6})
        );
    }

    @Test
    void returnsEmptyWhenEitherInputIsEmpty() {
        assertArrayEquals(new int[0], COMMON.common(new int[0], new int[]{1, 2}));
        assertArrayEquals(new int[0], COMMON.common(new int[]{1, 2}, new int[0]));
        assertArrayEquals(new int[0], COMMON.common(new int[0], new int[0]));
    }

    @Test
    void returnsUniqueMatchesDespiteDuplicatesInBothInputs() {
        assertArrayEquals(
                new int[]{2, 5},
                COMMON.common(new int[]{5, 2, 5, 2, 5}, new int[]{2, 5, 2, 5})
        );
    }

    @Test
    void handlesNegativeAndBoundaryIntegerValues() {
        assertArrayEquals(
                new int[]{Integer.MIN_VALUE, -3, 0, Integer.MAX_VALUE},
                COMMON.common(
                        new int[]{Integer.MAX_VALUE, -3, 0, Integer.MIN_VALUE, -8},
                        new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE, -3, 9}
                )
        );
    }

    @Test
    void handlesSingleElementInputs() {
        assertArrayEquals(new int[]{7}, COMMON.common(new int[]{7}, new int[]{7}));
        assertArrayEquals(new int[0], COMMON.common(new int[]{7}, new int[]{8}));
    }

    @Test
    void handlesNullInputsByThrowingNullPointerException() {
        assertThrows(NullPointerException.class, () -> COMMON.common(null, new int[]{1}));
        assertThrows(NullPointerException.class, () -> COMMON.common(new int[]{1}, null));
        assertThrows(NullPointerException.class, () -> COMMON.common(null, null));
    }
}