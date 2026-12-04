package humaneval;

import humaneval.correct.CLOSEST_INTEGER;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CLOSEST_INTEGERTest {
    @Test
        public void test_gemini_0() {
            assertEquals(10, CLOSEST_INTEGER.closest_integer("10"));
            assertEquals(0, CLOSEST_INTEGER.closest_integer("0"));
            assertEquals(-5, CLOSEST_INTEGER.closest_integer("-5"));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(15, CLOSEST_INTEGER.closest_integer("15.3"));
            assertEquals(14, CLOSEST_INTEGER.closest_integer("14.4"));
            assertEquals(-15, CLOSEST_INTEGER.closest_integer("-15.3"));
        }

    @Test
        public void test_gemini_2() {
            assertEquals(16, CLOSEST_INTEGER.closest_integer("15.7"));
            assertEquals(-14, CLOSEST_INTEGER.closest_integer("-14.2"));
        }

    @Test
        public void test_gemini_3() {
            // 14.5 is equidistant from 14 and 15, round away from zero -> 15
            assertEquals(15, CLOSEST_INTEGER.closest_integer("14.5"));
        }

    @Test
        public void test_gemini_4() {
            // -14.5 is equidistant from -14 and -15, round away from zero -> -15
            assertEquals(-15, CLOSEST_INTEGER.closest_integer("-14.5"));
        }

    @Test
        public void test_gemini_5() {
            assertEquals(15, CLOSEST_INTEGER.closest_integer("15.0"));
            assertEquals(15, CLOSEST_INTEGER.closest_integer("15.000"));
            assertEquals(-15, CLOSEST_INTEGER.closest_integer("-15.0"));
        }

    @Test
        void test_openai_0() {
            assertEquals(10, CLOSEST_INTEGER.closest_integer("10"));
            assertEquals(15, CLOSEST_INTEGER.closest_integer("15.3"));
            assertEquals(16, CLOSEST_INTEGER.closest_integer("15.7"));
            assertEquals(0, CLOSEST_INTEGER.closest_integer("0.2"));
            assertEquals(1, CLOSEST_INTEGER.closest_integer("0.8"));
        }

    @Test
        void test_openai_1() {
            assertEquals(15, CLOSEST_INTEGER.closest_integer("14.5"));
            assertEquals(-15, CLOSEST_INTEGER.closest_integer("-14.5"));
            assertEquals(1, CLOSEST_INTEGER.closest_integer("0.5"));
            assertEquals(-1, CLOSEST_INTEGER.closest_integer("-0.5"));
            assertEquals(3, CLOSEST_INTEGER.closest_integer("2.5"));
            assertEquals(-3, CLOSEST_INTEGER.closest_integer("-2.5"));
        }

    @Test
        void test_openai_2() {
            assertEquals(-15, CLOSEST_INTEGER.closest_integer("-15.3"));
            assertEquals(-16, CLOSEST_INTEGER.closest_integer("-15.7"));
            assertEquals(0, CLOSEST_INTEGER.closest_integer("-0.2"));
            assertEquals(-1, CLOSEST_INTEGER.closest_integer("-0.8"));
        }

    @Test
        void test_openai_3() {
            assertEquals(15, CLOSEST_INTEGER.closest_integer("15.0"));
            assertEquals(15, CLOSEST_INTEGER.closest_integer("14.500"));
            assertEquals(-15, CLOSEST_INTEGER.closest_integer("-14.500"));
            assertEquals(0, CLOSEST_INTEGER.closest_integer("0.0"));
            assertEquals(1, CLOSEST_INTEGER.closest_integer("0.5000"));
        }

    @Test
        void test_openai_4() {
            assertEquals(Integer.MAX_VALUE, CLOSEST_INTEGER.closest_integer("2147483647"));
            assertEquals(Integer.MIN_VALUE, CLOSEST_INTEGER.closest_integer("-2147483648"));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> CLOSEST_INTEGER.closest_integer(null));
        }

    @Test
        public void test_cohere_2() {
            assertEquals(0, CLOSEST_INTEGER.closest_integer("0"));
            assertEquals(0, CLOSEST_INTEGER.closest_integer("0.0"));
            assertEquals(0, CLOSEST_INTEGER.closest_integer("0.00"));
            assertEquals(0, CLOSEST_INTEGER.closest_integer("0.000"));
        }

    @Test
        public void test_cohere_4() {
            assertThrows(NumberFormatException.class, () -> CLOSEST_INTEGER.closest_integer(""));
        }
}
