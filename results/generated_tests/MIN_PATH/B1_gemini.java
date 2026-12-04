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
        // Number 1 is at (1, 1). Neighbors are (0, 1) which is 2, and (1, 0) which is 3.
        // Minimum neighbor is 2.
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
        // k=6: indices 0,1,2,3,4,5 -> even index gets 1, odd index gets min neighbor of 1 (which is 2)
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
        // 1 is at (1, 1). Neighbors are 8, 6, 5, 3. Minimum is 3.
        int[] expected = {1, 3, 1};
        int[] actual = MIN_PATH.min_path(grid, k);
        assertArrayEquals(expected, actual);
    }
}