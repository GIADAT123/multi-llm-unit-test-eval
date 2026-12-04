package humaneval;

import humaneval.correct.FIBFIB;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FIBFIBTest {

    @Test
    void returnsDefinedBaseCases() {
        assertEquals(0, FIBFIB.fibfib(0));
        assertEquals(0, FIBFIB.fibfib(1));
        assertEquals(1, FIBFIB.fibfib(2));
    }

    @Test
    void returnsExpectedSequenceValues() {
        assertEquals(1, FIBFIB.fibfib(3));
        assertEquals(2, FIBFIB.fibfib(4));
        assertEquals(4, FIBFIB.fibfib(5));
        assertEquals(7, FIBFIB.fibfib(6));
        assertEquals(13, FIBFIB.fibfib(7));
        assertEquals(24, FIBFIB.fibfib(8));
        assertEquals(44, FIBFIB.fibfib(9));
        assertEquals(81, FIBFIB.fibfib(10));
    }

    @Test
    void recurrenceHoldsForAdditionalValues() {
        for (int n = 3; n <= 10; n++) {
            assertEquals(
                    FIBFIB.fibfib(n - 1) + FIBFIB.fibfib(n - 2) + FIBFIB.fibfib(n - 3),
                    FIBFIB.fibfib(n),
                    "Recurrence should hold for n=" + n
            );
        }
    }
}