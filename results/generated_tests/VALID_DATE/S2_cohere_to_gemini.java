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
        // According to the implementation method provided in VALID_DATE, 
        // month 2 allows up to 29 days without checking leap years (rule 2: "the number of days is not less than 1 or higher than 29 for the month 2").
        assertTrue(VALID_DATE.valid_date("02-29-2020"));
        assertTrue(VALID_DATE.valid_date("02-29-2021"));
        assertFalse(VALID_DATE.valid_date("02-30-2020"));
    }

    @Test
    void testEmptyAndNullInputs() {
        assertFalse(VALID_DATE.valid_date(""));
        assertFalse(VALID_DATE.valid_date(null));
        assertFalse(VALID_DATE.valid_date("   "));
    }

    @Test
    void testNegativeNumbers() {
        assertFalse(VALID_DATE.valid_date("-03-11-2000"));
        assertFalse(VALID_DATE.valid_date("03--11-2000"));
        assertFalse(VALID_DATE.valid_date("03-11--2000"));
    }

    @Test
    void testMalformedFormats() {
        assertFalse(VALID_DATE.valid_date("03-11"));
        assertFalse(VALID_DATE.valid_date("03-11-2000-01"));
        assertFalse(VALID_DATE.valid_date("a-b-c"));
        assertFalse(VALID_DATE.valid_date("13-11-2000")); // Invalid month > 12
        assertFalse(VALID_DATE.valid_date("00-11-2000")); // Invalid month < 1
        assertFalse(VALID_DATE.valid_date("04-31-2020")); // Month 4 allows max 30 days
        assertFalse(VALID_DATE.valid_date("02-00-2020")); // Day < 1
    }
}