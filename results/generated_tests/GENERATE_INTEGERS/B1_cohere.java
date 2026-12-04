package humaneval;

import humaneval.correct.GENERATE_INTEGERS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class GENERATE_INTEGERSTest {

    @Test
    public void testGenerateIntegers() {
        // Normal case
        ArrayList<Integer> expected = new ArrayList<>();
        expected.add(2);
        expected.add(4);
        expected.add(6);
        expected.add(8);
        ArrayList<Integer> result = GENERATE_INTEGERS.generate_integers(2, 8);
        assertEquals(expected, result);

        // Boundary values
        result = GENERATE_INTEGERS.generate_integers(2, 2);
        assertEquals(expected, result);

        result = GENERATE_INTEGERS.generate_integers(8, 8);
        assertEquals(expected, result);

        // Edge case: a and b are equal and not in the range [2, 8]
        result = GENERATE_INTEGERS.generate_integers(10, 10);
        assertTrue(result.isEmpty());

        // Edge case: a and b are not in the range [2, 8]
        result = GENERATE_INTEGERS.generate_integers(10, 14);
        assertTrue(result.isEmpty());

        // Negative numbers
        result = GENERATE_INTEGERS.generate_integers(-2, -8);
        assertTrue(result.isEmpty());

        result = GENERATE_INTEGERS.generate_integers(-8, -2);
        assertTrue(result.isEmpty());

        // Empty/null inputs
        result = GENERATE_INTEGERS.generate_integers(0, 0);
        assertTrue(result.isEmpty());

        result = GENERATE_INTEGERS.generate_integers(0, 8);
        expected = new ArrayList<>();
        expected.add(2);
        expected.add(4);
        expected.add(6);
        expected.add(8);
        assertEquals(expected, result);
    }
}