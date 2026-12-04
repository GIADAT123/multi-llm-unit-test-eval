package humaneval;

import humaneval.correct.SORT_ARRAY_BINARY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

public class SORT_ARRAY_BINARYTest {

    @Test
    public void testSortArrayBinary() {
        // Normal case: [1, 5, 2, 3, 4]
        // Binary ones count:
        // 1 -> 1 (binary: 1)
        // 5 -> 2 (binary: 101)
        // 2 -> 1 (binary: 10) -> sorted by decimal: 1, then 2
        // 3 -> 2 (binary: 11) -> sorted by decimal: 3, then 5
        // 4 -> 1 (binary: 100) -> Wait! Let's check binary representation:
        // 1: 1 (1 one)
        // 2: 10 (1 one)
        // 4: 100 (1 one)
        // 3: 11 (2 ones)
        // 5: 101 (2 ones)
        // With equal number of ones (1, 2, 4 all have 1 one), sorting by decimal gives: [1, 2, 4].
        // Equal number of ones (3, 5 both have 2 ones), sorting by decimal gives: [3, 5].
        // Combined expected result: [1, 2, 4, 3, 5].
        ArrayList<Integer> arr1 = new ArrayList<>(Arrays.asList(1, 5, 2, 3, 4));
        ArrayList<Integer> expected1 = new ArrayList<>(Arrays.asList(1, 2, 4, 3, 5));
        ArrayList<Integer> actual1 = SORT_ARRAY_BINARY.sort_array_binary(arr1);
        assertEquals(expected1, actual1);

        // Boundary value / larger array
        ArrayList<Integer> arr2 = new ArrayList<>(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15));
        ArrayList<Integer> expected2 = new ArrayList<>(Arrays.asList(0, 1, 2, 4, 8, 3, 5, 6, 9, 10, 12, 7, 11, 13, 14, 15));
        ArrayList<Integer> actual2 = SORT_ARRAY_BINARY.sort_array_binary(arr2);
        assertEquals(expected2, actual2);

        // Edge case: negative numbers
        ArrayList<Integer> arr3 = new ArrayList<>(Arrays.asList(-2, -3, -4, -5, -6));
        ArrayList<Integer> expected3 = new ArrayList<>(Arrays.asList(-6, -5, -4, -3, -2));
        ArrayList<Integer> actual3 = SORT_ARRAY_BINARY.sort_array_binary(arr3);
        assertEquals(expected3, actual3);

        // Edge case: all ones count / equal ones
        ArrayList<Integer> arr4 = new ArrayList<>(Arrays.asList(3, 1, 15, 7, 31));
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
        
        // Test number_ones function directly via sorting behavior or auxiliary test cases
        // (Checking negative numbers explicitly with number_ones behavior)
        ArrayList<Integer> arr7 = new ArrayList<>(Arrays.asList(-1, 1));
        // -1 has abs 1 (1 one), 1 has 1 (1 one). Sorted by decimal: -1, then 1.
        ArrayList<Integer> expected7 = new ArrayList<>(Arrays.asList(-1, 1));
        ArrayList<Integer> actual7 = SORT_ARRAY_BINARY.sort_array_binary(arr7);
        assertEquals(expected7, actual7);
    }
}