package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.DERIVATIVE;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

public class DERIVATIVETest {

    @Test
    public void testDerivativeNormalCase() {
        List<Integer> input = Arrays.asList(3, 1, 2, 4, 5);
        List<Integer> expected = Arrays.asList(1, 4, 12, 20);
        assertEquals(expected, DERIVATIVE.derivative(input));
    }

    @Test
    public void testDerivativeBoundaryValues() {
        List<Integer> input = Arrays.asList(1, 2, 3);
        List<Integer> expected = Arrays.asList(2, 6);
        assertEquals(expected, DERIVATIVE.derivative(input));
    }

    @Test
    public void testDerivativeEdgeCase() {
        // Polynomial: 0 + 0*x + 0*x^2 -> Derivative: 0 + 0*x (coefficients: [0, 0])
        List<Integer> input = Arrays.asList(0, 0, 0);
        List<Integer> expected = Arrays.asList(0, 0);
        assertEquals(expected, DERIVATIVE.derivative(input));
    }

    @Test
    public void testDerivativeEmptyInput() {
        List<Integer> input = new ArrayList<>();
        List<Integer> expected = new ArrayList<>();
        // The implementation loops from i=1 to < size; for size=0, it returns an empty list without throwing.
        assertEquals(expected, DERIVATIVE.derivative(input));
    }

    @Test
    public void testDerivativeSingleElementInput() {
        // Polynomial: xs[0] (constant), derivative should be empty list
        List<Integer> input = Arrays.asList(5);
        List<Integer> expected = new ArrayList<>();
        assertEquals(expected, DERIVATIVE.derivative(input));
    }

    @Test
    public void testDerivativeNullInput() {
        assertThrows(NullPointerException.class, () -> DERIVATIVE.derivative(null));
    }

    @Test
    public void testDerivativeNegativeNumbers() {
        List<Integer> input = Arrays.asList(-3, -1, -2, -4, -5);
        List<Integer> expected = Arrays.asList(-1, -4, -12, -20);
        assertEquals(expected, DERIVATIVE.derivative(input));
    }
}