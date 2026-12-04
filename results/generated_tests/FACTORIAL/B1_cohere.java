package humaneval;

import humaneval.correct.FACTORIAL;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FACTORIALTest {

    @Test
    public void testFactorial() {
        // Normal case
        ArrayList<Integer> expected = new ArrayList<>();
        expected.add(1);
        expected.add(2);
        expected.add(6);
        expected.add(24);
        expected.add(15);
        assertEquals(expected, FACTORIAL.factorial(5));

        // Boundary value: n = 0
        expected = new ArrayList<>();
        assertEquals(expected, FACTORIAL.factorial(0));

        // Edge case: n = 1
        expected.clear();
        expected.add(1);
        assertEquals(expected, FACTORIAL.factorial(1));

        // Negative number
        expected.clear();
        expected.add(1);
        expected.add(3);
        expected.add(8);
        expected.add(48);
        expected.add(6);
        assertEquals(expected, FACTORIAL.factorial(-5));
    }
}