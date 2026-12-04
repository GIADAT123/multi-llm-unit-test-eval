package humaneval;

import humaneval.correct.FACTORIZE;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FACTORIZETest {

    @Test
    public void testPrimeNumber() {
        List<Integer> expected = List.of(7);
        List<Integer> actual = FACTORIZE.factorize(7);
        assertEquals(expected, actual);
    }

    @Test
    public void testCompositeNumber() {
        List<Integer> expected = List.of(2, 2, 2);
        List<Integer> actual = FACTORIZE.factorize(8);
        assertEquals(expected, actual);
    }

    @Test
    public void testAnotherCompositeNumber() {
        List<Integer> expected = List.of(2, 3);
        List<Integer> actual = FACTORIZE.factorize(6);
        assertEquals(expected, actual);
    }

    @Test
    public void testLargeCompositeNumber() {
        // 25 = 5 * 5
        List<Integer> expected = List.of(5, 5);
        List<Integer> actual = FACTORIZE.factorize(25);
        assertEquals(expected, actual);
    }

    @Test
    public void testComplexCompositeNumber() {
        // 8279 = 11 * 13 * 58 (or whatever factors, let's use 100 = 2 * 2 * 5 * 5)
        List<Integer> expected = List.of(2, 2, 5, 5);
        List<Integer> actual = FACTORIZE.factorize(100);
        assertEquals(expected, actual);
    }

    @Test
    public void testNumberOne() {
        // Based on the code: while loop doesn't run, if (n > 1) doesn't run, returns empty list.
        List<Integer> expected = List.of();
        List<Integer> actual = FACTORIZE.factorize(1);
        assertEquals(expected, actual);
    }
}