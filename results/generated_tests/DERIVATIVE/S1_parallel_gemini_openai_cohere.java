package humaneval;

import humaneval.correct.DERIVATIVE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DERIVATIVETest {
    @Test
        public void test_gemini_0() {
            List<Integer> xs = Arrays.asList(3, 1, 2, 4, 5);
            List<Integer> expected = Arrays.asList(1, 4, 12, 20);
            List<Integer> actual = DERIVATIVE.derivative(xs);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            List<Integer> xs = Arrays.asList(1, 2, 3);
            List<Integer> expected = Arrays.asList(2, 6);
            List<Integer> actual = DERIVATIVE.derivative(xs);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            // Derivative of a constant like [5] is []
            List<Integer> xs = Collections.singletonList(5);
            List<Integer> actual = DERIVATIVE.derivative(xs);
            assertTrue(actual.isEmpty());
        }

    @Test
        public void test_gemini_3() {
            List<Integer> xs = Collections.emptyList();
            List<Integer> actual = DERIVATIVE.derivative(xs);
            assertTrue(actual.isEmpty());
        }

    @Test
        public void test_gemini_4() {
            // Derivative of 3 + 4x is [4]
            List<Integer> xs = Arrays.asList(3, 4);
            List<Integer> expected = Collections.singletonList(4);
            List<Integer> actual = DERIVATIVE.derivative(xs);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            // Polynomial: -3 - 2x + 5x^2
            // Derivative: -2 + 10x
            List<Integer> xs = Arrays.asList(-3, -2, 5);
            List<Integer> expected = Arrays.asList(-2, 10);
            List<Integer> actual = DERIVATIVE.derivative(xs);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            // Polynomial: 0 + 0x + 0x^2
            // Derivative: 0 + 0x
            List<Integer> xs = Arrays.asList(0, 0, 0);
            List<Integer> expected = Arrays.asList(0, 0);
            List<Integer> actual = DERIVATIVE.derivative(xs);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(Arrays.asList(1, 4, 12, 20),
                    DERIVATIVE.derivative(Arrays.asList(3, 1, 2, 4, 5)));
            assertEquals(Arrays.asList(2, 6),
                    DERIVATIVE.derivative(Arrays.asList(1, 2, 3)));
        }

    @Test
        void test_openai_1() {
            assertEquals(Collections.emptyList(),
                    DERIVATIVE.derivative(Collections.singletonList(7)));
        }

    @Test
        void test_openai_2() {
            assertEquals(Collections.emptyList(),
                    DERIVATIVE.derivative(Collections.singletonList(0)));
            assertEquals(Collections.emptyList(),
                    DERIVATIVE.derivative(Collections.emptyList()));
        }

    @Test
        void test_openai_4() {
            List<Integer> input = Arrays.asList(3, 1, 2, 4, 5);
            List<Integer> original = Arrays.asList(3, 1, 2, 4, 5);
    
            DERIVATIVE.derivative(input);
    
            assertEquals(original, input);
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> DERIVATIVE.derivative(null));
        }

    @Test
        public void test_cohere_0() {
            List<Integer> input = new ArrayList<>();
            input.add(3);
            input.add(1);
            input.add(2);
            input.add(4);
            input.add(5);
            List<Integer> expected = new ArrayList<>();
            expected.add(1);
            expected.add(4);
            expected.add(12);
            expected.add(20);
            assertEquals(expected, DERIVATIVE.derivative(input));
        }

    @Test
        public void test_cohere_1() {
            List<Integer> input = new ArrayList<>();
            input.add(1);
            input.add(2);
            input.add(3);
            List<Integer> expected = new ArrayList<>();
            expected.add(2);
            expected.add(6);
            assertEquals(expected, DERIVATIVE.derivative(input));
        }

    @Test
        public void test_cohere_5() {
            List<Integer> input = new ArrayList<>();
            input.add(-3);
            input.add(-1);
            input.add(-2);
            input.add(-4);
            input.add(-5);
            List<Integer> expected = new ArrayList<>();
            expected.add(-1);
            expected.add(-4);
            expected.add(-12);
            expected.add(-20);
            assertEquals(expected, DERIVATIVE.derivative(input));
        }
}
