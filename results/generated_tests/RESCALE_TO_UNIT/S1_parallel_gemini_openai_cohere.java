package humaneval;

import humaneval.correct.RESCALE_TO_UNIT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RESCALE_TO_UNITTest {
    @Test
        public void test_gemini_0() {
            double[] input = {1.0, 2.0, 3.0, 4.0, 5.0};
            double[] expected = {0.0, 0.25, 0.5, 0.75, 1.0};
            double[] actual = RESCALE_TO_UNIT.rescale_to_unit(input);
            
            assertArrayEquals(expected, actual, 1e-5);
        }

    @Test
        public void test_gemini_1() {
            double[] input = {-10.0, 0.0, 10.0};
            double[] expected = {0.0, 0.5, 1.0};
            double[] actual = RESCALE_TO_UNIT.rescale_to_unit(input);
            
            assertArrayEquals(expected, actual, 1e-5);
        }

    @Test
        public void test_gemini_4() {
            double[] input = {10.0, 20.0};
            double[] expected = {0.0, 1.0};
            double[] actual = RESCALE_TO_UNIT.rescale_to_unit(input);
            
            assertArrayEquals(expected, actual, 1e-5);
        }

    @Test
        public void test_gemini_5() {
            double[] input = {0.5, 1.25, 2.0};
            double[] expected = {0.0, 0.5, 1.0};
            double[] actual = RESCALE_TO_UNIT.rescale_to_unit(input);
            
            assertArrayEquals(expected, actual, 1e-5);
        }

    @Test
        void test_openai_0() {
            double[] result = RESCALE_TO_UNIT.rescale_to_unit(new double[]{1.0, 2.0, 3.0});
    
            assertArrayEquals(new double[]{0.0, 0.5, 1.0}, result, 1e-12);
        }

    @Test
        void test_openai_1() {
            double[] result = RESCALE_TO_UNIT.rescale_to_unit(new double[]{-5.0, 0.0, 5.0});
    
            assertArrayEquals(new double[]{0.0, 0.5, 1.0}, result, 1e-12);
        }

    @Test
        void test_openai_2() {
            double[] result = RESCALE_TO_UNIT.rescale_to_unit(new double[]{10.0, -10.0, 0.0});
    
            assertArrayEquals(new double[]{1.0, 0.0, 0.5}, result, 1e-12);
        }

    @Test
        void test_openai_4() {
            double[] result = RESCALE_TO_UNIT.rescale_to_unit(new double[]{});
    
            assertArrayEquals(new double[]{}, result);
        }

    @Test
        void test_openai_5() {
            double[] input = {-3.0, 2.0, 9.0};
    
            double[] result = RESCALE_TO_UNIT.rescale_to_unit(input);
    
            assertEquals(input.length, result.length);
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class,
                    () -> RESCALE_TO_UNIT.rescale_to_unit(null));
        }
}
