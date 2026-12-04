package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

import humaneval.correct.BY_LENGTH;

public class BY_LENGTHTest {

    @Test
    public void testByLength() {
        // Normal case from specification
        ArrayList<Integer> input1 = new ArrayList<>(Arrays.asList(2, 1, 1, 4, 5, 8, 2, 3));
        ArrayList<String> expected1 = new ArrayList<>(Arrays.asList("Eight", "Five", "Four", "Three", "Two", "Two", "One", "One"));
        ArrayList<String> result1 = BY_LENGTH.by_length(input1);
        assertEquals(expected1, result1);

        // Boundary values (sorted descending: 9 then 1 -> ["Nine", "One"])
        ArrayList<Integer> input2 = new ArrayList<>(Arrays.asList(1, 9));
        ArrayList<String> expected2 = new ArrayList<>(Arrays.asList("Nine", "One"));
        ArrayList<String> result2 = BY_LENGTH.by_length(input2);
        assertEquals(expected2, result2);

        // Edge case: empty array
        ArrayList<Integer> input3 = new ArrayList<>();
        ArrayList<String> expected3 = new ArrayList<>();
        ArrayList<String> result3 = BY_LENGTH.by_length(input3);
        assertEquals(expected3, result3);

        // Edge case: array with only one element
        ArrayList<Integer> input4 = new ArrayList<>(Arrays.asList(5));
        ArrayList<String> expected4 = new ArrayList<>(Arrays.asList("Five"));
        ArrayList<String> result4 = BY_LENGTH.by_length(input4);
        assertEquals(expected4, result4);

        // Edge case: array with negative numbers and out-of-range numbers
        ArrayList<Integer> input5 = new ArrayList<>(Arrays.asList(1, -1, 55));
        ArrayList<String> expected5 = new ArrayList<>(Arrays.asList("One"));
        ArrayList<String> result5 = BY_LENGTH.by_length(input5);
        assertEquals(expected5, result5);
        
        // Additional edge case: all numbers filtered out (none between 1 and 9)
        ArrayList<Integer> input6 = new ArrayList<>(Arrays.asList(0, 10, -5, 100));
        ArrayList<String> expected6 = new ArrayList<>();
        ArrayList<String> result6 = BY_LENGTH.by_length(input6);
        assertEquals(expected6, result6);
    }
}