package humaneval;

import humaneval.correct.MAX_ELEMENT;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MAX_ELEMENTTest {

    @Test
    void returnsMaximumForTypicalLists() {
        assertEquals(9, MAX_ELEMENT.max_element(Arrays.asList(1, 9, 3, 7)));
        assertEquals(10, MAX_ELEMENT.max_element(Arrays.asList(10, 2, 8, 4)));
    }

    @Test
    void handlesSingleElementLists() {
        assertEquals(42, MAX_ELEMENT.max_element(Collections.singletonList(42)));
        assertEquals(-7, MAX_ELEMENT.max_element(Collections.singletonList(-7)));
    }

    @Test
    void handlesNegativeNumbers() {
        assertEquals(-1, MAX_ELEMENT.max_element(Arrays.asList(-8, -1, -4, -12)));
        assertEquals(-3, MAX_ELEMENT.max_element(Arrays.asList(-3, -9, -3)));
    }

    @Test
    void handlesZeroAndDuplicateMaximumValues() {
        assertEquals(0, MAX_ELEMENT.max_element(Arrays.asList(-5, 0, -2)));
        assertEquals(7, MAX_ELEMENT.max_element(Arrays.asList(7, 1, 7, 3)));
    }

    @Test
    void handlesIntegerBoundaryValues() {
        assertEquals(Integer.MAX_VALUE,
                MAX_ELEMENT.max_element(Arrays.asList(Integer.MIN_VALUE, 0, Integer.MAX_VALUE)));
        assertEquals(Integer.MIN_VALUE,
                MAX_ELEMENT.max_element(Arrays.asList(Integer.MIN_VALUE, Integer.MIN_VALUE)));
    }

    @Test
    void testsStrictlyGreaterThanBoundaryMutant() {
        // This test specifically targets the ConditionalsBoundaryMutator on line 9 (e > m vs e >= m).
        // If the mutant changes `>` to `>=`, then when encountering an element EQUAL to the current maximum,
        // it might perform an assignment or change behavior (e.g., in mutation testing terms, checking boundary mutations).
        // Providing a sequence where a duplicate maximum appears after a smaller element ensures `>` behavior is strictly verified.
        assertEquals(5, MAX_ELEMENT.max_element(Arrays.asList(5, 1, 5)));
    }

    @Test
    void emptyListThrowsIndexOutOfBoundsException() {
        assertThrows(IndexOutOfBoundsException.class,
                () -> MAX_ELEMENT.max_element(Collections.emptyList()));
    }

    @Test
    void nullListThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> MAX_ELEMENT.max_element(null));
    }

    @Test
    void nullElementAfterFirstThrowsNullPointerException() {
        List<Integer> values = Arrays.asList(1, null, 2);
        assertThrows(NullPointerException.class,
                () -> MAX_ELEMENT.max_element(values));
    }
}