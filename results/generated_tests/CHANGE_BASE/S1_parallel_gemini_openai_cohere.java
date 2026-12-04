package humaneval;

import humaneval.correct.CHANGE_BASE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CHANGE_BASETest {
    @Test
        public void test_gemini_0() {
            assertEquals("22", CHANGE_BASE.change_base(8, 3));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("1000", CHANGE_BASE.change_base(8, 2));
        }

    @Test
        public void test_gemini_2() {
            assertEquals("111", CHANGE_BASE.change_base(7, 2));
        }

    @Test
        public void test_gemini_3() {
            assertEquals("21", CHANGE_BASE.change_base(7, 3));
            assertEquals("12", CHANGE_BASE.change_base(5, 3));
            assertEquals("10", CHANGE_BASE.change_base(4, 4));
            assertEquals("5", CHANGE_BASE.change_base(5, 8));
        }

    @Test
        public void test_gemini_4() {
            assertEquals("3", CHANGE_BASE.change_base(3, 7));
            assertEquals("1", CHANGE_BASE.change_base(1, 2));
        }

    @Test
        public void test_gemini_5() {
            // According to the while (x > 0) logic, x = 0 returns an empty string.
            assertEquals("", CHANGE_BASE.change_base(0, 2));
        }

    @Test
        void test_openai_0() {
            assertEquals("22", CHANGE_BASE.change_base(8, 3));
            assertEquals("1000", CHANGE_BASE.change_base(8, 2));
            assertEquals("111", CHANGE_BASE.change_base(7, 2));
        }

    @Test
        void test_openai_1() {
            assertEquals("10", CHANGE_BASE.change_base(9, 9));
            assertEquals("100", CHANGE_BASE.change_base(16, 4));
            assertEquals("123", CHANGE_BASE.change_base(38, 5));
            assertEquals("10", CHANGE_BASE.change_base(2, 2));
        }

    @Test
        void test_openai_2() {
            assertEquals("", CHANGE_BASE.change_base(0, 2));
            assertEquals("", CHANGE_BASE.change_base(0, 9));
        }

    @Test
        void test_openai_3() {
            assertEquals("", CHANGE_BASE.change_base(-1, 2));
            assertEquals("", CHANGE_BASE.change_base(-25, 3));
        }

    @Test
        void test_openai_4() {
            assertEquals("000", CHANGE_BASE.change_base(3, 1));
        }

    @Test
        void test_cohere_0() {
            assertEquals("22", CHANGE_BASE.change_base(8, 3));
            assertEquals("1000", CHANGE_BASE.change_base(8, 2));
            assertEquals("111", CHANGE_BASE.change_base(7, 2));
            assertEquals("100", CHANGE_BASE.change_base(4, 2));
            assertEquals("10", CHANGE_BASE.change_base(2, 2));
            assertEquals("1", CHANGE_BASE.change_base(1, 2));
            assertEquals("0", CHANGE_BASE.change_base(0, 2));
            assertEquals("10000", CHANGE_BASE.change_base(16, 2));
            assertEquals("1000000", CHANGE_BASE.change_base(256, 2));
            assertEquals("1000000000", CHANGE_BASE.change_base(1024, 2));
        }

    @Test
        void test_cohere_1() {
            assertEquals("1", CHANGE_BASE.change_base(1, 10));
            assertEquals("9", CHANGE_BASE.change_base(9, 10));
            assertEquals("0", CHANGE_BASE.change_base(0, 10));
            assertEquals("10", CHANGE_BASE.change_base(10, 10));
            assertEquals("100", CHANGE_BASE.change_base(100, 10));
        }

    @Test
        void test_cohere_2() {
            assertEquals("10", CHANGE_BASE.change_base(-1, 2));
            assertEquals("100", CHANGE_BASE.change_base(-2, 2));
            assertEquals("1000", CHANGE_BASE.change_base(-8, 2));
            assertEquals("10000", CHANGE_BASE.change_base(-16, 2));
        }

    @Test
        void test_cohere_3() {
            assertThrows(ArithmeticException.class, () -> CHANGE_BASE.change_base(8, 0));
            assertThrows(ArithmeticException.class, () -> CHANGE_BASE.change_base(8, -1));
            assertThrows(ArithmeticException.class, () -> CHANGE_BASE.change_base(0, 0));
            assertThrows(ArithmeticException.class, () -> CHANGE_BASE.change_base(0, -1));
        }
}
