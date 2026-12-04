package humaneval;

import humaneval.correct.MIN_PATH;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MIN_PATHTest {

    @Test
    public void testExample1() {
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int k = 3;
        int[] expected = {1, 2, 1};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testExample2() {
        int[][] grid = {
            {5, 9, 3},
            {4, 1, 6},
            {7, 8, 2}
        };
        int k = 1;
        int[] expected = {1};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testMinimumGridSizeN2_K2() {
        int[][] grid = {
            {4, 2},
            {3, 1}
        };
        int k = 2;
        int[] expected = {1, 2};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testLargerKValue() {
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int k = 6;
        int[] expected = {1, 2, 1, 2, 1, 2};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOneWhenSurroundedByLargeValues() {
        int[][] grid = {
            {9, 8, 7},
            {6, 1, 5},
            {4, 3, 2}
        };
        int k = 3;
        int[] expected = {1, 3, 1};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOneAtTopLeftCorner() {
        // Tests grid where 1 is at (0, 0) to verify neighbor bounds and addition mutation (val = n * n + 1)
        int[][] grid = {
            {1, 4},
            {2, 3}
        };
        int k = 2;
        // 1 is at (0, 0). Neighbors are (0, 1) -> 4 and (1, 0) -> 2. Minimum is 2.
        int[] expected = {1, 2};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOneAtBottomRightCorner() {
        // Tests grid where 1 is at (n-1, n-1)
        int[][] grid = {
            {3, 2},
            {4, 1}
        };
        int k = 3;
        // 1 is at (1, 1). Neighbors are (0, 1) -> 2 and (1, 0) -> 4. Minimum is 2.
        int[] expected = {1, 2, 1};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }
}