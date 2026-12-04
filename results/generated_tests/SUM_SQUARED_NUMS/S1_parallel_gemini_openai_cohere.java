package humaneval;

import humaneval.correct.SUM_SQUARED_NUMS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SUM_SQUARED_NUMSTest {
    @Test
        public void test_gemini_0() {
            double[] lst = {1.0, 2.0, 3.0};
            long expected = 14L; // 1^2 + 2^2 + 3^2 = 1 + 4 + 9 = 14
            assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
        }

    @Test
        public void test_gemini_1() {
            double[] lst = {1.0, 4.0, 9.0};
            long expected = 98L; // 1^2 + 4^2 + 9^2 = 1 + 16 + 81 = 98
            assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
        }

    @Test
        public void test_gemini_2() {
            double[] lst = {1.0, 3.0, 5.0, 7.0};
            long expected = 84L; // 1^2 + 3^2 + 5^2 + 7^2 = 1 + 9 + 25 + 49 = 84
            assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
        }

    @Test
        public void test_gemini_3() {
            double[] lst = {1.4, 4.2, 0.0};
            // ceil(1.4) = 2 -> 2^2 = 4
            // ceil(4.2) = 5 -> 5^2 = 25
            // ceil(0.0) = 0 -> 0^2 = 0
            // Total = 4 + 25 + 0 = 29
            long expected = 29L;
            assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
        }

    @Test
        public void test_gemini_4() {
            double[] lst = {-2.4, 1.0, 1.0};
            // ceil(-2.4) = -2 -> (-2)^2 = 4
            // ceil(1.0) = 1 -> 1^2 = 1
            // ceil(1.0) = 1 -> 1^2 = 1
            // Total = 4 + 1 + 1 = 6
            long expected = 6L;
            assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
        }

    @Test
        public void test_gemini_5() {
            double[] lst = {};
            long expected = 0L;
            assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
        }

    @Test
        public void test_gemini_6() {
            double[] lst = {-1.8, -0.2, 0.5};
            // ceil(-1.8) = -1 -> (-1)^2 = 1
            // ceil(-0.2) = 0.0 -> 0^2 = 0
            // ceil(0.5) = 1.0 -> 1^2 = 1
            // Total = 1 + 0 + 1 = 2
            long expected = 2L;
            assertEquals(expected, SUM_SQUARED_NUMS.sum_squared_nums(lst));
        }

    @Test
        void test_openai_0() {
            assertEquals(14L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{1, 2, 3}));
            assertEquals(98L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{1, 4, 9}));
            assertEquals(84L, SUM_SQUARED_NUMS.sum_squared_nums(new double[]{1, 3, 5, 7}));
        }

    @Test
        void test_openai_3() {
            assertThrows(NullPointerException.class,
                    () -> SUM_SQUARED_NUMS.sum_squared_nums(null));
        }

    @Test
        void test_cohere_0() {
            double[] lst1 = {1, 2, 3};
            double[] lst2 = {1, 4, 9};
            double[] lst3 = {1, 3, 5, 7};
            double[] lst4 = {1.4, 4.2, 0};
            double[] lst5 = {-2.4, 1, 1};
            double[] lst6 = {};
            double[] lst7 = null;
    
            assertEquals(14, SUM_SQUARED_NUMS.sum_squared_nums(lst1));
            assertEquals(98, SUM_SQUARED_NUMS.sum_squared_nums(lst2));
            assertEquals(84, SUM_SQUARED_NUMS.sum_squared_nums(lst3));
            assertEquals(29, SUM_SQUARED_NUMS.sum_squared_nums(lst4));
            assertEquals(6, SUM_SQUARED_NUMS.sum_squared_nums(lst5));
            assertEquals(0, SUM_SQUARED_NUMS.sum_squared_nums(lst6));
            assertThrows(NullPointerException.class, () -> SUM_SQUARED_NUMS.sum_squared_nums(lst7));
        }
}
