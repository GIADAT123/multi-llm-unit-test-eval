package humaneval;

import humaneval.correct.SOLUTION;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SOLUTIONTest {

    @Test
    public void testSolution() {
        // Example 1: solution([5, 8, 7, 1]) ==> 12
        // Even positions: index 0 (5 - odd), index 2 (7 - odd) -> 5 + 7 = 12
        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(5, 8, 7, 1));
        assertEquals(12, SOLUTION.solution(list1));

        // Example 2: solution([3, 3, 3, 3, 3]) ==> 9
        // Even positions: index 0 (3), index 2 (3), index 4 (3) -> 3 + 3 + 3 = 9
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(3, 3, 3, 3, 3));
        assertEquals(9, SOLUTION.solution(list2));

        // Example 3: solution([30, 13, 24, 321]) ==> 0
        // Even positions: index 0 (30 - even), index 2 (24 - even) -> 0
        ArrayList<Integer> list3 = new ArrayList<>(Arrays.asList(30, 13, 24, 321));
        assertEquals(0, SOLUTION.solution(list3));

        // Test case: list with all odd elements at different positions
        // list: [1, 3, 5, 7] -> even positions are index 0 (1) and index 2 (5) -> sum = 6
        ArrayList<Integer> list4 = new ArrayList<>(Arrays.asList(1, 3, 5, 7));
        assertEquals(6, SOLUTION.solution(list4));

        // Boundary value: empty list
        ArrayList<Integer> list5 = new ArrayList<>();
        assertEquals(0, SOLUTION.solution(list5));

        // Boundary value: list with one odd element
        ArrayList<Integer> list6 = new ArrayList<>(Arrays.asList(5));
        assertEquals(5, SOLUTION.solution(list6));

        // Boundary value: list with one even element
        ArrayList<Integer> list7 = new ArrayList<>(Arrays.asList(4));
        assertEquals(0, SOLUTION.solution(list7));

        // Negative numbers
        // list: [-3, 8, -7, 1] -> even positions: index 0 (-3, odd), index 2 (-7, odd) -> -3 + (-7) = -10
        ArrayList<Integer> list8 = new ArrayList<>(Arrays.asList(-3, 8, -7, 1));
        assertEquals(-10, SOLUTION.solution(list8));
    }
}