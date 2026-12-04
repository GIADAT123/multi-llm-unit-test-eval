package humaneval;

import humaneval.correct.ROUNDED_AVG;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ROUNDED_AVGTest {

    @Test
    void computesAverageAndReturnsItsBinaryRepresentation() {
        assertEquals("11", ROUNDED_AVG.rounded_avg(1, 5));
        assertEquals("101", ROUNDED_AVG.rounded_avg(4, 6));
        assertEquals("1010", ROUNDED_AVG.rounded_avg(10, 10));
    }

    @Test
    void roundsHalfDownAndRoundsValuesAboveHalfUp() {
        assertEquals("10", ROUNDED_AVG.rounded_avg(2, 3)); // 2.5 rounds down
        assertEquals("11", ROUNDED_AVG.rounded_avg(3, 4)); // 3.5 rounds down
        assertEquals("100", ROUNDED_AVG.rounded_avg(4, 5)); // 4.5 rounds down
        assertEquals("11", ROUNDED_AVG.rounded_avg(2, 4)); // 3.0
        assertEquals("100", ROUNDED_AVG.rounded_avg(3, 5)); // 4.0
    }

    @Test
    void handlesSingleElementRanges() {
        assertEquals("1", ROUNDED_AVG.rounded_avg(1, 1));
        assertEquals("10", ROUNDED_AVG.rounded_avg(2, 2));
        assertEquals("1111", ROUNDED_AVG.rounded_avg(15, 15));
    }

    @Test
    void returnsMinusOneWhenStartExceedsEnd() {
        assertEquals("-1", ROUNDED_AVG.rounded_avg(7, 5));
        assertEquals("-1", ROUNDED_AVG.rounded_avg(2, 1));
    }

    @Test
    void handlesPositiveBoundaryValues() {
        assertEquals("1", ROUNDED_AVG.rounded_avg(1, 2));
        assertEquals("11111111", ROUNDED_AVG.rounded_avg(255, 255));
    }

    @Test
    void handlesZeroAndNegativeArgumentsAsImplemented() {
        assertEquals("0", ROUNDED_AVG.rounded_avg(0, 0));
        assertEquals("-1", ROUNDED_AVG.rounded_avg(0, -1));
        assertEquals("-1", ROUNDED_AVG.rounded_avg(-2, -3));
    }

    @Test
    void acceptsPrimitiveIntegerInputsOnly() {
        // The method takes primitive int arguments, so null and empty inputs do not apply.
        assertEquals("1", ROUNDED_AVG.rounded_avg(1, 1));
    }
}