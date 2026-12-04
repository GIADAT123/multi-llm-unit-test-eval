package humaneval;

import humaneval.correct.EXCHANGE;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class EXCHANGETest {

    private ArrayList<Integer> list(Integer... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    @Test
    void returnsYesWhenThereAreEnoughEvenElementsToExchange() {
        assertEquals("YES",
                EXCHANGE.exchange(list(1, 2, 3, 4), list(1, 2, 3, 4)));
    }

    @Test
    void returnsNoWhenThereAreNotEnoughEvenElementsToExchange() {
        assertEquals("NO",
                EXCHANGE.exchange(list(1, 2, 3, 4), list(1, 5, 3, 4)));
    }

    @Test
    void returnsYesWhenTheNumberOfEvenElementsExactlyMatchesOddElements() {
        assertEquals("YES",
                EXCHANGE.exchange(list(1, 3), list(2, 5)));
    }

    @Test
    void returnsYesWhenLst1ContainsNoOddElements() {
        assertEquals("YES",
                EXCHANGE.exchange(list(2, 4, 6), list(1)));
    }

    @Test
    void returnsNoWhenLst2ContainsNoEvenElementsAndLst1HasOddElements() {
        assertEquals("NO",
                EXCHANGE.exchange(list(1), list(3, 5)));
    }

    @Test
    void handlesSingleElementLists() {
        assertEquals("YES", EXCHANGE.exchange(list(1), list(2)));
        assertEquals("NO", EXCHANGE.exchange(list(1), list(3)));
        assertEquals("YES", EXCHANGE.exchange(list(2), list(3)));
    }

    @Test
    void handlesZeroAndNegativeNumbers() {
        assertEquals("YES",
                EXCHANGE.exchange(list(-1, -3), list(0, -2)));
        assertEquals("NO",
                EXCHANGE.exchange(list(-1, -3), list(-2)));
        assertEquals("YES",
                EXCHANGE.exchange(list(-2, 0), list(-1)));
    }

    @Test
    void followsJavaRemainderBehaviorForNegativeOddNumbers() {
        // The implementation counts odd values only when i % 2 == 1.
        assertEquals("YES",
                EXCHANGE.exchange(list(-1), list(3)));
    }

    @Test
    void emptyListsAreOutsideTheSpecifiedInputDomain() {
        // The specification says both input lists are non-empty; the method
        // nevertheless returns YES for empty lists.
        assertEquals("YES", EXCHANGE.exchange(list(), list()));
    }

    @Test
    void nullInputsAreOutsideTheSpecifiedInputDomain() {
        assertThrows(NullPointerException.class,
                () -> EXCHANGE.exchange(null, list(2)));
        assertThrows(NullPointerException.class,
                () -> EXCHANGE.exchange(list(1), null));
    }
}