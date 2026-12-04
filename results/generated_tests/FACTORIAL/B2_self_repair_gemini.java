package humaneval;

import humaneval.correct.FACTORIAL;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class FACTORIALTest {

    @Test
    public void testExampleCase() {
        // Example: f(5) == [1, 2, 6, 24, 15]
        // i = 1 (odd): sum(1..1) = 1
        // i = 2 (even): fact(2) = 1 * 2 = 2
        // i = 3 (odd): sum(1..3) = 1 + 2 + 3 = 6
        // i = 4 (even): fact(4) = 1 * 2 * 3 * 4 = 24
        // i = 5 (odd): sum(1..5) = 1 + 2 + 3 + 4 + 5 = 15
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2, 6, 24, 15));
        ArrayList<Integer> actual = FACTORIAL.factorial(5);
        assertEquals(expected, actual);
    }

    @Test
    public void testSmallestValidInput() {
        // n = 1 -> [1]
        // i = 1 (odd): sum(1..1) = 1
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1));
        ArrayList<Integer> actual = FACTORIAL.factorial(1);
        assertEquals(expected, actual);
    }

    @Test
    public void testZeroInput() {
        // n = 0 -> loop doesn't run, returns empty list
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = FACTORIAL.factorial(0);
        assertEquals(expected, actual);
    }

    @Test
    public void testNegativeInput() {
        // n = -5 -> loop doesn't run, returns empty list
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = FACTORIAL.factorial(-5);
        assertEquals(expected, actual);
    }

    @Test
    public void testLargerInput() {
        // n = 6
        // i = 1: sum(1) = 1
        // i = 2: fact(2) = 2
        // i = 3: sum(1..3) = 6
        // i = 4: fact(4) = 24
        // i = 5: sum(1..5) = 15
        // i = 6: fact(6) = 720
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2, 6, 24, 15, 720));
        ArrayList<Integer> actual = FACTORIAL.factorial(6);
        assertEquals(expected, actual);
        assertEquals(6, actual.size());
    }
}