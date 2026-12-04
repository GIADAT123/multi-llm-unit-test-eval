package humaneval;

import humaneval.correct.CHOOSE_NUM;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CHOOSE_NUMTest {

    @Test
    void returnsLargestEvenNumberInRange() {
        assertEquals(14, CHOOSE_NUM.choose_num(12, 15));
        assertEquals(8, CHOOSE_NUM.choose_num(3, 8));
        assertEquals(6, CHOOSE_NUM.choose_num(4, 7));
        assertEquals(2, CHOOSE_NUM.choose_num(1, 3));
    }

    @Test
    void handlesEqualBounds() {
        assertEquals(4, CHOOSE_NUM.choose_num(4, 4));
        assertEquals(-1, CHOOSE_NUM.choose_num(5, 5));
    }

    @Test
    void returnsMinusOneWhenRangeIsReversed() {
        assertEquals(-1, CHOOSE_NUM.choose_num(13, 12));
        assertEquals(-1, CHOOSE_NUM.choose_num(8, 2));
    }

    @Test
    void handlesBoundaryValues() {
        assertEquals(2, CHOOSE_NUM.choose_num(1, 2));
        assertEquals(-1, CHOOSE_NUM.choose_num(1, 1));
    }

    @Test
    void handlesNegativeBounds() {
        assertEquals(-4, CHOOSE_NUM.choose_num(-5, -3));
        assertEquals(-2, CHOOSE_NUM.choose_num(-5, -2));
        assertEquals(-1, CHOOSE_NUM.choose_num(-2, -3));
        assertEquals(-1, CHOOSE_NUM.choose_num(-3, -3));
    }

    @Test
    void handlesRangesCrossingZero() {
        assertEquals(0, CHOOSE_NUM.choose_num(-3, 1));
        assertEquals(0, CHOOSE_NUM.choose_num(-3, 0));
    }

    @Test
    void handlesZeroBounds() {
        assertEquals(0, CHOOSE_NUM.choose_num(0, 0));
        assertEquals(-1, CHOOSE_NUM.choose_num(1, 0));
    }
}