package humaneval;

import humaneval.correct.GET_ODD_COLLATZ;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class GET_ODD_COLLATZTest {

    @Test
    public void testGetOddCollatz() {
        // Example case: n = 5 -> Collatz: [5, 16, 8, 4, 2, 1] -> Odd numbers sorted: [1, 5]
        ArrayList<Integer> expected5 = new ArrayList<>(Arrays.asList(1, 5));
        assertEquals(expected5, GET_ODD_COLLATZ.get_odd_collatz(5));

        // Test case: n = 3 -> Collatz for 3: [3, 10, 5, 16, 8, 4, 2, 1] -> Odd numbers: 3, 5, 1 -> Sorted: [1, 3, 5]
        ArrayList<Integer> expected3 = new ArrayList<>(Arrays.asList(1, 3, 5));
        assertEquals(expected3, GET_ODD_COLLATZ.get_odd_collatz(3));

        // Edge case: n = 1 -> Collatz(1) is [1] -> Sorted: [1]
        ArrayList<Integer> expected1 = new ArrayList<>(Arrays.asList(1));
        assertEquals(expected1, GET_ODD_COLLATZ.get_odd_collatz(1));

        // Test case with a larger number: n = 6 -> Collatz: [6, 3, 10, 5, 16, 8, 4, 2, 1] -> Odd numbers: 3, 5, 1 -> Sorted: [1, 3, 5]
        ArrayList<Integer> expected6 = new ArrayList<>(Arrays.asList(1, 3, 5));
        assertEquals(expected6, GET_ODD_COLLATZ.get_odd_collatz(6));
    }
}