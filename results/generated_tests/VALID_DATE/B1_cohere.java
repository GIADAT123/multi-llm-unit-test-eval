package humaneval;

import humaneval.correct.VALID_DATE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VALID_DATETest {

    @Test
    void testValidDate() {
        assertTrue(VALID_DATE.valid_date("03-11-2000"));
        assertFalse(VALID_DATE.valid_date("15-01-2012"));
        assertFalse(VALID_DATE.valid_date("04-0-2040"));
        assertTrue(VALID_DATE.valid_date("06-04-2020"));
        assertFalse(VALID_DATE.valid_date("06/04/2020"));
    }

    @Test
    void testBoundaryValues() {
        assertTrue(VALID_DATE.valid_date("01-01-2000"));
        assertTrue(VALID_DATE.valid_date("12-31-2000"));
        assertFalse(VALID_DATE.valid_date("01-32-2000"));
        assertFalse(VALID_DATE.valid_date("12-32-2000"));
    }

    @Test
    void testEdgeCases() {
        assertTrue(VALID_DATE.valid_date("02-29-2020"));
        assertFalse(VALID_DATE.valid_date("02-30-2020"));
        assertFalse(VALID_DATE.valid_date("02-29-2021"));
    }

    @Test
    void testEmptyAndNullInputs() {
        assertFalse(VALID_DATE.valid_date(""));
        assertFalse(VALID_DATE.valid_date(null));
    }

    @Test
    void testNegativeNumbers() {
        assertFalse(VALID_DATE.valid_date("-03-11-2000"));
        assertFalse(VALID_DATE.valid_date("03--11-2000"));
        assertFalse(VALID_DATE.valid_date("03-11--2000"));
    }
}