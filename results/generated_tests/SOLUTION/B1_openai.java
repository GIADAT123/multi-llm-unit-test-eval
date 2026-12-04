package humaneval;

import humaneval.correct.SOLUTION;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class SOLUTIONTest {

    private ArrayList<Integer> list(Integer... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    @Test
    void sumsOddElementsAtEvenPositions() {
        assertEquals(12, SOLUTION.solution(list(5, 8, 7, 1)));
        assertEquals(9, SOLUTION.solution(list(3, 3, 3, 3, 3)));
        assertEquals(0, SOLUTION.solution(list(30, 13, 24, 321)));
    }

    @Test
    void handlesSingleElementLists() {
        assertEquals(5, SOLUTION.solution(list(5)));
        assertEquals(0, SOLUTION.solution(list(4)));
    }

    @Test
    void ignoresOddElementsAtOddPositions() {
        assertEquals(0, SOLUTION.solution(list(2, 7, 4, 9)));
    }

    @Test
    void handlesZerosAndEvenNumbers() {
        assertEquals(0, SOLUTION.solution(list(0, 2, 4, 6)));
        assertEquals(10, SOLUTION.solution(list(1, 2, 9, 4)));
    }

    @Test
    void handlesNegativeNumbersUsingOddParity() {
        assertEquals(-4, SOLUTION.solution(list(-3, 5, -1, 7)));
        assertEquals(0, SOLUTION.solution(list(-2, -3, 4, -5)));
    }

    @Test
    void handlesEmptyList() {
        assertEquals(0, SOLUTION.solution(new ArrayList<>()));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> SOLUTION.solution(null));
    }
}