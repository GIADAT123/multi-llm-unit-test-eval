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
    void testX_OR_Y_EdgeCaseOne() {
        // According to implementation, n == 1 returns y
        assertEquals(20, X_OR_Y.x_or_y(1, 10, 20));
    }

    @Test
    void testX_OR_Y_NegativeNumbers() {
        // Negative numbers are not prime, so should return y (10)
        assertEquals(10, X_OR_Y.x_or_y(-5, 5, 10));
    }

    @Test
    void testX_OR_Y_Zero() {
        // Zero is not prime, should return y
        assertEquals(99, X_OR_Y.x_or_y(0, 42, 99));
    }

    @Test
    void testX_OR_Y_LargerPrime() {
        // 13 is a prime number, should return x
        assertEquals(500, X_OR_Y.x_or_y(13, 500, 300));
    }

    @Test
    void testX_OR_Y_LargerComposite() {
        // 12 is not a prime number, should return y
        assertEquals(300, X_OR_Y.x_or_y(12, 500, 300));
    }
}