package humaneval;

import humaneval.correct.SUM_TO_N;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SUM_TO_NTest {
    @Test
        public void test_gemini_0() {
            assertEquals(465, SUM_TO_N.sum_to_n(30));
        }

    @Test
        public void test_gemini_1() {
            assertEquals(5050, SUM_TO_N.sum_to_n(100));
        }

    @Test
        public void test_gemini_2() {
            assertEquals(15, SUM_TO_N.sum_to_n(5));
        }

    @Test
        public void test_gemini_3() {
            assertEquals(55, SUM_TO_N.sum_to_n(10));
        }

    @Test
        public void test_gemini_4() {
            assertEquals(1, SUM_TO_N.sum_to_n(1));
        }

    @Test
        public void test_gemini_5() {
            assertEquals(0, SUM_TO_N.sum_to_n(0));
        }

    @Test
        public void test_gemini_6() {
            // Based on the formula (n + 1) * n / 2, for n = -1: (-1 + 1) * -1 / 2 = 0
            assertEquals(0, SUM_TO_N.sum_to_n(-1));
            // For n = -2: (-2 + 1) * -2 / 2 = (-1) * (-2) / 2 = 1
            assertEquals(1, SUM_TO_N.sum_to_n(-2));
        }

    @Test
        void test_openai_0() {
            assertEquals(465, SUM_TO_N.sum_to_n(30));
            assertEquals(5050, SUM_TO_N.sum_to_n(100));
            assertEquals(15, SUM_TO_N.sum_to_n(5));
            assertEquals(55, SUM_TO_N.sum_to_n(10));
            assertEquals(1, SUM_TO_N.sum_to_n(1));
        }

    @Test
        void test_openai_1() {
            assertEquals(0, SUM_TO_N.sum_to_n(0));
            assertEquals(3, SUM_TO_N.sum_to_n(2));
            assertEquals(6, SUM_TO_N.sum_to_n(3));
        }

    @Test
        void test_openai_2() {
            assertEquals(0, SUM_TO_N.sum_to_n(-1));
            assertEquals(1, SUM_TO_N.sum_to_n(-2));
            assertEquals(3, SUM_TO_N.sum_to_n(-3));
        }
}
