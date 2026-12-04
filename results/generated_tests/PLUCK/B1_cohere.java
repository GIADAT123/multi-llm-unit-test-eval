package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.PLUCK;

public class PLUCKTest {

    @Test
    public void testPluckWithEvenValues() {
        int[] input = {4, 2, 3};
        int[] expected = {2, 1};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testPluckWithMultipleZeros() {
        int[] input = {5, 0, 3, 0, 4, 2};
        int[] expected = {0, 1};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testPluckWithNoEvenValues() {
        int[] input = {1, 3, 5};
        int[] expected = {};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testPluckWithEmptyArray() {
        int[] input = {};
        int[] expected = {};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testPluckWithNegativeNumbers() {
        int[] input = {-2, -4, -6};
        int[] expected = {-6, 2};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testPluckWithBoundaryValues() {
        int[] input = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] expected = {2, 1};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testPluckWithLargeArray() {
        int[] input = new int[10000];
        for (int i = 0; i < input.length; i++) {
            input[i] = i % 2 == 0 ? i : i + 1;
        }
        int[] expected = {0, 0};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testPluckWithSingleElementArray() {
        int[] input = {2};
        int[] expected = {2, 0};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testPluckWithNullArray() {
        int[] input = null;
        int[] expected = {};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testPluckWithAllEvenValues() {
        int[] input = {2, 4, 6};
        int[] expected = {2, 0};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testPluckWithAllOddValues() {
        int[] input = {1, 3, 5};
        int[] expected = {};
        int[] actual = PLUCK.pluck(input);
        assertArrayEquals(expected, actual);
    }
}