package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.MAKE_A_PILE;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;

public class MAKE_A_PILETest {

    @Test
    public void testMakeAPile() {
        // Normal case
        ArrayList<Integer> expected = new ArrayList<>();
        expected.add(3);
        expected.add(5);
        expected.add(7);
        assertEquals(expected, MAKE_A_PILE.make_a_pile(3));

        // Boundary value: n = 1
        expected = new ArrayList<>();
        expected.add(1);
        assertEquals(expected, MAKE_A_PILE.make_a_pile(1));

        // Edge case: n = 0
        expected = new ArrayList<>();
        assertEquals(expected, MAKE_A_PILE.make_a_pile(0));

        // Negative number
        assertThrows(IllegalArgumentException.class, () -> MAKE_A_PILE.make_a_pile(-1));
    }
}