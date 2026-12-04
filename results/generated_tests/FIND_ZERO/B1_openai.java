package humaneval;

import humaneval.correct.FIND_ZERO;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FIND_ZEROTest {

    private static final double TOLERANCE = 1e-9;

    @Test
    void polyEvaluatesPolynomialAtZeroAndNonzeroValues() {
        List<Double> coefficients = Arrays.asList(2.0, -3.0, 4.0);

        assertEquals(2.0, FIND_ZERO.poly(coefficients, 0.0), TOLERANCE);
        assertEquals(3.0, FIND_ZERO.poly(coefficients, 1.0), TOLERANCE);
        assertEquals(9.0, FIND_ZERO.poly(coefficients, -1.0), TOLERANCE);
    }

    @Test
    void polyHandlesEmptyAndSingleCoefficientLists() {
        assertEquals(0.0, FIND_ZERO.poly(Collections.emptyList(), 5.0), TOLERANCE);
        assertEquals(7.5, FIND_ZERO.poly(Collections.singletonList(7.5), -3.0), TOLERANCE);
    }

    @Test
    void polySupportsNegativeCoefficientsAndInputs() {
        List<Double> coefficients = Arrays.asList(-1.0, 2.0, -3.0);

        assertEquals(-6.0, FIND_ZERO.poly(coefficients, -1.0), TOLERANCE);
        assertEquals(-2.0, FIND_ZERO.poly(coefficients, 1.0), TOLERANCE);
    }

    @Test
    void findZeroFindsLinearRootWithinInitialInterval() {
        List<Double> coefficients = Arrays.asList(-0.5, 1.0);

        assertEquals(0.5, FIND_ZERO.find_zero(coefficients), TOLERANCE);
    }

    @Test
    void findZeroFindsNegativeLinearRoot() {
        List<Double> coefficients = Arrays.asList(0.25, 1.0);

        assertEquals(-0.25, FIND_ZERO.find_zero(coefficients), TOLERANCE);
    }

    @Test
    void findZeroExpandsSearchIntervalForRootsOutsideInitialBounds() {
        List<Double> positiveRootCoefficients = Arrays.asList(-3.0, 1.0);
        List<Double> negativeRootCoefficients = Arrays.asList(3.0, 1.0);

        assertEquals(3.0, FIND_ZERO.find_zero(positiveRootCoefficients), TOLERANCE);
        assertEquals(-3.0, FIND_ZERO.find_zero(negativeRootCoefficients), TOLERANCE);
    }

    @Test
    void findZeroHandlesRootAtInitialBoundary() {
        List<Double> coefficients = Arrays.asList(-1.0, 1.0);

        assertEquals(1.0, FIND_ZERO.find_zero(coefficients), TOLERANCE);
    }

    @Test
    void findZeroReturnsLowerEndpointWhenPolynomialIsZeroThroughout() {
        assertEquals(-1.0, FIND_ZERO.find_zero(Collections.emptyList()), TOLERANCE);
        assertEquals(-1.0, FIND_ZERO.find_zero(Collections.singletonList(0.0)), TOLERANCE);
    }

    @Test
    void findZeroReturnsLowerEndpointForNonzeroConstantPolynomial() {
        assertEquals(-1.0, FIND_ZERO.find_zero(Collections.singletonList(2.0)), TOLERANCE);
        assertEquals(-1.0, FIND_ZERO.find_zero(Collections.singletonList(-2.0)), TOLERANCE);
    }

    @Test
    void polyRejectsNullCoefficientList() {
        assertThrows(NullPointerException.class, () -> FIND_ZERO.poly(null, 1.0));
    }

    @Test
    void findZeroRejectsNullCoefficientList() {
        assertThrows(NullPointerException.class, () -> FIND_ZERO.find_zero(null));
    }
}