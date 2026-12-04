package humaneval;

import humaneval.correct.DOUBLE_THE_DIFFERENCE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DOUBLE_THE_DIFFERENCETest {
    @Test
        public void test_gemini_0() {
            double[] input = {1.0, 3.0, 2.0, 0.0};
            assertEquals(10, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
        }

    @Test
        public void test_gemini_1() {
            double[] input = {-1.0, -2.0, 0.0};
            assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
        }

    @Test
        public void test_gemini_2() {
            double[] input = {9.0, -2.0};
            assertEquals(81, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
        }

    @Test
        public void test_gemini_3() {
            double[] input = {0.0};
            assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
        }

    @Test
        public void test_gemini_4() {
            double[] input = {};
            assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
        }

    @Test
        public void test_gemini_5() {
            double[] input = {1.5, 3.1, 2.7, 5.0};
            // 1.5 and 3.1 are not integers. 2.7 is not an integer. 
            // 5.0 is an integer, odd, and >= 0 -> 5 * 5 = 25.
            assertEquals(25, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
        }

    @Test
        public void test_gemini_6() {
            double[] input = {-1.0, -3.0, -5.0};
            assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
        }

    @Test
        public void test_gemini_7() {
            double[] input = {2.0, 4.0, 6.0, 8.0};
            assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
        }

    @Test
        public void test_gemini_8() {
            // 3 -> 9
            // -3 -> ignored (negative)
            // 4.5 -> ignored (not integer)
            // 5 -> 25
            // 0 -> ignored (even)
            // -1 -> ignored (negative)
            double[] input = {3.0, -3.0, 4.5, 5.0, 0.0, -1.0};
            assertEquals(34, DOUBLE_THE_DIFFERENCE.double_the_difference(input));
        }

    @Test
        void test_openai_0() {
            assertEquals(10, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{1, 3, 2, 0}));
            assertEquals(81, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{9, -2}));
        }

    @Test
        void test_openai_1() {
            assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{-1, -2, 0, 2, 4}));
            assertEquals(25, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{-3, 5, -7}));
        }

    @Test
        void test_openai_2() {
            assertEquals(25, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{1.5, 5, 2.25, -3.7}));
            assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{0.5, 2.1, -1.5}));
        }

    @Test
        void test_openai_3() {
            assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{}));
        }

    @Test
        void test_openai_4() {
            assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{0}));
            assertEquals(49, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{7}));
            assertEquals(0, DOUBLE_THE_DIFFERENCE.double_the_difference(new double[]{-7}));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> DOUBLE_THE_DIFFERENCE.double_the_difference(null));
        }
}
