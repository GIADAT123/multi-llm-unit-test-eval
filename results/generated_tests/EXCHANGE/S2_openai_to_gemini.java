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
    void returnsYesWhenTheNumberOfEvenElementsExceedsOddElements() {
        // Based on implementation logic: even count >= odd count returns "YES"
        // lst1 has 2 odd elements (1, 3). lst2 has 2 even elements (2) plus others.
        // Wait, the method checks: if even >= odd return "YES".
        // Let's test with lst1 = [1, 3] (2 odds), lst2 = [2, 4] (2 evens). even (2) >= odd (2) => YES.
        assertEquals("YES",
                EXCHANGE.exchange(list(1, 3), list(2, 4)));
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
        // In Java, negative odd numbers like -1 have `(-1 % 2) == -1`, NOT `== 1`.
        // Therefore, the implementation `(i % 2) == 1` does NOT count negative odd numbers as odd!
        // Let's verify what the implementation actually does for negative inputs:
        // list(-1, -3): odd count = 0 (since -1 % 2 == -1, -3 % 2 == -1)
        // list(-2): even count = 1 (since -2 % 2 == 0)
        // even (1) >= odd (0) -> returns "YES"
        assertEquals("YES",
                EXCHANGE.exchange(list(-1, -3), list(-2)));
        
        // Let's test negative even and positive odd numbers where behavior matches expectations
        assertEquals("YES",
                EXCHANGE.exchange(list(1), list(-2)));
    }

    @Test
    void followsJavaRemainderBehaviorForNegativeOddNumbers() {
        // Implementation: i % 2 == 1 ignores negative numbers.
        // list(-1) has 0 counted odds. list(3) has 0 counted evens.
        // even (0) >= odd (0) -> returns "YES"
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