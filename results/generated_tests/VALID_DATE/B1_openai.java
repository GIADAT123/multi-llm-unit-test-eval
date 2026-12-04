package humaneval;

import humaneval.correct.VALID_DATE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class VALID_DATETest {

    @Test
    void acceptsValidDates() {
        assertTrue(VALID_DATE.valid_date("03-11-2000"));
        assertTrue(VALID_DATE.valid_date("06-04-2020"));
        assertTrue(VALID_DATE.valid_date("12-31-1999"));
        assertTrue(VALID_DATE.valid_date("01-01-0001"));
    }

    @Test
    void acceptsMonthAndDayBoundaries() {
        assertTrue(VALID_DATE.valid_date("01-31-2024"));
        assertTrue(VALID_DATE.valid_date("03-31-2024"));
        assertTrue(VALID_DATE.valid_date("05-31-2024"));
        assertTrue(VALID_DATE.valid_date("07-31-2024"));
        assertTrue(VALID_DATE.valid_date("08-31-2024"));
        assertTrue(VALID_DATE.valid_date("10-31-2024"));
        assertTrue(VALID_DATE.valid_date("12-31-2024"));

        assertTrue(VALID_DATE.valid_date("04-30-2024"));
        assertTrue(VALID_DATE.valid_date("06-30-2024"));
        assertTrue(VALID_DATE.valid_date("09-30-2024"));
        assertTrue(VALID_DATE.valid_date("11-30-2024"));

        assertTrue(VALID_DATE.valid_date("02-29-2024"));
        assertTrue(VALID_DATE.valid_date("01-01-2024"));
        assertTrue(VALID_DATE.valid_date("02-01-2024"));
    }

    @Test
    void rejectsInvalidMonths() {
        assertFalse(VALID_DATE.valid_date("00-15-2024"));
        assertFalse(VALID_DATE.valid_date("13-15-2024"));
        assertFalse(VALID_DATE.valid_date("-1-15-2024"));
    }

    @Test
    void rejectsDaysOutsideMonthLimits() {
        assertFalse(VALID_DATE.valid_date("01-00-2024"));
        assertFalse(VALID_DATE.valid_date("01-32-2024"));
        assertFalse(VALID_DATE.valid_date("04-31-2024"));
        assertFalse(VALID_DATE.valid_date("06-31-2024"));
        assertFalse(VALID_DATE.valid_date("09-31-2024"));
        assertFalse(VALID_DATE.valid_date("11-31-2024"));
        assertFalse(VALID_DATE.valid_date("02-00-2024"));
        assertFalse(VALID_DATE.valid_date("02-30-2024"));
    }

    @Test
    void rejectsMalformedOrIncompleteDates() {
        assertFalse(VALID_DATE.valid_date(""));
        assertFalse(VALID_DATE.valid_date("   "));
        assertFalse(VALID_DATE.valid_date("06/04/2020"));
        assertFalse(VALID_DATE.valid_date("04-0-2040"));
        assertFalse(VALID_DATE.valid_date("03-11"));
        assertFalse(VALID_DATE.valid_date("03-11-2000-extra"));
        assertFalse(VALID_DATE.valid_date("03--2000"));
        assertFalse(VALID_DATE.valid_date("month-day-year"));
    }

    @Test
    void rejectsNullInput() {
        assertFalse(VALID_DATE.valid_date(null));
    }

    @Test
    void acceptsWhitespaceAroundOtherwiseValidDate() {
        assertTrue(VALID_DATE.valid_date("  06-04-2020  "));
    }
}