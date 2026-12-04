package humaneval;

import humaneval.correct.GET_ODD_COLLATZ;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class GET_ODD_COLLATZTest {

    @Test
    public void testGetOddCollatz() {
        // Normal case
        ArrayList<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(5);
        assertEquals(expected, GET_ODD_COLLATZ.get_odd_collatz(5));

        // Boundary value
        expected = new ArrayList<>();
        expected.add(1);
        expected.add(3);
        assertEquals(expected, GET_ODD_COLLATZ.get_odd_collatz(3));

        // Edge case: n = 1
        expected = new ArrayList<>();
        expected.add(1);
        assertEquals(expected, GET_ODD_COLLATZ.get_odd_collatz(1));

        // Negative number
        expected = new ArrayList<>();
        expected.add(1);
        expected.add(7);
        assertEquals(expected, GET_ODD_COLLATZ.get_odd_collatz(-7));

        // Empty input
        expected = new ArrayList<>();
        assertEquals(expected, GET_ODD_COLLATZ.get_odd_collatz(0));
    }
}