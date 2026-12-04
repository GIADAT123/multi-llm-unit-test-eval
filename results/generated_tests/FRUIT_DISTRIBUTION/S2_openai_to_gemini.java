package humaneval;

import humaneval.correct.FRUIT_DISTRIBUTION;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FRUIT_DISTRIBUTIONTest {

    @Test
    void subtractsAppleAndOrangeCounts() {
        assertEquals(8, FRUIT_DISTRIBUTION.fruit_distribution("5 apples and 6 oranges", 19));
        assertEquals(2, FRUIT_DISTRIBUTION.fruit_distribution("0 apples and 1 oranges", 3));
        assertEquals(95, FRUIT_DISTRIBUTION.fruit_distribution("2 apples and 3 oranges", 100));
        assertEquals(19, FRUIT_DISTRIBUTION.fruit_distribution("100 apples and 1 oranges", 120));
    }

    @Test
    void handlesZeroAndBoundaryValues() {
        assertEquals(0, FRUIT_DISTRIBUTION.fruit_distribution("0 apples and 0 oranges", 0));
        assertEquals(7, FRUIT_DISTRIBUTION.fruit_distribution("0 apples and 0 oranges", 7));
        assertEquals(1, FRUIT_DISTRIBUTION.fruit_distribution("0 apples and 0 oranges", 1));
    }

    @Test
    void handlesNegativeCountsAndTotals() {
        assertEquals(10, FRUIT_DISTRIBUTION.fruit_distribution("-2 apples and 3 oranges", 11));
        assertEquals(7, FRUIT_DISTRIBUTION.fruit_distribution("2 apples and -3 oranges", 6));
        assertEquals(-6, FRUIT_DISTRIBUTION.fruit_distribution("2 apples and 3 oranges", -1));
    }

    @Test
    void handlesEmptyString() {
        assertEquals(12, FRUIT_DISTRIBUTION.fruit_distribution("", 12));
    }

    @Test
    void subtractsEveryIntegerTokenInTheInput() {
        assertEquals(7, FRUIT_DISTRIBUTION.fruit_distribution("10 apples, 2 oranges", 19));
        assertEquals(5, FRUIT_DISTRIBUTION.fruit_distribution("3 apples and 2 oranges plus 4", 14));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> FRUIT_DISTRIBUTION.fruit_distribution(null, 10));
    }
}