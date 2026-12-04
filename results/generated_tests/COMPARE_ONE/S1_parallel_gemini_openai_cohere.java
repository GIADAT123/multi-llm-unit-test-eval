package humaneval;

import humaneval.correct.COMPARE_ONE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COMPARE_ONETest {
    @Test
        public void test_gemini_0() {
            Object result = COMPARE_ONE.compare_one(1, 2.5);
            assertEquals(2.5, result);
        }

    @Test
        public void test_gemini_1() {
            Object result = COMPARE_ONE.compare_one(1, "2,3");
            assertEquals("2,3", result);
        }

    @Test
        public void test_gemini_2() {
            Object result = COMPARE_ONE.compare_one("5,1", "6");
            assertEquals("6", result);
        }

    @Test
        public void test_gemini_3() {
            Object result = COMPARE_ONE.compare_one("1", 1);
            assertNull(result);
        }

    @Test
        public void test_gemini_4() {
            Object result = COMPARE_ONE.compare_one("3.5", 2);
            assertEquals("3.5", result);
        }

    @Test
        public void test_gemini_5() {
            Object result = COMPARE_ONE.compare_one(5, 5);
            assertNull(result);
        }

    @Test
        public void test_gemini_6() {
            Object result = COMPARE_ONE.compare_one(2.0, 2);
            assertNull(result);
        }

    @Test
        public void test_gemini_7() {
            Object result = COMPARE_ONE.compare_one(-1, -2.5);
            assertEquals(-1, result);
        }

    @Test
        public void test_gemini_8() {
            Object result = COMPARE_ONE.compare_one("-1,5", "-2,0");
            assertEquals("-1,5", result);
        }

    @Test
        void test_openai_0() {
            assertEquals(2.5, COMPARE_ONE.compare_one(1, 2.5));
            assertEquals(7, COMPARE_ONE.compare_one(7, 3.0));
            assertEquals(4.0, COMPARE_ONE.compare_one(4.0, 2));
        }

    @Test
        void test_openai_1() {
            assertEquals("2,3", COMPARE_ONE.compare_one(1, "2,3"));
            assertEquals("6", COMPARE_ONE.compare_one("5,1", "6"));
            assertEquals("3.14", COMPARE_ONE.compare_one("3.14", "3,13"));
        }

    @Test
        void test_openai_2() {
            Integer integer = 9;
            assertSame(integer, COMPARE_ONE.compare_one(integer, 8.5));
    
            String string = "10,5";
            assertSame(string, COMPARE_ONE.compare_one("10", string));
        }

    @Test
        void test_openai_3() {
            assertNull(COMPARE_ONE.compare_one(1, "1"));
            assertNull(COMPARE_ONE.compare_one("2,5", 2.5));
            assertNull(COMPARE_ONE.compare_one("3.0", "3,00"));
            assertNull(COMPARE_ONE.compare_one(-4, -4.0));
        }

    @Test
        void test_openai_5() {
            assertEquals(Double.MAX_VALUE,
                    COMPARE_ONE.compare_one(Double.MAX_VALUE, Double.MAX_VALUE / 2));
            assertEquals(Double.MIN_VALUE,
                    COMPARE_ONE.compare_one(Double.MIN_VALUE, 0.0));
            assertNull(COMPARE_ONE.compare_one(0.0, -0.0));
        }

    @Test
        void test_cohere_4() {
            Object result = COMPARE_ONE.compare_one(-2, -3);
            assertEquals(-2, result);
        }

    @Test
        void test_cohere_5() {
            Object result = COMPARE_ONE.compare_one(Integer.MAX_VALUE, Double.MAX_VALUE);
            assertEquals(Double.MAX_VALUE, result);
        }

    @Test
        void test_cohere_7() {
            Object result = COMPARE_ONE.compare_one(null, null);
            assertNull(result);
        }
}
