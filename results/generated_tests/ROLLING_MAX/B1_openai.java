package humaneval;

import humaneval.correct.ROLLING_MAX;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ROLLING_MAXTest {

    @Test
    void returnsRunningMaximumForIncreasingNumbers() {
        assertEquals(
                Arrays.asList(1, 2, 3, 4),
                ROLLING_MAX.rolling_max(Arrays.asList(1, 2, 3, 4))
        );
    }

    @Test
    void returnsRunningMaximumForDecreasingNumbers() {
        assertEquals(
                Arrays.asList(4, 4, 4, 4),
                ROLLING_MAX.rolling_max(Arrays.asList(4, 3, 2, 1))
        );
    }

    @Test
    void handlesMixedPositiveAndNegativeNumbers() {
        assertEquals(
                Arrays.asList(-3, -3, 5, 5, 5, 8),
                ROLLING_MAX.rolling_max(Arrays.asList(-3, -7, 5, 2, -1, 8))
        );
    }

    @Test
    void handlesAllNegativeNumbers() {
        assertEquals(
                Arrays.asList(-5, -2, -2, -1),
                ROLLING_MAX.rolling_max(Arrays.asList(-5, -2, -9, -1))
        );
    }

    @Test
    void handlesDuplicateValues() {
        assertEquals(
                Arrays.asList(6, 6, 6, 7, 7),
                ROLLING_MAX.rolling_max(Arrays.asList(6, 6, 4, 7, 7))
        );
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertEquals(
                Arrays.asList(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE),
                ROLLING_MAX.rolling_max(Arrays.asList(
                        Integer.MIN_VALUE,
                        Integer.MIN_VALUE,
                        Integer.MAX_VALUE,
                        Integer.MAX_VALUE
                ))
        );
    }

    @Test
    void handlesSingleElement() {
        assertEquals(
                Collections.singletonList(-42),
                ROLLING_MAX.rolling_max(Collections.singletonList(-42))
        );
    }

    @Test
    void returnsEmptyListForEmptyInput() {
        assertEquals(Collections.emptyList(), ROLLING_MAX.rolling_max(Collections.emptyList()));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> ROLLING_MAX.rolling_max(null));
    }

    @Test
    void nullElementThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> ROLLING_MAX.rolling_max(Arrays.asList(1, null, 2))
        );
    }
}