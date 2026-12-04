package humaneval;

import humaneval.correct.STRANGE_SORT_LIST;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class STRANGE_SORT_LISTTest {

    @Test
    public void testStrangeSortList() {
        STRANGE_SORT_LIST strangeSortList = new STRANGE_SORT_LIST();
        
        // Normal cases (using new ArrayList to ensure the list is mutable because the method removes elements from the input list)
        List<Integer> input1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        List<Integer> expected1 = Arrays.asList(1, 4, 2, 3);
        List<Integer> actual1 = strangeSortList.strange_sort_list(input1);
        assertEquals(expected1, actual1);

        List<Integer> input2 = new ArrayList<>(Arrays.asList(5, 5, 5, 5));
        List<Integer> expected2 = Arrays.asList(5, 5, 5, 5);
        List<Integer> actual2 = strangeSortList.strange_sort_list(input2);
        assertEquals(expected2, actual2);

        // Boundary values
        List<Integer> input3 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        List<Integer> expected3 = Arrays.asList(1, 5, 2, 4, 3);
        List<Integer> actual3 = strangeSortList.strange_sort_list(input3);
        assertEquals(expected3, actual3);

        List<Integer> input4 = new ArrayList<>(Arrays.asList(1, 1, 1, 1));
        List<Integer> expected4 = Arrays.asList(1, 1, 1, 1);
        List<Integer> actual4 = strangeSortList.strange_sort_list(input4);
        assertEquals(expected4, actual4);

        // Edge cases
        List<Integer> input5 = new ArrayList<>(Collections.emptyList());
        List<Integer> expected5 = Collections.emptyList();
        List<Integer> actual5 = strangeSortList.strange_sort_list(input5);
        assertEquals(expected5, actual5);

        List<Integer> input6 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        List<Integer> expected6 = Arrays.asList(1, 10, 2, 9, 3, 8, 4, 7, 5, 6);
        List<Integer> actual6 = strangeSortList.strange_sort_list(input6);
        assertEquals(expected6, actual6);

        // Negative numbers
        List<Integer> input7 = new ArrayList<>(Arrays.asList(-1, -2, -3, -4));
        List<Integer> expected7 = Arrays.asList(-4, -1, -3, -2);
        List<Integer> actual7 = strangeSortList.strange_sort_list(input7);
        assertEquals(expected7, actual7);

        List<Integer> input8 = new ArrayList<>(Arrays.asList(1, -2, 3, -4));
        List<Integer> expected8 = Arrays.asList(-4, 1, -2, 3);
        List<Integer> actual8 = strangeSortList.strange_sort_list(input8);
        assertEquals(expected8, actual8);

        // Single element list
        List<Integer> input9 = new ArrayList<>(Arrays.asList(42));
        List<Integer> expected9 = Arrays.asList(42);
        List<Integer> actual9 = strangeSortList.strange_sort_list(input9);
        assertEquals(expected9, actual9);
    }
}