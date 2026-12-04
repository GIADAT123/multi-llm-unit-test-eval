package humaneval;

import humaneval.correct.TRUNCATE_NUMBER;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TRUNCATE_NUMBERTest {

    @Test
    void truncatesFractionalPartsOfPositiveNumbers() {
        assertEquals(0.5, TRUNCATE_NUMBER.truncate_number(3.5), 0.0);
        assertEquals(0.25, TRUNCATE_NUMBER.truncate_number(12.25), 0.0);
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(7.0), 0.0);
    }

    @Test
    void truncatesFractionalPartsOfNegativeNumbers() {
        assertEquals(-0.5, TRUNCATE_NUMBER.truncate_number(-3.5), 0.0);
        assertEquals(-0.25, TRUNCATE_NUMBER.truncate_number(-12.25), 0.0);
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(-7.0), 0.0);
    }

    @Test
    void handlesValuesBetweenNegativeOneAndOne() {
        assertEquals(0.75, TRUNCATE_NUMBER.truncate_number(0.75), 0.0);
        assertEquals(-0.75, TRUNCATE_NUMBER.truncate_number(-0.75), 0.0);
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(0.0), 0.0);
    }

    @Test
    void handlesSmallAndLargeFiniteValues() {
        assertEquals(0.125, TRUNCATE_NUMBER.truncate_number(1.125), 0.0);
        assertEquals(-0.125, TRUNCATE_NUMBER.truncate_number(-1.125), 0.0);
        assertEquals(0.0, TRUNCATE_NUMBER.truncate_number(Double.MAX_VALUE), 0.0);
    }

    @Test
    void propagatesNanAndHandlesInfinities() {
        assertTrue(Double.isNaN(TRUNCATE_NUMBER.truncate_number(Double.NaN)));
        assertTrue(Double.isNaN(TRUNCATE_NUMBER.truncate_number(Double.POSITIVE_INFINITY)));
        assertTrue(Double.isNaN(TRUNCATE_NUMBER.truncate_number(Double.NEGATIVE_INFINITY)));
    }
}