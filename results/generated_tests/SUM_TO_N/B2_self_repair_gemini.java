package humaneval;

import humaneval.correct.SUM_TO_N;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SUM_TO_NTest {

    @Test
    public void testSumToNWithExample30() {
        assertEquals(465, SUM_TO_N.sum_to_n(30));
    }

    @Test
    public void testSumToNWithExample100() {
        assertEquals(5050, SUM_TO_N.sum_to_n(100));
    }

    @Test
    public void testSumToNWithExample5() {
        assertEquals(15, SUM_TO_N.sum_to_n(5));
    }

    @Test
    public void testSumToNWithExample10() {
        assertEquals(55, SUM_TO_N.sum_to_n(10));
    }

    @Test
    public void testSumToNWithExample1() {
        assertEquals(1, SUM_TO_N.sum_to_n(1));
    }

    @Test
    public void testSumToNWithZero() {
        assertEquals(0, SUM_TO_N.sum_to_n(0));
    }

    @Test
    public void testSumToNWithNegativeNumber() {
        // Based on the formula (n + 1) * n / 2, for n = -1: (-1 + 1) * -1 / 2 = 0
        assertEquals(0, SUM_TO_N.sum_to_n(-1));
        // For n = -2: (-2 + 1) * -2 / 2 = (-1) * (-2) / 2 = 1
        assertEquals(1, SUM_TO_N.sum_to_n(-2));
    }
}