package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import humaneval.correct.MAX_FILL;

public class MAX_FILLTest {

    @Test
    public void testMaxFillExample1() {
        int[][] grid = {{0,0,1,0}, {0,1,0,0}, {1,1,1,1}};
        int bucketCapacity = 1;
        int expected = 6;
        int actual = MAX_FILL.max_fill(grid, bucketCapacity);
        assertEquals(expected, actual);
    }

    @Test
    public void testMaxFillExample2() {
        int[][] grid = {{0,0,1,1}, {0,0,0,0}, {1,1,1,1}, {0,1,1,1}};
        int bucketCapacity = 2;
        int expected = 5;
        int actual = MAX_FILL.max_fill(grid, bucketCapacity);
        assertEquals(expected, actual);
    }

    @Test
    public void testMaxFillExample3() {
        int[][] grid = {{0,0,0}, {0,0,0}};
        int bucketCapacity = 5;
        int expected = 0;
        int actual = MAX_FILL.max_fill(grid, bucketCapacity);
        assertEquals(expected, actual);
    }

    @Test
    public void testMaxFillBoundaryValues() {
        int[][] grid = {{1,1,1,1}, {1,1,1,1}};
        int bucketCapacity = 1;
        int expected = 8;
        int actual = MAX_FILL.max_fill(grid, bucketCapacity);
        assertEquals(expected, actual);
    }

    @Test
    public void testMaxFillEdgeCases() {
        int[][] grid = {{0,0,0,0}, {0,0,0,0}};
        int bucketCapacity = 1;
        int expected = 0;
        int actual = MAX_FILL.max_fill(grid, bucketCapacity);
        assertEquals(expected, actual);
    }

    @Test
    public void testMaxFillEmptyInput() {
        int[][] grid = {};
        int bucketCapacity = 1;
        int expected = 0;
        int actual = MAX_FILL.max_fill(grid, bucketCapacity);
        assertEquals(expected, actual);
    }

    @Test
    public void testMaxFillNullInput() {
        int[][] grid = null;
        int bucketCapacity = 1;
        assertThrows(NullPointerException.class, () -> {
            MAX_FILL.max_fill(grid, bucketCapacity);
        });
    }

    @Test
    public void testMaxFillLargerCapacity() {
        int[][] grid = {{1,1,1,1}, {1,1,1,1}};
        int bucketCapacity = 5;
        int expected = 2; // (4 / 5) + (4 / 5) = 1 + 1 = 2
        int actual = MAX_FILL.max_fill(grid, bucketCapacity);
        assertEquals(expected, actual);
    }
}