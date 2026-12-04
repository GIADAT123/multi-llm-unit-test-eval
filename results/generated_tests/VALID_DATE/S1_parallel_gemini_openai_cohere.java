package humaneval;

import humaneval.correct.VALID_DATE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VALID_DATETest {
    @Test
        public void test_gemini_0() {
            // Normal valid cases matching mm-dd-yyyy
            assertTrue(VALID_DATE.valid_date("03-11-2000"));
            assertTrue(VALID_DATE.valid_date("06-04-2020"));
            assertTrue(VALID_DATE.valid_date("01-01-2023")); // Month 1, day 1
            assertTrue(VALID_DATE.valid_date("12-31-2023")); // Month 12, day 31
            assertTrue(VALID_DATE.valid_date("02-29-2020")); // Month 2, day 29 (allowed by rules)
        }

    @Test
        public void test_gemini_1() {
            // Month less than 1 or greater than 12
            assertFalse(VALID_DATE.valid_date("00-11-2000"));
            assertFalse(VALID_DATE.valid_date("13-11-2000"));
            assertFalse(VALID_DATE.valid_date("-1-11-2000"));
        }

    @Test
        public void test_gemini_2() {
            // Months 1, 3, 5, 7, 8, 10, 12 must have 1-31 days
            assertTrue(VALID_DATE.valid_date("01-31-2020"));
            assertFalse(VALID_DATE.valid_date("01-0-2020"));
            assertFalse(VALID_DATE.valid_date("01-32-2020"));
            assertFalse(VALID_DATE.valid_date("01--1-2020"));
        }

    @Test
        public void test_gemini_3() {
            // Months 4, 6, 9, 11 must have 1-30 days
            assertTrue(VALID_DATE.valid_date("04-30-2020"));
            assertFalse(VALID_DATE.valid_date("04-31-2020"));
            assertFalse(VALID_DATE.valid_date("04-0-2020"));
        }

    @Test
        public void test_gemini_4() {
            // Month 2 must have 1-29 days according to rules
            assertTrue(VALID_DATE.valid_date("02-29-2020"));
            assertFalse(VALID_DATE.valid_date("02-30-2020"));
            assertFalse(VALID_DATE.valid_date("02-0-2020"));
        }

    @Test
        public void test_gemini_5() {
            // Invalid formats or delimiters
            assertFalse(VALID_DATE.valid_date("06/04/2020"));
            assertFalse(VALID_DATE.valid_date("2020-04-06"));
            assertFalse(VALID_DATE.valid_date("03-11"));
            assertFalse(VALID_DATE.valid_date("03-11-2000-extra"));
        }

    @Test
        public void test_gemini_6() {
            // Empty or null string handling
            assertFalse(VALID_DATE.valid_date(""));
            assertFalse(VALID_DATE.valid_date("   "));
            assertFalse(VALID_DATE.valid_date(null));
        }

    @Test
        public void test_gemini_7() {
            assertTrue(VALID_DATE.valid_date("03-11-2000"));
            assertFalse(VALID_DATE.valid_date("15-01-2012"));
            assertFalse(VALID_DATE.valid_date("04-0-2040"));
            assertTrue(VALID_DATE.valid_date("06-04-2020"));
            assertFalse(VALID_DATE.valid_date("06/04/2020"));
        }

    @Test
        void test_openai_0() {
            assertTrue(VALID_DATE.valid_date("03-11-2000"));
            assertTrue(VALID_DATE.valid_date("06-04-2020"));
            assertTrue(VALID_DATE.valid_date("12-31-1999"));
            assertTrue(VALID_DATE.valid_date("01-01-0001"));
        }

    @Test
        void test_openai_1() {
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
        void test_openai_2() {
            assertFalse(VALID_DATE.valid_date("00-15-2024"));
            assertFalse(VALID_DATE.valid_date("13-15-2024"));
            assertFalse(VALID_DATE.valid_date("-1-15-2024"));
        }

    @Test
        void test_openai_3() {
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
        void test_openai_4() {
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
        void test_openai_5() {
            assertFalse(VALID_DATE.valid_date(null));
        }

    @Test
        void test_openai_6() {
            assertTrue(VALID_DATE.valid_date("  06-04-2020  "));
        }

    @Test
        void test_cohere_1() {
            assertTrue(VALID_DATE.valid_date("01-01-2000"));
            assertTrue(VALID_DATE.valid_date("12-31-2000"));
            assertFalse(VALID_DATE.valid_date("01-32-2000"));
            assertFalse(VALID_DATE.valid_date("12-32-2000"));
        }

    @Test
        void test_cohere_3() {
            assertFalse(VALID_DATE.valid_date(""));
            assertFalse(VALID_DATE.valid_date(null));
        }

    @Test
        void test_cohere_4() {
            assertFalse(VALID_DATE.valid_date("-03-11-2000"));
            assertFalse(VALID_DATE.valid_date("03--11-2000"));
            assertFalse(VALID_DATE.valid_date("03-11--2000"));
        }
}
