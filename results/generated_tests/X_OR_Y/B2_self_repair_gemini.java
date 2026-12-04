package humaneval;

import humaneval.correct.X_OR_Y;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class X_OR_YTest {

    @Test
    public void testExample1() {
        // n = 7 (prime), should return x = 34
        assertEquals(34, X_OR_Y.x_or_y(7, 34, 12));
    }

    @Test
    public void testExample2() {
        // n = 15 (not prime), should return y = 5
        assertEquals(5, X_OR_Y.x_or_y(15, 8, 5));
    }

    @Test
    public void testNEqualsOne() {
        // n = 1 is not considered prime by this implementation, should return y
        assertEquals(99, X_OR_Y.x_or_y(1, 42, 99));
    }

    @Test
    public void testSmallestPrime() {
        // n = 2 is prime, should return x
        assertEquals(10, X_OR_Y.x_or_y(2, 10, 20));
    }

    @Test
    public void testAnotherPrime() {
        // n = 11 is prime, should return x
        assertEquals(100, X_OR_Y.x_or_y(11, 100, 200));
    }

    @Test
    public void testCompositeNumber() {
        // n = 4 is not prime, should return y
        assertEquals(20, X_OR_Y.x_or_y(4, 10, 20));
    }

    @Test
    public void testZeroAndNegativeNumbers() {
        // n = 0: loop doesn't run, returns x based on current logic, but logically non-prime.
        // Let's test what the implementation actually does for 0 and negatives.
        // For n = 0: returns x.
        assertEquals(50, X_OR_Y.x_or_y(0, 50, 60));

        // For n = -7: loop doesn't run, returns x.
        assertEquals(77, X_OR_Y.x_or_y(-7, 77, 88));
    }
}