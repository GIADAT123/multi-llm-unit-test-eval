package humaneval;

import humaneval.correct.MAKE_A_PILE;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class MAKE_A_PILETest {

    @Test
    void returnsExpectedPileForOddInput() {
        assertEquals(Arrays.asList(3, 5, 7), MAKE_A_PILE.make_a_pile(3));
    }

    @Test
    void returnsExpectedPileForEvenInput() {
        assertEquals(Arrays.asList(4, 6, 8, 10), MAKE_A_PILE.make_a_pile(4));
    }

    @Test
    void handlesSmallestPositiveInput() {
        assertEquals(Arrays.asList(1), MAKE_A_PILE.make_a_pile(1));
    }

    @Test
    void handlesTwoLevels() {
        assertEquals(Arrays.asList(2, 4), MAKE_A_PILE.make_a_pile(2));
    }

    @Test
    void returnsOneLevelForZeroInput() {
        assertEquals(new ArrayList<Integer>(), MAKE_A_PILE.make_a_pile(0));
    }

    @Test
    void returnsEmptyPileForNegativeInput() {
        assertEquals(new ArrayList<Integer>(), MAKE_A_PILE.make_a_pile(-3));
    }

    @Test
    void pileHasRequestedNumberOfLevelsAndIncreasesByTwo() {
        int n = 7;
        ArrayList<Integer> pile = MAKE_A_PILE.make_a_pile(n);

        assertEquals(n, pile.size());
        assertEquals(n, pile.get(0));
        for (int i = 1; i < pile.size(); i++) {
            assertEquals(pile.get(i - 1) + 2, pile.get(i));
        }
    }
}