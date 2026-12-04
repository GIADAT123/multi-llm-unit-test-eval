package humaneval;

import humaneval.correct.FACTORIZE;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FACTORIZETest {

    @Test
    void factorizesPrimeNumbers() {
        assertEquals(List.of(2), FACTORIZE.factorize(2));
        assertEquals(List.of(3), FACTORIZE.factorize(3));
        assertEquals(List.of(13), FACTORIZE.factorize(13));
    }

    @Test
    void factorizesCompositeNumbersIntoPrimeFactors() {
        assertEquals(List.of(2, 2), FACTORIZE.factorize(4));
        assertEquals(List.of(2, 3), FACTORIZE.factorize(6));
        assertEquals(List.of(2, 2, 2), FACTORIZE.factorize(8));
        assertEquals(List.of(2, 2, 3, 3), FACTORIZE.factorize(36));
        assertEquals(List.of(2, 2, 2, 3, 3, 5), FACTORIZE.factorize(360));
    }

    @Test
    void factorizesPowersOfSinglePrimes() {
        assertEquals(List.of(2, 2, 2, 2, 2), FACTORIZE.factorize(32));
        assertEquals(List.of(3, 3, 3, 3), FACTORIZE.factorize(81));
        assertEquals(List.of(5, 5, 5), FACTORIZE.factorize(125));
    }

    @Test
    void handlesOneAndZero() {
        assertEquals(List.of(), FACTORIZE.factorize(1));
        assertEquals(List.of(), FACTORIZE.factorize(0));
    }

    @Test
    void handlesNegativeNumbersAsImplemented() {
        assertEquals(List.of(), FACTORIZE.factorize(-1));
        assertEquals(List.of(), FACTORIZE.factorize(-12));
    }

    @Test
    void handlesLargerValues() {
        assertEquals(List.of(2, 2, 2, 2, 2, 2, 2, 2, 2, 2),
                FACTORIZE.factorize(1024));
        assertEquals(List.of(2, 3, 5, 7, 11, 13),
                FACTORIZE.factorize(30030));
    }

    @Test
    void returnsAListForEachCall() {
        List<Integer> first = FACTORIZE.factorize(12);
        List<Integer> second = FACTORIZE.factorize(12);

        assertEquals(List.of(2, 2, 3), first);
        assertEquals(List.of(2, 2, 3), second);
        assertNotSame(first, second);
    }
}