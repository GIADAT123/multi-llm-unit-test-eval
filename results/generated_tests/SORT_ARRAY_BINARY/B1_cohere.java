package humaneval;

import humaneval.correct.SORT_ARRAY_BINARY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

public class SORT_ARRAY_BINARYTest {

    @Test
    public void testSortArrayBinary() {
        // Normal case
        ArrayList<Integer> arr1 = new ArrayList<>(Arrays.asList(1, 5, 2, 3, 4));
        ArrayList<Integer> expected1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ArrayList<Integer> actual1 = SORT_ARRAY_BINARY.sort_array_binary(arr1);
        assertEquals(expected1, actual1);

        // Boundary value
        ArrayList<Integer> arr2 = new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15));
        ArrayList<Integer> expected2 = new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15));
        ArrayList<Integer> actual2 = SORT_ARRAY_BINARY.sort_array_binary(arr2);
        assertEquals(expected2, actual2);

        // Edge case: negative numbers
        ArrayList<Integer> arr3 = new ArrayList<>(Arrays.asList(-2, -3, -4, -5, -6));
        ArrayList<Integer> expected3 = new ArrayList<>(Arrays.asList(-6, -5, -4, -3, -2));
        ArrayList<Integer> actual3 = SORT_ARRAY_BINARY.sort_array_binary(arr3);
        assertEquals(expected3, actual3);

        // Edge case: all ones
        ArrayList<Integer> arr4 = new ArrayList<>(Arrays.asList(1, 3, 7, 15, 31));
        ArrayList<Integer> expected4 = new ArrayList<>(Arrays.asList(1, 3, 7, 15, 31));
        ArrayList<Integer> actual4 = SORT_ARRAY_BINARY.sort_array_binary(arr4);
        assertEquals(expected4, actual4);

        // Empty input
        ArrayList<Integer> arr5 = new ArrayList<>();
        ArrayList<Integer> expected5 = new ArrayList<>();
        ArrayList<Integer> actual5 = SORT_ARRAY_BINARY.sort_array_binary(arr5);
        assertEquals(expected5, actual5);

        // Null input
        ArrayList<Integer> arr6 = null;
        assertThrows(NullPointerException.class, () -> SORT_ARRAY_BINARY.sort_array_binary(arr6));
    }
}