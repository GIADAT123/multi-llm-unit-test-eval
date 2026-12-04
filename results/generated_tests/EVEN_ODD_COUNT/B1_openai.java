package humaneval;

import humaneval.correct.EVEN_ODD_COUNT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EVEN_ODD_COUNTTest {

    @Test
    void countsDigitsInPositiveNumbers() {
        assertArrayEquals(new int[]{1, 2}, EVEN_ODD_COUNT.even_odd_count(123));
        assertArrayEquals(new int[]{2, 2}, EVEN_ODD_COUNT.even_odd_count(2468));
        assertArrayEquals(new int[]{0, 3}, EVEN_ODD_COUNT.even_odd_count(135));
    }

    @Test
    void countsDigitsInNegativeNumbers() {
        assertArrayEquals(new int[]{1, 1}, EVEN_ODD_COUNT.even_odd_count(-12));
        assertArrayEquals(new int[]{2, 2}, EVEN_ODD_COUNT.even_odd_count(-2468));
        assertArrayEquals(new int[]{0, 3}, EVEN_ODD_COUNT.even_odd_count(-135));
    }

    @Test
    void handlesZeroAndSingleDigitValues() {
        assertArrayEquals(new int[]{1, 0}, EVEN_ODD_COUNT.even_odd_count(0));
        assertArrayEquals(new int[]{1, 0}, EVEN_ODD_COUNT.even_odd_count(8));
        assertArrayEquals(new int[]{0, 1}, EVEN_ODD_COUNT.even_odd_count(7));
        assertArrayEquals(new int[]{0, 1}, EVEN_ODD_COUNT.even_odd_count(-9));
    }

    @Test
    void handlesIntegerBoundaries() {
        assertArrayEquals(new int[]{1, 9}, EVEN_ODD_COUNT.even_odd_count(Integer.MAX_VALUE));
        assertArrayEquals(new int[]{2, 8}, EVEN_ODD_COUNT.even_odd_count(Integer.MIN_VALUE));
    }
}