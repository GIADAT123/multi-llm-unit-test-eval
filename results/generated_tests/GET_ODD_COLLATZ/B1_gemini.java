package humaneval;

import humaneval.correct.GET_ODD_COLLATZ;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class GET_ODD_COLLATZTest {

    @Test
    public void testCollatzForOne() {
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1));
        ArrayList<Integer> actual = GET_ODD_COLLATZ.get_odd_collatz(1);
        assertEquals(expected, actual, "Collatz(1) should return [1]");
    }

    @Test
    public void testCollatzForFive() {
        // Collatz sequence for 5: [5, 16, 8, 4, 2, 1], odd numbers: 1, 5 -> sorted: [1, 5]
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 5));
        ArrayList<Integer> actual = GET_ODD_COLLATZ.get_odd_collatz(5);
        assertEquals(expected, actual, "Collatz(5) should return [1, 5]");
    }

    @Test
    public void testCollatzForEvenNumber() {
        // Collatz sequence for 6: [6, 3, 10, 5, 16, 8, 4, 2, 1], odd numbers: 3, 5, 1 -> sorted: [1, 3, 5]
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 3, 5));
        ArrayList<Integer> actual = GET_ODD_COLLATZ.get_odd_collatz(6);
        assertEquals(expected, actual, "Collatz(6) should return [1, 3, 5]");
    }

    @Test
    public void testCollatzForLargerNumber() {
        // Collatz sequence for 3: [3, 10, 5, 16, 8, 4, 2, 1], odd numbers: 3, 5, 1 -> sorted: [1, 3, 5]
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 3, 5));
        ArrayList<Integer> actual = GET_ODD_COLLATZ.get_odd_collatz(3);
        assertEquals(expected, actual, "Collatz(3) should return [1, 3, 5]");
    }
}