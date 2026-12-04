package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.DERIVATIVE;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class DERIVATIVETest {

    @Test
    public void testDerivativeNormalCase() {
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
    public void testDerivativeBoundaryValues() {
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
    public void testDerivativeEdgeCase() {
        List<Integer> input = new ArrayList<>();
        input.add(0);
        input.add(0);
        input.add(0);
        List<Integer> expected = new ArrayList<>();
        assertEquals(expected, DERIVATIVE.derivative(input));
    }

    @Test
    public void testDerivativeEmptyInput() {
        List<Integer> input = new ArrayList<>();
        assertThrows(IndexOutOfBoundsException.class, () -> DERIVATIVE.derivative(input));
    }

    @Test
    public void testDerivativeNullInput() {
        assertThrows(NullPointerException.class, () -> DERIVATIVE.derivative(null));
    }

    @Test
    public void testDerivativeNegativeNumbers() {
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