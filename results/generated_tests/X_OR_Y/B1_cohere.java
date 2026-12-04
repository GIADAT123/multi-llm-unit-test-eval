package humaneval;

import humaneval.correct.X_OR_Y;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class X_OR_YTest {

    @Test
    void testX_OR_Y_Prime() {
        assertEquals(34, X_OR_Y.x_or_y(7, 34, 12));
    }

    @Test
    void testX_OR_Y_NotPrime() {
        assertEquals(5, X_OR_Y.x_or_y(15, 8, 5));
    }

    @Test
    void testX_OR_Y_BoundaryValue() {
        assertEquals(100, X_OR_Y.x_or_y(2, 100, 200));
    }

    @Test
    void testX_OR_Y_EdgeCase() {
        assertEquals(1, X_OR_Y.x_or_y(1, 10, 20));
    }

    @Test
    void testX_OR_Y_NegativeNumbers() {
        assertEquals(5, X_OR_Y.x_or_y(-5, 5, 10));
    }

    @Test
    void testX_OR_Y_NullInput() {
        assertThrows(NullPointerException.class, () -> X_OR_Y.x_or_y(null, 10, 20));
    }
}