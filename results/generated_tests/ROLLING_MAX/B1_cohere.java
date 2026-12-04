package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import humaneval.correct.ROLLING_MAX;

public class ROLLING_MAXTest {

    @Test
    public void testRollingMax() {
        // Normal case: List with positive numbers
        List<Integer> input1 = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        List<Integer> expected1 = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        assertEquals(expected1, ROLLING_MAX.rolling_max(input1));

        // Boundary value: List with a single number
        List<Integer> input2 = new ArrayList<>(List.of(10));
        List<Integer> expected2 = new ArrayList<>(List.of(10));
        assertEquals(expected2, ROLLING_MAX.rolling_max(input2));

        // Edge case: List with negative numbers
        List<Integer> input3 = new ArrayList<>(List.of(-5, -3, -1, -2, -4));
        List<Integer> expected3 = new ArrayList<>(List.of(-5, -3, -1, -1, -1));
        assertEquals(expected3, ROLLING_MAX.rolling_max(input3));

        // Edge case: List with mixed positive and negative numbers
        List<Integer> input4 = new ArrayList<>(List.of(3, -2, 5, -1, 2));
        List<Integer> expected4 = new ArrayList<>(List.of(3, 3, 5, 5, 5));
        assertEquals(expected4, ROLLING_MAX.rolling_max(input4));

        // Empty list case
        List<Integer> input5 = new ArrayList<>();
        List<Integer> expected5 = new ArrayList<>();
        assertEquals(expected5, ROLLING_MAX.rolling_max(input5));

        // Null input case
        assertThrows(NullPointerException.class, () -> ROLLING_MAX.rolling_max(null));
    }
}