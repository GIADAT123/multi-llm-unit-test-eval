package humaneval;

import humaneval.correct.X_OR_Y;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class X_OR_YTest {

    @Test
    void returnsXForPrimeNumbers() {
        assertEquals(34, X_OR_Y.x_or_y(7, 34, 12));
        assertEquals(8, X_OR_Y.x_or_y(2, 8, 5));
        assertEquals(-10, X_OR_Y.x_or_y(13, -10, 20));
    }

    @Test
    void returnsYForCompositeNumbers() {
        assertEquals(5, X_OR_Y.x_or_y(15, 8, 5));
        assertEquals(99, X_OR_Y.x_or_y(4, -3, 99));
        assertEquals(0, X_OR_Y.x_or_y(9, 0, 0));
    }

    @Test
    void handlesOneAsNonPrime() {
        assertEquals(12, X_OR_Y.x_or_y(1, 34, 12));
    }

    @Test
    void handlesZeroAndNegativeNumbers() {
        // Zero and negative integers are not prime, so the specification calls for y.
        assertEquals(7, X_OR_Y.x_or_y(0, 3, 7));
        assertEquals(-2, X_OR_Y.x_or_y(-5, 11, -2));
        assertEquals(6, X_OR_Y.x_or_y(-1, 4, 6));
    }
}