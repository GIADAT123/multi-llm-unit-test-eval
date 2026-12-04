package humaneval;

import humaneval.correct.DERIVATIVE;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DERIVATIVETest {

    @Test
    public void testDerivativeExample1() {
        List<Integer> xs = Arrays.asList(3, 1, 2, 4, 5);
        List<Integer> expected = Arrays.asList(1, 4, 12, 20);
        List<Integer> actual = DERIVATIVE.derivative(xs);
        assertEquals(expected, actual);
    }

    @Test
    public void testDerivativeExample2() {
        List<Integer> xs = Arrays.asList(1, 2, 3);
        List<Integer> expected = Arrays.asList(2, 6);
        List<Integer> actual = DERIVATIVE.derivative(xs);
        assertEquals(expected, actual);
    }

    @Test
    public void testConstantPolynomial() {
        // Derivative of a constant like [5] is []
        List<Integer> xs = Collections.singletonList(5);
        List<Integer> actual = DERIVATIVE.derivative(xs);
        assertTrue(actual.isEmpty());
    }

    @Test
    public void testEmptyPolynomial() {
        List<Integer> xs = Collections.emptyList();
        List<Integer> actual = DERIVATIVE.derivative(xs);
        assertTrue(actual.isEmpty());
    }

    @Test
    public void testLinearPolynomial() {
        // Derivative of 3 + 4x is [4]
        List<Integer> xs = Arrays.asList(3, 4);
        List<Integer> expected = Collections.singletonList(4);
        List<Integer> actual = DERIVATIVE.derivative(xs);
        assertEquals(expected, actual);
    }

    @Test
    public void testNegativeCoefficients() {
        // Polynomial: -3 - 2x + 5x^2
        // Derivative: -2 + 10x
        List<Integer> xs = Arrays.asList(-3, -2, 5);
        List<Integer> expected = Arrays.asList(-2, 10);
        List<Integer> actual = DERIVATIVE.derivative(xs);
        assertEquals(expected, actual);
    }

    @Test
    public void testZeroCoefficients() {
        // Polynomial: 0 + 0x + 0x^2
        // Derivative: 0 + 0x
        List<Integer> xs = Arrays.asList(0, 0, 0);
        List<Integer> expected = Arrays.asList(0, 0);
        List<Integer> actual = DERIVATIVE.derivative(xs);
        assertEquals(expected, actual);
    }
}