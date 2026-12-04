package humaneval;

import humaneval.correct.SIMPLIFY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SIMPLIFYTest {
    @Test
        public void test_gemini_0() {
            // "1/5" * "5/1" = 5 / 5 = 1.0 (whole number) -> True
            assertTrue(SIMPLIFY.simplify("1/5", "5/1"));
        }

    @Test
        public void test_gemini_1() {
            // "1/6" * "2/1" = 2 / 6 = 0.333... (not a whole number) -> False
            assertFalse(SIMPLIFY.simplify("1/6", "2/1"));
        }

    @Test
        public void test_gemini_2() {
            // "7/10" * "10/2" = 70 / 20 = 3.5 (not a whole number) -> False
            assertFalse(SIMPLIFY.simplify("7/10", "10/2"));
        }

    @Test
        public void test_gemini_3() {
            // "4/2" * "3/1" = 12 / 2 = 6 (whole number) -> True
            assertTrue(SIMPLIFY.simplify("4/2", "3/1"));
        }

    @Test
        public void test_gemini_4() {
            // "3/4" * "4/3" = 12 / 12 = 1 (whole number) -> True
            assertTrue(SIMPLIFY.simplify("3/4", "4/3"));
        }

    @Test
        public void test_gemini_5() {
            // "2/3" * "3/4" = 6 / 12 = 0.5 (not whole) -> False
            assertFalse(SIMPLIFY.simplify("2/3", "3/4"));
        }

    @Test
        public void test_gemini_6() {
            // "100/1" * "1/100" = 100 / 100 = 1 -> True
            assertTrue(SIMPLIFY.simplify("100/1", "1/100"));
        }

    @Test
        void test_openai_0() {
            assertTrue(SIMPLIFY.simplify("1/5", "5/1"));
            assertTrue(SIMPLIFY.simplify("2/3", "3/2"));
            assertTrue(SIMPLIFY.simplify("3/4", "8/3"));
            assertTrue(SIMPLIFY.simplify("7/10", "10/7"));
            assertTrue(SIMPLIFY.simplify("12/1", "3/2"));
        }

    @Test
        void test_openai_1() {
            assertFalse(SIMPLIFY.simplify("1/6", "2/1"));
            assertFalse(SIMPLIFY.simplify("7/10", "10/2"));
            assertFalse(SIMPLIFY.simplify("1/2", "1/2"));
            assertFalse(SIMPLIFY.simplify("2/3", "3/4"));
        }

    @Test
        void test_openai_2() {
            assertTrue(SIMPLIFY.simplify("1/1", "1/1"));
            assertTrue(SIMPLIFY.simplify("1/2", "2/1"));
            assertTrue(SIMPLIFY.simplify("1/1", "100/1"));
            assertFalse(SIMPLIFY.simplify("1/100", "1/1"));
        }

    @Test
        void test_openai_3() {
            assertTrue(SIMPLIFY.simplify("1000/999", "999/1000"));
            assertFalse(SIMPLIFY.simplify("999/1000", "999/1000"));
        }

    @Test
        void test_openai_4() {
            assertThrows(RuntimeException.class, () -> SIMPLIFY.simplify("", "1/1"));
            assertThrows(RuntimeException.class, () -> SIMPLIFY.simplify("1/1", ""));
            assertThrows(RuntimeException.class, () -> SIMPLIFY.simplify(null, "1/1"));
            assertThrows(RuntimeException.class, () -> SIMPLIFY.simplify("1/1", null));
        }

    @Test
        void test_cohere_0() {
            assertTrue(SIMPLIFY.simplify("1/5", "5/1"));
        }

    @Test
        void test_cohere_1() {
            assertFalse(SIMPLIFY.simplify("1/6", "2/1"));
        }

    @Test
        void test_cohere_2() {
            assertFalse(SIMPLIFY.simplify("7/10", "10/2"));
        }

    @Test
        void test_cohere_3() {
            assertTrue(SIMPLIFY.simplify("1/1", "1/1"));
        }
}
