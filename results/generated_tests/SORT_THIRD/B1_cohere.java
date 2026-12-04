package humaneval;

import humaneval.correct.SORT_THIRD;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SORT_THIRDTest {

    @Test
    public void testSortThird() {
        SORT_THIRD sortThird = new SORT_THIRD();

        // Normal case with positive numbers
        List<Integer> input1 = Arrays.asList(5, 3, 8, 1, 10, 2);
        List<Integer> expected1 = Arrays.asList(1, 3, 2, 5, 8, 10);
        List<Integer> result1 = sortThird.sort_third(input1);
        assertEquals(expected1, result1);

        // Boundary value case with a list size of 3
        List<Integer> input2 = Arrays.asList(1, 2, 3);
        List<Integer> expected2 = Arrays.asList(1, 2, 3);
        List<Integer> result2 = sortThird.sort_third(input2);
        assertEquals(expected2, result2);

        // Edge case with negative numbers
        List<Integer> input3 = Arrays.asList(-5, -3, -8, -1, -10, -2);
        List<Integer> expected3 = Arrays.asList(-10, -8, -2, -5, -3, -1);
        List<Integer> result3 = sortThird.sort_third(input3);
        assertEquals(expected3, result3);

        // Empty list case
        List<Integer> input4 = new ArrayList<>();
        List<Integer> expected4 = new ArrayList<>();
        List<Integer> result4 = sortThird.sort_third(input4);
        assertEquals(expected4, result4);

        // Null list case
        List<Integer> input5 = null;
        List<Integer> expected5 = null;
        List<Integer> result5 = sortThird.sort_third(input5);
        assertEquals(expected5, result5);
    }
}