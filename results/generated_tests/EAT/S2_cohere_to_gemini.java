package humaneval;

import humaneval.correct.EAT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EATTest {

    @Test
    public void testEatNormalCase() {
        int[] result = EAT.eat(5, 6, 10);
        assertArrayEquals(new int[] {11, 4}, result);
    }

    @Test
    public void testEatNeedMoreThanRemaining() {
        int[] result = EAT.eat(4, 8, 9);
        assertArrayEquals(new int[] {12, 1}, result);
    }

    @Test
    public void testEatAllRemaining() {
        int[] result = EAT.eat(1, 10, 10);
        assertArrayEquals(new int[] {11, 0}, result);
    }

    @Test
    public void testEatBoundaryValues() {
        int[] result = EAT.eat(0, 0, 0);
        assertArrayEquals(new int[] {0, 0}, result);

        result = EAT.eat(1000, 1000, 1000);
        assertArrayEquals(new int[] {2000, 0}, result);
    }

    @Test
    public void testEatEdgeCases() {
        int[] result = EAT.eat(2, 11, 5);
        assertArrayEquals(new int[] {7, 0}, result);

        result = EAT.eat(500, 500, 500);
        assertArrayEquals(new int[] {1000, 0}, result);
    }

    @Test
    public void testEatNegativeNumbers() {
        int[] result = EAT.eat(-1, 1, 1);
        assertArrayEquals(new int[] {0, 0}, result);

        result = EAT.eat(1, -1, 1);
        assertArrayEquals(new int[] {2, 0}, result);
    }
}