package humaneval;

import humaneval.correct.SUM_TO_N;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SUM_TO_NTest {

    @Test
    void testSumToN() {
        assertEquals(465, SUM_TO_N.sum_to_n(30));
        assertEquals(5050, SUM_TO_N.sum_to_n(100));
        assertEquals(15, SUM_TO_N.sum_to_n(5));
        assertEquals(55, SUM_TO_N.sum_to_n(10));
        assertEquals(1, SUM_TO_N.sum_to_n(1));
    }

    @Test
    void testBoundaryValues() {
        assertEquals(0, SUM_TO_N.sum_to_n(0));
        assertEquals(1, SUM_TO_N.sum_to_n(1));
        assertEquals(10, SUM_TO_N.sum_to_n(5));
    }

    @Test
    void testNegativeNumbers() {
        assertThrows(IllegalArgumentException.class, () -> SUM_TO_N.sum_to_n(-1));
        assertThrows(IllegalArgumentException.class, () -> SUM_TO_N.sum_to_n(-5));
    }

    @Test
    void testEdgeCases() {
        assertEquals(1, SUM_TO_N.sum_to_n(2));
        assertEquals(6, SUM_TO_N.sum_to_n(3));
        assertEquals(10, SUM_TO_N.sum_to_n(4));
    }
}