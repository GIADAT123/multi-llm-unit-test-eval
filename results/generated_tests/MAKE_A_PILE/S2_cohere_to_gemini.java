package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import humaneval.correct.MAKE_A_PILE;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

public class MAKE_A_PILETest {

    @Test
    public void testMakeAPile() {
        // Example case: n = 3 -> [3, 5, 7]
        ArrayList<Integer> expected3 = new ArrayList<>(Arrays.asList(3, 5, 7));
        assertEquals(expected3, MAKE_A_PILE.make_a_pile(3));

        // Boundary value: n = 1 -> [1]
        ArrayList<Integer> expected1 = new ArrayList<>(Arrays.asList(1));
        assertEquals(expected1, MAKE_A_PILE.make_a_pile(1));

        // Even number case: n = 4 -> [4, 6, 8, 10]
        ArrayList<Integer> expected4 = new ArrayList<>(Arrays.asList(4, 6, 8, 10));
        assertEquals(expected4, MAKE_A_PILE.make_a_pile(4));

        // Edge case: n = 0 -> []
        ArrayList<Integer> expected0 = new ArrayList<>();
        assertEquals(expected0, MAKE_A_PILE.make_a_pile(0));
    }
}