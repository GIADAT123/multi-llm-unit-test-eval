package humaneval;

import humaneval.correct.SOLVE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SOLVETest {
    @Test
        public void test_gemini_0() {
            // N = 1000, sum of digits = 1, binary = "1"
            assertEquals("1", SOLVE.solve(1000));
        }

    @Test
        public void test_gemini_1() {
            // N = 150, sum of digits = 1 + 5 + 0 = 6, binary = "110"
            assertEquals("110", SOLVE.solve(150));
        }

    @Test
        public void test_gemini_2() {
            // N = 147, sum of digits = 1 + 4 + 7 = 12, binary = "1100"
            assertEquals("1100", SOLVE.solve(147));
        }

    @Test
        public void test_gemini_3() {
            // N = 0, sum of digits = 0, binary = "0"
            assertEquals("0", SOLVE.solve(0));
        }

    @Test
        public void test_gemini_4() {
            // N = 10000, sum of digits = 1 + 0 + 0 + 0 + 0 = 1, binary = "1"
            assertEquals("1", SOLVE.solve(10000));
        }

    @Test
        public void test_gemini_5() {
            // N = 7, sum of digits = 7, binary = "111"
            assertEquals("111", SOLVE.solve(7));
        }

    @Test
        public void test_gemini_6() {
            // N = 9999, sum of digits = 9 + 9 + 9 + 9 = 36, binary = "100100" (32 + 4)
            assertEquals("100100", SOLVE.solve(9999));
        }

    @Test
        void test_openai_0() {
            assertEquals("1", SOLVE.solve(1000));
            assertEquals("110", SOLVE.solve(150));
            assertEquals("1100", SOLVE.solve(147));
        }

    @Test
        void test_openai_1() {
            assertEquals("0", SOLVE.solve(0));
            assertEquals("1", SOLVE.solve(1));
            assertEquals("1", SOLVE.solve(10_000));
        }

    @Test
        void test_cohere_3() {
            assertThrows(IllegalArgumentException.class, () -> SOLVE.solve(-1));
            assertThrows(IllegalArgumentException.class, () -> SOLVE.solve(-1000));
        }
}
