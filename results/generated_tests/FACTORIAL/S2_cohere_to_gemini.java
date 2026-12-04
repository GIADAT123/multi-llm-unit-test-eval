package humaneval;

import humaneval.correct.FACTORIAL;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FACTORIALTest {

    @Test
    public void testFactorial() {
        // Normal case: n = 5
        // i=1 (odd): sum 1 to 1 -> 1
        // i=2 (even): factorial of 2 -> 2
        // i=3 (odd): sum 1 to 3 -> 1+2+3 = 6
        // i=4 (even): factorial of 4 -> 24
        // i=5 (odd): sum 1 to 5 -> 1+2+3+4+5 = 15
        ArrayList<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(2);
        expected.add(6);
        expected.add(24);
        expected.add(15);
        assertEquals(expected, FACTORIAL.factorial(5));

        // Boundary value: n = 0 (loop doesn't run, returns empty list)
        ArrayList<Integer> expectedEmpty = new ArrayList<>();
        assertEquals(expectedEmpty, FACTORIAL.factorial(0));

        // Edge case: n = 1
        ArrayList<Integer> expectedOne = new ArrayList<>();
        expectedOne.add(1);
        assertEquals(expectedOne, FACTORIAL.factorial(1));

        // Negative number or zero/negative boundary (loop i <= n won't execute if n <= 0)
        ArrayList<Integer> expectedNegative = new ArrayList<>();
        assertEquals(expectedNegative, FACTORIAL.factorial(-5));
    }
}