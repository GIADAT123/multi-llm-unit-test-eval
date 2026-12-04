package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import humaneval.correct.MIN_PATH;
import org.junit.jupiter.api.Test;

public class MIN_PATHTest {

    @Test
    public void testMinPathNormalCase() {
        int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int k = 3;
        int[] expected = {1, 2, 1};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testMinPathBoundaryValues() {
        int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int k = 2;
        int[] expected = {1, 9};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testMinPathEdgeCase() {
        int[][] grid = {{5, 9, 3}, {4, 1, 6}, {7, 8, 2}};
        int k = 1;
        int[] expected = {1};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testMinPathEmptyGrid() {
        int[][] grid = {};
        int k = 3;
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> MIN_PATH.min_path(grid, k));
    }

    @Test
    public void testMinPathNullGrid() {
        int[][] grid = null;
        int k = 3;
        assertThrows(NullPointerException.class, () -> MIN_PATH.min_path(grid, k));
    }

    @Test
    public void testMinPathNegativeK() {
        int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int k = -1;
        assertThrows(IllegalArgumentException.class, () -> MIN_PATH.min_path(grid, k));
    }
}