package humaneval;

import humaneval.correct.MEAN_ABSOLUTE_DEVIATION;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MEAN_ABSOLUTE_DEVIATIONTest {
    @Test
        public void test_gemini_0() {
            List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0);
            // Mean = 2.5
            // Deviations = |1-2.5| + |2-2.5| + |3-2.5| + |4-2.5| = 1.5 + 0.5 + 0.5 + 1.5 = 4.0
            // MAD = 4.0 / 4 = 1.0
            double result = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers);
            assertEquals(1.0, result, 1e-6);
        }

    @Test
        public void test_gemini_1() {
            List<Double> numbers = Arrays.asList(5.0, 5.0, 5.0, 5.0);
            // Mean = 5.0
            // Deviations = 0.0
            // MAD = 0.0
            double result = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers);
            assertEquals(0.0, result, 1e-6);
        }

    @Test
        public void test_gemini_2() {
            List<Double> numbers = Arrays.asList(42.0);
            // Mean = 42.0
            // Deviation = 0.0
            // MAD = 0.0
            double result = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers);
            assertEquals(0.0, result, 1e-6);
        }

    @Test
        public void test_gemini_3() {
            List<Double> numbers = Arrays.asList(-1.0, -2.0, -3.0, -4.0);
            // Mean = -2.5
            // Deviations = |-1 - (-2.5)| + |-2 - (-2.5)| + |-3 - (-2.5)| + |-4 - (-2.5)|
            //            = 1.5 + 0.5 + 0.5 + 1.5 = 4.0
            // MAD = 4.0 / 4 = 1.0
            double result = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers);
            assertEquals(1.0, result, 1e-6);
        }

    @Test
        public void test_gemini_4() {
            List<Double> numbers = Arrays.asList(-10.0, 0.0, 10.0);
            // Mean = 0.0
            // Deviations = |-10 - 0| + |0 - 0| + |10 - 0| = 10 + 0 + 10 = 20
            // MAD = 20 / 3 = 6.666666666666667
            double result = MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers);
            assertEquals(20.0 / 3.0, result, 1e-6);
        }

    @Test
        void test_openai_0() {
            List<Double> numbers = Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0);
            assertEquals(1.2, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 1e-12);
        }

    @Test
        void test_openai_1() {
            List<Double> numbers = Arrays.asList(1.0, 2.0, 4.0);
            assertEquals(10.0 / 9.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 1e-12);
        }

    @Test
        void test_openai_2() {
            assertEquals(0.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(
                    Collections.singletonList(7.5)), 0.0);
        }

    @Test
        void test_openai_3() {
            List<Double> numbers = Arrays.asList(-3.0, -3.0, -3.0);
            assertEquals(0.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 0.0);
        }

    @Test
        void test_openai_5() {
            List<Double> numbers = Arrays.asList(-2.0, 0.0, 2.0);
            assertEquals(4.0 / 3.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 1e-12);
        }

    @Test
        void test_openai_6() {
            List<Double> numbers = Arrays.asList(1.0e12, 1.0e12 + 2.0, 1.0e12 + 4.0);
            assertEquals(4.0 / 3.0, MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers), 1e-9);
        }

    @Test
        void test_openai_7() {
            assertTrue(Double.isNaN(
                    MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(Collections.emptyList())));
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class,
                    () -> MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(null));
        }

    @Test
        void test_openai_9() {
            List<Double> numbers = Arrays.asList(1.0, null, 3.0);
            assertThrows(NullPointerException.class,
                    () -> MEAN_ABSOLUTE_DEVIATION.mean_absolute_deviation(numbers));
        }
}
