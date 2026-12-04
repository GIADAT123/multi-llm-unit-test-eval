package humaneval;

import humaneval.correct.VALID_DATE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VALID_DATETest {

    @Test
    public void testValidDates() {
        // Normal valid cases matching mm-dd-yyyy
        assertTrue(VALID_DATE.valid_date("03-11-2000"));
        assertTrue(VALID_DATE.valid_date("06-04-2020"));
        assertTrue(VALID_DATE.valid_date("01-01-2023")); // Month 1, day 1
        assertTrue(VALID_DATE.valid_date("12-31-2023")); // Month 12, day 31
        assertTrue(VALID_DATE.valid_date("02-29-2020")); // Month 2, day 29 (allowed by rules)
    }

    @Test
    public void testInvalidMonth() {
        // Month less than 1 or greater than 12
        assertFalse(VALID_DATE.valid_date("00-11-2000"));
        assertFalse(VALID_DATE.valid_date("13-11-2000"));
        assertFalse(VALID_DATE.valid_date("-1-11-2000"));
    }

    @Test
    public void testMonth31DaysBounds() {
        // Months 1, 3, 5, 7, 8, 10, 12 must have 1-31 days
        assertTrue(VALID_DATE.valid_date("01-31-2020"));
        assertFalse(VALID_DATE.valid_date("01-0-2020"));
        assertFalse(VALID_DATE.valid_date("01-32-2020"));
        assertFalse(VALID_DATE.valid_date("01--1-2020"));
    }

    @Test
    public void testMonth30DaysBounds() {
        // Months 4, 6, 9, 11 must have 1-30 days
        assertTrue(VALID_DATE.valid_date("04-30-2020"));
        assertFalse(VALID_DATE.valid_date("04-31-2020"));
        assertFalse(VALID_DATE.valid_date("04-0-2020"));
    }

    @Test
    public void testFebruaryBounds() {
        // Month 2 must have 1-29 days according to rules
        assertTrue(VALID_DATE.valid_date("02-29-2020"));
        assertFalse(VALID_DATE.valid_date("02-30-2020"));
        assertFalse(VALID_DATE.valid_date("02-0-2020"));
    }

    @Test
    public void testFormatAndDelimiters() {
        // Invalid formats or delimiters
        assertFalse(VALID_DATE.valid_date("06/04/2020"));
        assertFalse(VALID_DATE.valid_date("2020-04-06"));
        assertFalse(VALID_DATE.valid_date("03-11"));
        assertFalse(VALID_DATE.valid_date("03-11-2000-extra"));
    }

    @Test
    public void testEmptyOrNullInput() {
        // Empty or null string handling
        assertFalse(VALID_DATE.valid_date(""));
        assertFalse(VALID_DATE.valid_date("   "));
        assertFalse(VALID_DATE.valid_date(null));
    }

    @Test
    public void testExampleCasesFromPrompt() {
        assertTrue(VALID_DATE.valid_date("03-11-2000"));
        assertFalse(VALID_DATE.valid_date("15-01-2012"));
        assertFalse(VALID_DATE.valid_date("04-0-2040"));
        assertTrue(VALID_DATE.valid_date("06-04-2020"));
        assertFalse(VALID_DATE.valid_date("06/04/2020"));
    }
}