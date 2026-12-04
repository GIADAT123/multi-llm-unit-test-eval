package humaneval;

import humaneval.correct.FIND_CLOSEST_ELEMENTS;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FIND_CLOSEST_ELEMENTSTest {

    @Test
    void findsClosestPairInUnsortedInput() {
        assertArrayEquals(
                new double[]{3.0, 4.0},
                FIND_CLOSEST_ELEMENTS.find_closest_elements(
                        new double[]{10.0, 3.0, 20.0, 4.0}),
                0.0
        );
    }

    @Test
    void findsClosestPairAmongNegativeNumbers() {
        assertArrayEquals(
                new double[]{-5.0, -4.5},
                FIND_CLOSEST_ELEMENTS.find_closest_elements(
                        new double[]{-10.0, -5.0, -4.5, -1.0}),
                0.0
        );
    }

    @Test
    void findsClosestPairAcrossZero() {
        assertArrayEquals(
                new double[]{-0.25, 0.25},
                FIND_CLOSEST_ELEMENTS.find_closest_elements(
                        new double[]{-3.0, 2.0, -0.25, 0.25}),
                0.0
        );
    }

    @Test
    void returnsTheOnlyPairForTwoElementsInAscendingOrder() {
        assertArrayEquals(
                new double[]{2.0, 7.0},
                FIND_CLOSEST_ELEMENTS.find_closest_elements(new double[]{2.0, 7.0}),
                0.0
        );
    }

    @Test
    void returnsTheOnlyPairForTwoElementsInDescendingOrder() {
        assertArrayEquals(
                new double[]{-3.0, 8.0},
                FIND_CLOSEST_ELEMENTS.find_closest_elements(new double[]{8.0, -3.0}),
                0.0
        );
    }

    @Test
    void returnsDuplicateValuesAsClosestPair() {
        assertArrayEquals(
                new double[]{4.0, 4.0},
                FIND_CLOSEST_ELEMENTS.find_closest_elements(
                        new double[]{1.0, 4.0, 4.0, 9.0}),
                0.0
        );
    }

    @Test
    void keepsTheFirstPairWhenSeveralPairsTie() {
        assertArrayEquals(
                new double[]{1.0, 3.0},
                FIND_CLOSEST_ELEMENTS.find_closest_elements(
                        new double[]{1.0, 3.0, 5.0}),
                0.0
        );
    }

    @Test
    void returnsZeroPairForEmptyInput() {
        assertArrayEquals(
                new double[]{0.0, 0.0},
                FIND_CLOSEST_ELEMENTS.find_closest_elements(new double[0]),
                0.0
        );
    }

    @Test
    void returnsZeroPairForSingleElementInput() {
        assertArrayEquals(
                new double[]{0.0, 0.0},
                FIND_CLOSEST_ELEMENTS.find_closest_elements(new double[]{42.0}),
                0.0
        );
    }

    @Test
    void handlesExtremeFiniteValues() {
        assertArrayEquals(
                new double[]{-Double.MAX_VALUE, -Double.MAX_VALUE / 2.0},
                FIND_CLOSEST_ELEMENTS.find_closest_elements(
                        new double[]{Double.MAX_VALUE, -Double.MAX_VALUE,
                                -Double.MAX_VALUE / 2.0}),
                0.0
        );
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> FIND_CLOSEST_ELEMENTS.find_closest_elements(null)
        );
    }
}