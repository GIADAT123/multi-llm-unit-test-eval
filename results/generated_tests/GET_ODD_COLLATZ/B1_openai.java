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
        assertEquals(new ArrayList<>(Arrays.asList(1, 5)),
                GET_ODD_COLLATZ.get_odd_collatz(6));
    }

    @Test
    void returnsSortedOddTermsForSeven() {
        assertEquals(new ArrayList<>(Arrays.asList(1, 5, 7, 11, 17)),
                GET_ODD_COLLATZ.get_odd_collatz(7));
    }

    @Test
    void evenPowerOfTwoHasOnlyOneAsOddTerm() {
        assertEquals(new ArrayList<>(Collections.singletonList(1)),
                GET_ODD_COLLATZ.get_odd_collatz(8));
    }

    @Test
    void returnsSortedOddTermsForNine() {
        assertEquals(new ArrayList<>(Arrays.asList(1, 5, 7, 11, 17)),
                GET_ODD_COLLATZ.get_odd_collatz(9));
    }

    @Test
    void returnsSortedOddTermsForTen() {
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