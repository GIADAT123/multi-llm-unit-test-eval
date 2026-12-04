package humaneval;

import humaneval.correct.BY_LENGTH;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class BY_LENGTHTest {

    @Test
    void sortsValidDigitsDescendingAndMapsThemToNames() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(2, 1, 1, 4, 5, 8, 2, 3));

        assertEquals(
                Arrays.asList("Eight", "Five", "Four", "Three", "Two", "Two", "One", "One"),
                BY_LENGTH.by_length(input)
        );
    }

    @Test
    void includesBothBoundaryDigits() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 9));

        assertEquals(Arrays.asList("Nine", "One"), BY_LENGTH.by_length(input));
    }

    @Test
    void ignoresValuesOutsideTheSupportedRange() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, -1, 55, 0, 10, 9));

        assertEquals(Arrays.asList("Nine", "One"), BY_LENGTH.by_length(input));
    }

    @Test
    void preservesDuplicates() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(3, 3, 2, 2, 2));

        assertEquals(
                Arrays.asList("Three", "Three", "Two", "Two", "Two"),
                BY_LENGTH.by_length(input)
        );
    }

    @Test
    void returnsEmptyListForEmptyInput() {
        assertEquals(Collections.emptyList(), BY_LENGTH.by_length(new ArrayList<>()));
    }

    @Test
    void returnsEmptyListWhenNoValuesAreInRange() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(-5, 0, 10, 55));

        assertEquals(Collections.emptyList(), BY_LENGTH.by_length(input));
    }

    @Test
    void sortsAndMapsAllSupportedDigits() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(9, 8, 7, 6, 5, 4, 3, 2, 1));

        assertEquals(
                Arrays.asList("Nine", "Eight", "Seven", "Six", "Five", "Four", "Three", "Two", "One"),
                BY_LENGTH.by_length(input)
        );
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> BY_LENGTH.by_length(null));
    }
}