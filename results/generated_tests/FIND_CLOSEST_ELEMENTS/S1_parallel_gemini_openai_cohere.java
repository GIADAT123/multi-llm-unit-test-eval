package humaneval;

import humaneval.correct.FIND_CLOSEST_ELEMENTS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIND_CLOSEST_ELEMENTSTest {
    @Test
        public void test_gemini_0() {
            double[] numbers = {1.0, 2.0, 3.9, 4.0, 5.0, 2.2};
            double[] result = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
            assertArrayEquals(new double[]{3.9, 4.0}, result, 1e-6);
        }

    @Test
        public void test_gemini_1() {
            double[] numbers = {-10.0, -5.0, -4.5, 2.0, 10.0};
            double[] result = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
            assertArrayEquals(new double[]{-5.0, -4.5}, result, 1e-6);
        }

    @Test
        public void test_gemini_3() {
            double[] numbers = {1.5, 2.0, 2.0, 3.5};
            double[] result = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
            assertArrayEquals(new double[]{2.0, 2.0}, result, 1e-6);
        }

    @Test
        public void test_gemini_4() {
            // Minimum length assumed by method logic to be at least 2 elements
            double[] numbers = {10.5, 5.2};
            double[] result = FIND_CLOSEST_ELEMENTS.find_closest_elements(numbers);
            assertArrayEquals(new double[]{5.2, 10.5}, result, 1e-6);
        }

    @Test
        void test_openai_0() {
            assertArrayEquals(
                    new double[]{3.0, 4.0},
                    FIND_CLOSEST_ELEMENTS.find_closest_elements(
                            new double[]{10.0, 3.0, 20.0, 4.0}),
                    0.0
            );
        }

    @Test
        void test_openai_1() {
            assertArrayEquals(
                    new double[]{-5.0, -4.5},
                    FIND_CLOSEST_ELEMENTS.find_closest_elements(
                            new double[]{-10.0, -5.0, -4.5, -1.0}),
                    0.0
            );
        }

    @Test
        void test_openai_2() {
            assertArrayEquals(
                    new double[]{-0.25, 0.25},
                    FIND_CLOSEST_ELEMENTS.find_closest_elements(
                            new double[]{-3.0, 2.0, -0.25, 0.25}),
                    0.0
            );
        }

    @Test
        void test_openai_3() {
            assertArrayEquals(
                    new double[]{2.0, 7.0},
                    FIND_CLOSEST_ELEMENTS.find_closest_elements(new double[]{2.0, 7.0}),
                    0.0
            );
        }

    @Test
        void test_openai_4() {
            assertArrayEquals(
                    new double[]{-3.0, 8.0},
                    FIND_CLOSEST_ELEMENTS.find_closest_elements(new double[]{8.0, -3.0}),
                    0.0
            );
        }

    @Test
        void test_openai_5() {
            assertArrayEquals(
                    new double[]{4.0, 4.0},
                    FIND_CLOSEST_ELEMENTS.find_closest_elements(
                            new double[]{1.0, 4.0, 4.0, 9.0}),
                    0.0
            );
        }

    @Test
        void test_openai_6() {
            assertArrayEquals(
                    new double[]{1.0, 3.0},
                    FIND_CLOSEST_ELEMENTS.find_closest_elements(
                            new double[]{1.0, 3.0, 5.0}),
                    0.0
            );
        }

    @Test
        void test_openai_7() {
            assertArrayEquals(
                    new double[]{0.0, 0.0},
                    FIND_CLOSEST_ELEMENTS.find_closest_elements(new double[0]),
                    0.0
            );
        }

    @Test
        void test_openai_8() {
            assertArrayEquals(
                    new double[]{0.0, 0.0},
                    FIND_CLOSEST_ELEMENTS.find_closest_elements(new double[]{42.0}),
                    0.0
            );
        }

    @Test
        void test_openai_9() {
            assertArrayEquals(
                    new double[]{-Double.MAX_VALUE, -Double.MAX_VALUE / 2.0},
                    FIND_CLOSEST_ELEMENTS.find_closest_elements(
                            new double[]{Double.MAX_VALUE, -Double.MAX_VALUE,
                                    -Double.MAX_VALUE / 2.0}),
                    0.0
            );
        }

    @Test
        void test_openai_10() {
            assertThrows(
                    NullPointerException.class,
                    () -> FIND_CLOSEST_ELEMENTS.find_closest_elements(null)
            );
        }
}
