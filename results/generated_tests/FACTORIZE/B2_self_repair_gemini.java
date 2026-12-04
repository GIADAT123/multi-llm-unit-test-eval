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
        List<Integer> expected = List.of(5, 5);
        List<Integer> actual = FACTORIZE.factorize(25);
        assertEquals(expected, actual);
    }

    @Test
    public void testComplexCompositeNumber() {
        List<Integer> expected = List.of(2, 2, 5, 5);
        List<Integer> actual = FACTORIZE.factorize(100);
        assertEquals(expected, actual);
    }

    @Test
    public void testNumberOne() {
        List<Integer> expected = List.of();
        List<Integer> actual = FACTORIZE.factorize(1);
        assertEquals(expected, actual);
    }

    @Test
    public void testSquareOfPrime() {
        // Specifically targets the square root boundary condition (e.g., n = 4, sqrt(4) = 2, i <= 2 + 1 = 3)
        // Testing numbers where the square root boundary is critical, such as 4 or 9,
        // to kill the ConditionalsBoundaryMutator on `i <= (int)(Math.sqrt(n) + 1)`.
        List<Integer> expected = List.of(3, 3);
        List<Integer> actual = FACTORIZE.factorize(9);
        assertEquals(expected, actual);
    }
}