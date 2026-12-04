package humaneval;

import humaneval.correct.DIGITS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DIGITSTest {
    @Test
        public void test_gemini_0() {
            assertEquals(1, DIGITS.digits(1));
            assertEquals(3, DIGITS.digits(3));
            assertEquals(5, DIGITS.digits(5));
            assertEquals(7, DIGITS.digits(7));
            assertEquals(9, DIGITS.digits(9));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(0, DIGITS.digits(2));
            assertEquals(0, DIGITS.digits(4));
            assertEquals(0, DIGITS.digits(6));
            assertEquals(0, DIGITS.digits(8));
        }

    @Test
        public void test_gemini_2() {
            assertEquals(0, DIGITS.digits(4));
            assertEquals(0, DIGITS.digits(248));
            assertEquals(0, DIGITS.digits(620)); // Note: 0 is technically even, though spec mentions positive integers
        }

    @Test
        public void test_gemini_3() {
            assertEquals(15, DIGITS.digits(235)); // 3 * 5 = 15
            assertEquals(7, DIGITS.digits(72));   // 7
            assertEquals(27, DIGITS.digits(333)); // 3 * 3 * 3 = 27
            assertEquals(21, DIGITS.digits(1237)); // 1 * 3 * 7 = 21
        }

    @Test
        public void test_gemini_4() {
            assertEquals(9, DIGITS.digits(33)); // 3 * 3 = 9
        }

    @Test
        public void test_gemini_5() {
            // 1, 3, 5, 7, 9 -> 1 * 3 * 5 * 7 * 9 = 945
            assertEquals(945, DIGITS.digits(97531));
        }

    @Test
        void test_openai_0() {
            assertEquals(1, DIGITS.digits(1));
            assertEquals(3, DIGITS.digits(3));
            assertEquals(9, DIGITS.digits(9));
        }

    @Test
        void test_openai_1() {
            assertEquals(15, DIGITS.digits(235));
            assertEquals(21, DIGITS.digits(137));
            assertEquals(1, DIGITS.digits(111));
        }

    @Test
        void test_openai_2() {
            assertEquals(3, DIGITS.digits(203));
            assertEquals(15, DIGITS.digits(2053));
            assertEquals(1, DIGITS.digits(10208));
        }

    @Test
        void test_openai_3() {
            assertEquals(0, DIGITS.digits(4));
            assertEquals(0, DIGITS.digits(2468));
            assertEquals(0, DIGITS.digits(8));
        }

    @Test
        void test_openai_4() {
            assertEquals(0, DIGITS.digits(0));
        }
}
