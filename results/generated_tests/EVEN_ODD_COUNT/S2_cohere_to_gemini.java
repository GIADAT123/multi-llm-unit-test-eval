package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;
import humaneval.correct.EVEN_ODD_COUNT;

public class EVEN_ODD_COUNTTest {

    @Test
    public void testEvenOddCount() {
        assertArrayEquals(new int[] {1, 1}, EVEN_ODD_COUNT.even_odd_count(-12));
        assertArrayEquals(new int[] {1, 2}, EVEN_ODD_COUNT.even_odd_count(123));
        assertArrayEquals(new int[] {1, 0}, EVEN_ODD_COUNT.even_odd_count(0));
        assertArrayEquals(new int[] {2, 0}, EVEN_ODD_COUNT.even_odd_count(22));
        assertArrayEquals(new int[] {0, 1}, EVEN_ODD_COUNT.even_odd_count(1));
        assertArrayEquals(new int[] {1, 0}, EVEN_ODD_COUNT.even_odd_count(2));
        assertArrayEquals(new int[] {0, 2}, EVEN_ODD_COUNT.even_odd_count(11));
        assertArrayEquals(new int[] {1, 1}, EVEN_ODD_COUNT.even_odd_count(12));
        assertArrayEquals(new int[] {4, 4}, EVEN_ODD_COUNT.even_odd_count(-24681357));
    }
}