package humaneval;

import humaneval.correct.ADD_ELEMENTS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class ADD_ELEMENTSTest {

    private ArrayList<Integer> list(Integer... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    @Test
    void sumsElementsWithAtMostTwoDigitsFromExample() {
        assertEquals(24, ADD_ELEMENTS.add_elements(
                list(111, 21, 3, 4000, 5, 6, 7, 8, 9), 4));
    }

    @Test
    void includesZeroAndOneDigitValues() {
        assertEquals(9, ADD_ELEMENTS.add_elements(list(0, 1, 8), 3));
    }

    @Test
    void includesTwoDigitValuesAtBoundary() {
        assertEquals(198, ADD_ELEMENTS.add_elements(list(99, 99), 2));
    }

    @Test
    void negativeSignCountsAsADigit() {
        assertEquals(-9, ADD_ELEMENTS.add_elements(list(-9), 1));
    }

    @Test
    void excludesNegativeValuesWithTwoDigitsApartFromSign() {
        assertEquals(0, ADD_ELEMENTS.add_elements(list(-10), 1));
    }

    @Test
    void sumsOnlyTheFirstKElements() {
        assertEquals(3, ADD_ELEMENTS.add_elements(list(1, 2, 1000, 4), 2));
    }

    @Test
    void firstElementCanBeExcludedWhileLaterElementsAreIgnored() {
        assertEquals(0, ADD_ELEMENTS.add_elements(list(100, 2, 3), 1));
    }

    @Test
    void handlesKEqualToArrayLength() {
        assertEquals(15, ADD_ELEMENTS.add_elements(list(1, 2, 3, 4, 5), 5));
    }

    @Test
    void returnsZeroWhenNoConsideredElementsHaveAtMostTwoDigits() {
        assertEquals(0, ADD_ELEMENTS.add_elements(list(100, -100, 1000), 3));
    }

    @Test
    void handlesSingleElementArray() {
        assertEquals(42, ADD_ELEMENTS.add_elements(list(42), 1));
    }
}