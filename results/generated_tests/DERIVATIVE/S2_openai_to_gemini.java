package humaneval;

import humaneval.correct.DERIVATIVE;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DERIVATIVETest {

    @Test
    void computesDerivativeForDocumentedExamples() {
        assertEquals(Arrays.asList(1, 4, 12, 20),
                DERIVATIVE.derivative(Arrays.asList(3, 1, 2, 4, 5)));
        assertEquals(Arrays.asList(2, 6),
                DERIVATIVE.derivative(Arrays.asList(1, 2, 3)));
    }

    @Test
    void computesDerivativeForConstantPolynomial() {
        assertEquals(Collections.emptyList(),
                DERIVATIVE.derivative(Collections.singletonList(7)));
    }

    @Test
    void computesDerivativeForZeroAndEmptyPolynomials() {
        assertEquals(Collections.emptyList(),
                DERIVATIVE.derivative(Collections.singletonList(0)));
        assertEquals(Collections.emptyList(),
                DERIVATIVE.derivative(Collections.emptyList()));
    }

    @Test
    void computesDerivativeWithNegativeAndZeroCoefficients() {
        // Polynomial: 5 - 4*x + 0*x^2 + 3*x^3 - 5*x^4
        // Derivative: -4 + 0*x + 9*x^2 - 20*x^3
        // Coefficients: [-4, 0, 9, -20]
        assertEquals(Arrays.asList(-4, 0, 9, -20),
                DERIVATIVE.derivative(Arrays.asList(5, -4, 0, 3, -5)));
    }

    @Test
    void doesNotModifyInputList() {
        List<Integer> input = Arrays.asList(3, 1, 2, 4, 5);
        List<Integer> original = Arrays.asList(3, 1, 2, 4, 5);

        DERIVATIVE.derivative(input);

        assertEquals(original, input);
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> DERIVATIVE.derivative(null));
    }
}