package humaneval;

import humaneval.correct.EAT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EATTest {

    @Test
    public void testExample1() {
        int[] result = EAT.eat(5, 6, 10);
        assertArrayEquals(new int[] {11, 4}, result);
    }

    @Test
    public void testExample2() {
        int[] result = EAT.eat(4, 8, 9);
        assertArrayEquals(new int[] {12, 1}, result);
    }

    @Test
    public void testExample3() {
        int[] result = EAT.eat(1, 10, 10);
        assertArrayEquals(new int[] {11, 0}, result);
    }

    @Test
    public void testExample4() {
        int[] result = EAT.eat(2, 11, 5);
        assertArrayEquals(new int[] {7, 0}, result);
    }

    @Test
    public void testNotEnoughRemainingCarrots() {
        // Need is greater than remaining stock
        int[] result = EAT.eat(10, 15, 5);
        assertArrayEquals(new int[] {15, 0}, result);
    }

    @Test
    public void testExactRemainingCarrots() {
        // Need equals remaining stock
        int[] result = EAT.eat(0, 5, 5);
        assertArrayEquals(new int[] {5, 0}, result);
    }

    @Test
    public void testZeroNeed() {
        // Need is zero
        int[] result = EAT.eat(3, 0, 10);
        assertArrayEquals(new int[] {3, 10}, result);
    }

    @Test
    public void testZeroRemaining() {
        // Remaining is zero and need is positive
        int[] result = EAT.eat(5, 3, 0);
        assertArrayEquals(new int[] {5, 0}, result);
    }
}