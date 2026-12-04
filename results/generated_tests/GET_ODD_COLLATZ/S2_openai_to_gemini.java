package humaneval;

import humaneval.correct.GET_ODD_COLLATZ;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class GET_ODD_COLLATZTest {

    @Test
    void collatzOfOneContainsOnlyOne() {
        assertEquals(new ArrayList<>(Collections.singletonList(1)),
                GET_ODD_COLLATZ.get_odd_collatz(1));
    }

    @Test
    void returnsSortedOddTermsForFive() {
        assertEquals(new ArrayList<>(Arrays.asList(1, 5)),
                GET_ODD_COLLATZ.get_odd_collatz(5));
    }

    @Test
    void returnsSortedOddTermsForSix() {
        // Collatz for 6: 6 -> 3 -> 10 -> 5 -> 16 -> 8 -> 4 -> 2 -> 1
        // Odd numbers encountered: 1, 3, 5, sorted: [1, 3, 5]
        assertEquals(new ArrayList<>(Arrays.asList(1, 3, 5)),
                GET_ODD_COLLATZ.get_odd_collatz(6));
    }

    @Test
    void returnsSortedOddTermsForSeven() {
        // Collatz for 7: 7 -> 22 -> 11 -> 34 -> 17 -> 52 -> 26 -> 13 -> 40 -> 20 -> 10 -> 5 -> 16 -> 8 -> 4 -> 2 -> 1
        // Odd numbers encountered: 1, 5, 7, 11, 13, 17, sorted: [1, 5, 7, 11, 13, 17]
        assertEquals(new ArrayList<>(Arrays.asList(1, 5, 7, 11, 13, 17)),
                GET_ODD_COLLATZ.get_odd_collatz(7));
    }

    @Test
    void evenPowerOfTwoHasOnlyOneAsOddTerm() {
        assertEquals(new ArrayList<>(Collections.singletonList(1)),
                GET_ODD_COLLATZ.get_odd_collatz(8));
    }

    @Test
    void returnsSortedOddTermsForNine() {
        // Collatz for 9: 9 -> 28 -> 14 -> 7 -> 22 -> 11 -> 34 -> 17 -> 52 -> 26 -> 13 -> 40 -> 20 -> 10 -> 5 -> 16 -> 8 -> 4 -> 2 -> 1
        // Odd numbers: 1, 5, 7, 9, 11, 13, 17, sorted: [1, 5, 7, 9, 11, 13, 17]
        assertEquals(new ArrayList<>(Arrays.asList(1, 5, 7, 9, 11, 13, 17)),
                GET_ODD_COLLATZ.get_odd_collatz(9));
    }

    @Test
    void returnsSortedOddTermsForTen() {
        // Collatz for 10: 10 -> 5 -> 16 -> 8 -> 4 -> 2 -> 1
        // Odd numbers: 1, 5
        assertEquals(new ArrayList<>(Arrays.asList(1, 5)),
                GET_ODD_COLLATZ.get_odd_collatz(10));
    }

    @Test
    void returnsEmptyListForZero() {
        assertEquals(new ArrayList<>(), GET_ODD_COLLATZ.get_odd_collatz(0));
    }

    @Test
    void negativeInputReturnsEmptyListBecauseSequenceLoopDoesNotRun() {
        assertEquals(new ArrayList<>(), GET_ODD_COLLATZ.get_odd_collatz(-5));
    }
}