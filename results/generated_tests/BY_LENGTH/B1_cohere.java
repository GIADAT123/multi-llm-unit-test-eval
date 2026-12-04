package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

import humaneval.correct.BY_LENGTH;

public class BY_LENGTHTest {

    @Test
    public void testByLength() {
        BY_LENGTH byLength = new BY_LENGTH();
        
        // Normal case
        ArrayList<Integer> input1 = new ArrayList<>(Arrays.asList(2, 1, 1, 4, 5, 8, 2, 3));
        ArrayList<String> expected1 = new ArrayList<>(Arrays.asList("Eight", "Five", "Four", "Three", "Two", "Two", "One", "One"));
        ArrayList<String> result1 = byLength.by_length(input1);
        assertEquals(expected1, result1);

        // Boundary values
        ArrayList<Integer> input2 = new ArrayList<>(Arrays.asList(1, 9));
        ArrayList<String> expected2 = new ArrayList<>(Arrays.asList("One", "Nine"));
        ArrayList<String> result2 = byLength.by_length(input2);
        assertEquals(expected2, result2);

        // Edge case: empty array
        ArrayList<Integer> input3 = new ArrayList<>();
        ArrayList<String> expected3 = new ArrayList<>();
        ArrayList<String> result3 = byLength.by_length(input3);
        assertEquals(expected3, result3);

        // Edge case: array with only one element
        ArrayList<Integer> input4 = new ArrayList<>(Arrays.asList(5));
        ArrayList<String> expected4 = new ArrayList<>(Arrays.asList("Five"));
        ArrayList<String> result4 = byLength.by_length(input4);
        assertEquals(expected4, result4);

        // Edge case: array with negative numbers
        ArrayList<Integer> input5 = new ArrayList<>(Arrays.asList(1, -1, 55));
        ArrayList<String> expected5 = new ArrayList<>(Arrays.asList("One"));
        ArrayList<String> result5 = byLength.by_length(input5);
        assertEquals(expected5, result5);
    }
}