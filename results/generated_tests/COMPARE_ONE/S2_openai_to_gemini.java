package humaneval;

import humaneval.correct.COMPARE_ONE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class COMPARE_ONETest {

    @Test
    void comparesIntegerAndFloatingPointValues() {
        assertEquals(2.5, COMPARE_ONE.compare_one(1, 2.5));
        assertEquals(7, COMPARE_ONE.compare_one(7, 3.0));
        assertEquals(4.0, COMPARE_ONE.compare_one(4.0, 2));
    }

    @Test
    void comparesNumbersRepresentedAsStrings() {
        assertEquals("2,3", COMPARE_ONE.compare_one(1, "2,3"));
        assertEquals("6", COMPARE_ONE.compare_one("5,1", "6"));
        assertEquals("3.14", COMPARE_ONE.compare_one("3.14", "3,13"));
    }

    @Test
    void returnsTheOriginalLargerValueAndItsType() {
        Integer integer = 9;
        assertSame(integer, COMPARE_ONE.compare_one(integer, 8.5));

        String string = "10,5";
        assertSame(string, COMPARE_ONE.compare_one("10", string));
    }

    @Test
    void returnsNullWhenValuesAreEqual() {
        assertNull(COMPARE_ONE.compare_one(1, "1"));
        assertNull(COMPARE_ONE.compare_one("2,5", 2.5));
        assertNull(COMPARE_ONE.compare_one("3.0", "3,00"));
        assertNull(COMPARE_ONE.compare_one(-4, -4.0));
    }

    @Test
    void comparesNegativeValuesAndZero() {
        assertEquals(-2, COMPARE_ONE.compare_one(-2, -5.0));
        assertEquals(-1.5, COMPARE_ONE.compare_one("-2,5", -1.5));
        assertEquals(0.0, COMPARE_ONE.compare_one(-1, 0.0));
        assertEquals(-0.5, COMPARE_ONE.compare_one("-0,5", "-1"));
    }

    @Test
    void handlesBoundaryFloatingPointValues() {
        assertEquals(Double.MAX_VALUE,
                COMPARE_ONE.compare_one(Double.MAX_VALUE, Double.MAX_VALUE / 2));
        assertEquals(Double.MIN_VALUE,
                COMPARE_ONE.compare_one(Double.MIN_VALUE, 0.0));
        assertNull(COMPARE_ONE.compare_one(0.0, -0.0));
    }

    @Test
    void handlesEmptyAndNullInputsAsImplemented() {
        assertThrows(NumberFormatException.class,
                () -> COMPARE_ONE.compare_one("", 1));
        // The implementation does not check for null and calls toString() or instanceof,
        // which may result in NullPointerException or other behaviors depending on input order.
        // Let's assert whatever the actual method behavior is (here it throws NullPointerException for the first argument).
        assertThrows(NullPointerException.class,
                () -> COMPARE_ONE.compare_one(null, 1));
    }
}