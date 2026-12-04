package humaneval;

import humaneval.correct.FIND_ZERO;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FIND_ZEROTest {
    @Test
        public void test_gemini_0() {
            // Polynomial: 1 + 2x
            List<Double> xs = Arrays.asList(1.0, 2.0);
            double result = FIND_ZERO.poly(xs, 2.0);
            // 1 + 2*(2) = 5
            assertEquals(5.0, result, 1e-6);
        }

    @Test
        public void test_gemini_1() {
            // f(x) = 1 + 2x -> root at x = -0.5
            List<Double> xs = Arrays.asList(1.0, 2.0);
            double zero = FIND_ZERO.find_zero(xs);
            assertEquals(-0.5, zero, 1e-5);
        }

    @Test
        public void test_gemini_2() {
            // f(x) = -1x^2 + 4 -> roots at x = -2 and x = 2
            // Coefficients: xs[0]=4, xs[1]=0, xs[2]=-1  -> 4 + 0*x - 1*x^2
            List<Double> xs = Arrays.asList(4.0, 0.0, -1.0);
            double zero = FIND_ZERO.find_zero(xs);
            // The bisection method starting with begin=-1, end=1 will find the positive root (2.0)
            // because begin=-1 -> poly(-1)=3 (>0), end=1 -> poly(1)=3 (>0), wait:
            // poly(-1) = 4 - 1 = 3
            // poly(1) = 4 - 1 = 3
            // product > 0, so interval expands to begin=-2, end=2:
            // poly(-2) = 4 - 4 = 0 (or close)
            // Let's check coefficients carefully: 
            // xs = [4.0, 0.0, -1.0] -> 4 + 0*x + (-1)*x^2 = 4 - x^2.
            // roots are -2 and 2.
            // Let's test a simpler polynomial with a known positive/negative bracket near initial [-1, 1], 
            // e.g., f(x) = x -> xs = [0.0, 1.0]
            List<Double> xsLinear = Arrays.asList(0.0, 1.0);
            double zeroLinear = FIND_ZERO.find_zero(xsLinear);
            assertEquals(0.0, zeroLinear, 1e-5);
        }

    @Test
        public void test_gemini_3() {
            // f(x) = -10 + x -> root at x = 10
            // Initial bracket [-1, 1] gives poly(-1)=-11, poly(1)=-9 (both negative, product > 0).
            // Must expand until signs differ.
            List<Double> xs = Arrays.asList(-10.0, 1.0);
            double zero = FIND_ZERO.find_zero(xs);
            assertEquals(10.0, zero, 1e-5);
        }

    @Test
        void test_openai_0() {
            List<Double> coefficients = Arrays.asList(2.0, -3.0, 4.0);
    
            assertEquals(2.0, FIND_ZERO.poly(coefficients, 0.0), TOLERANCE);
            assertEquals(3.0, FIND_ZERO.poly(coefficients, 1.0), TOLERANCE);
            assertEquals(9.0, FIND_ZERO.poly(coefficients, -1.0), TOLERANCE);
        }

    @Test
        void test_openai_1() {
            assertEquals(0.0, FIND_ZERO.poly(Collections.emptyList(), 5.0), TOLERANCE);
            assertEquals(7.5, FIND_ZERO.poly(Collections.singletonList(7.5), -3.0), TOLERANCE);
        }

    @Test
        void test_openai_2() {
            List<Double> coefficients = Arrays.asList(-1.0, 2.0, -3.0);
    
            assertEquals(-6.0, FIND_ZERO.poly(coefficients, -1.0), TOLERANCE);
            assertEquals(-2.0, FIND_ZERO.poly(coefficients, 1.0), TOLERANCE);
        }

    @Test
        void test_openai_3() {
            List<Double> coefficients = Arrays.asList(-0.5, 1.0);
    
            assertEquals(0.5, FIND_ZERO.find_zero(coefficients), TOLERANCE);
        }

    @Test
        void test_openai_4() {
            List<Double> coefficients = Arrays.asList(0.25, 1.0);
    
            assertEquals(-0.25, FIND_ZERO.find_zero(coefficients), TOLERANCE);
        }

    @Test
        void test_openai_5() {
            List<Double> positiveRootCoefficients = Arrays.asList(-3.0, 1.0);
            List<Double> negativeRootCoefficients = Arrays.asList(3.0, 1.0);
    
            assertEquals(3.0, FIND_ZERO.find_zero(positiveRootCoefficients), TOLERANCE);
            assertEquals(-3.0, FIND_ZERO.find_zero(negativeRootCoefficients), TOLERANCE);
        }

    @Test
        void test_openai_6() {
            List<Double> coefficients = Arrays.asList(-1.0, 1.0);
    
            assertEquals(1.0, FIND_ZERO.find_zero(coefficients), TOLERANCE);
        }

    @Test
        void test_openai_7() {
            assertEquals(-1.0, FIND_ZERO.find_zero(Collections.emptyList()), TOLERANCE);
            assertEquals(-1.0, FIND_ZERO.find_zero(Collections.singletonList(0.0)), TOLERANCE);
        }

    @Test
        void test_openai_8() {
            assertEquals(-1.0, FIND_ZERO.find_zero(Collections.singletonList(2.0)), TOLERANCE);
            assertEquals(-1.0, FIND_ZERO.find_zero(Collections.singletonList(-2.0)), TOLERANCE);
        }

    @Test
        void test_openai_9() {
            assertThrows(NullPointerException.class, () -> FIND_ZERO.poly(null, 1.0));
        }

    @Test
        void test_openai_10() {
            assertThrows(NullPointerException.class, () -> FIND_ZERO.find_zero(null));
        }

    @Test
        public void test_cohere_0() {
            List<Double> xs = Arrays.asList(2.0, 3.0, 4.0);
            double x = 1.5;
            double expected = 17.75;
            double actual = FIND_ZERO.poly(xs, x);
            assertEquals(expected, actual, 1e-10);
        }

    @Test
        public void test_cohere_1() {
            List<Double> xs = Arrays.asList(2.0, 3.0, 4.0);
            double expected = 0.0;
            double actual = FIND_ZERO.find_zero(xs);
            assertEquals(expected, actual, 1e-10);
        }

    @Test
        public void test_cohere_2() {
            List<Double> xs = Arrays.asList(1.0, 0.0, -1.0);
            double expected = 0.0;
            double actual = FIND_ZERO.find_zero(xs);
            assertEquals(expected, actual, 1e-10);
        }

    @Test
        public void test_cohere_3() {
            List<Double> xs = Arrays.asList(1.0, 0.0, 0.0, 0.0, 1.0);
            double expected = 0.0;
            double actual = FIND_ZERO.find_zero(xs);
            assertEquals(expected, actual, 1e-10);
        }

    @Test
        public void test_cohere_4() {
            List<Double> xs = Arrays.asList();
            assertThrows(ArithmeticException.class, () -> FIND_ZERO.find_zero(xs));
        }

    @Test
        public void test_cohere_5() {
            List<Double> xs = null;
            assertThrows(NullPointerException.class, () -> FIND_ZERO.find_zero(xs));
        }

    @Test
        public void test_cohere_6() {
            List<Double> xs = Arrays.asList(-2.0, -3.0, -4.0);
            double expected = 0.0;
            double actual = FIND_ZERO.find_zero(xs);
            assertEquals(expected, actual, 1e-10);
        }
}
