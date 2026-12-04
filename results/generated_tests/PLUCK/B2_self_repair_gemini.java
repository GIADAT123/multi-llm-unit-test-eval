package humaneval;

import humaneval.correct.PLUCK;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PLUCKTest {

    @Test
    public void testExample1() {
        int[] input = {4, 2, 3};
        int[] expected = {2, 1};
        assertArrayEquals(expected, PLUCK.pluck(input));
    }

    @Test
    public void testExample2() {
        int[] input = {1, 2, 3};
        int[] expected = {2, 1};
        assertArrayEquals(expected, PLUCK.pluck(input));
    }

    @Test
    public void testExample3EmptyArray() {
        int[] input = {};
        int[] expected = {};
        assertArrayEquals(expected, PLUCK.pluck(input));
    }

    @Test
    public void testExample4DuplicateSmallestEvens() {
        int[] input = {5, 0, 3, 0, 4, 2};
        int[] expected = {0, 1};
        assertArrayEquals(expected, PLUCK.pluck(input));
    }

    @Test
    public void testNoEvenValues() {
        int[] input = {1, 3, 5, 7, 9};
        int[] expected = {};
        assertArrayEquals(expected, PLUCK.pluck(input));
    }

    @Test
    public void testSingleEvenElement() {
        int[] input = {8};
        int[] expected = {8, 0};
        assertArrayEquals(expected, PLUCK.pluck(input));
    }

    @Test
    public void testSingleOddElement() {
        int[] input = {7};
        int[] expected = {};
        assertArrayEquals(expected, PLUCK.pluck(input));
    }

    @Test
    public void testAllEvenValues() {
        int[] input = {10, 4, 6, 2, 8};
        int[] expected = {2, 3};
        assertArrayEquals(expected, PLUCK.pluck(input));
    }

    @Test
    public void testZeroAsEvenValue() {
        int[] input = {4, 0, 2};
        int[] expected = {0, 1};
        assertArrayEquals(expected, PLUCK.pluck(input));
    }
}