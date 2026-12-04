package humaneval;

import humaneval.correct.MIN_PATH;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MIN_PATHTest {

    @Test
    void findsLexicographicallyMinimumPathForExampleGrid() {
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        assertArrayEquals(new int[]{1, 2, 1}, MIN_PATH.min_path(grid, 3));
    }

    @Test
    void pathOfLengthOneContainsOne() {
        int[][] grid = {
                {5, 9, 3},
                {4, 1, 6},
                {7, 8, 2}
        };

        assertArrayEquals(new int[]{1}, MIN_PATH.min_path(grid, 1));
    }

    @Test
    void usesSmallestNeighborOfOne() {
        int[][] grid = {
                {1, 8, 9},
                {7, 2, 3},
                {6, 5, 4}
        };

        assertArrayEquals(new int[]{1, 7, 1, 7, 1}, MIN_PATH.min_path(grid, 5));
    }

    @Test
    void handlesOneInACorner() {
        int[][] grid = {
                {1, 2},
                {4, 3}
        };

        assertArrayEquals(new int[]{1, 2, 1, 2}, MIN_PATH.min_path(grid, 4));
    }

    @Test
    void handlesOneOnAnEdge() {
        int[][] grid = {
                {4, 1, 3},
                {8, 2, 5},
                {9, 6, 7}
        };

        assertArrayEquals(new int[]{1, 2, 1}, MIN_PATH.min_path(grid, 3));
    }

    @Test
    void handlesOneInTheCenter() {
        int[][] grid = {
                {9, 8, 7},
                {6, 1, 2},
                {5, 4, 3}
        };

        assertArrayEquals(new int[]{1, 2, 1, 2}, MIN_PATH.min_path(grid, 4));
    }

    @Test
    void handlesSmallestNeighborAtGridBoundary() {
        int[][] grid = {
                {4, 3},
                {1, 2}
        };

        assertArrayEquals(new int[]{1, 2, 1}, MIN_PATH.min_path(grid, 3));
    }

    @Test
    void returnsEmptyArrayForZeroLengthPath() {
        int[][] grid = {
                {1, 2},
                {3, 4}
        };

        assertArrayEquals(new int[0], MIN_PATH.min_path(grid, 0));
    }

    @Test
    void negativePathLengthProducesEmptyArray() {
        int[][] grid = {
                {1, 2},
                {3, 4}
        };

        assertArrayEquals(new int[0], MIN_PATH.min_path(grid, -1));
    }

    @Test
    void nullGridIsOutsideTheSpecification() {
        assertThrows(NullPointerException.class, () -> MIN_PATH.min_path(null, 1));
    }

    @Test
    void emptyGridIsOutsideTheSpecification() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> MIN_PATH.min_path(new int[0][0], 1));
    }

    @Test
    void negativeGridValuesAreOutsideTheSpecification() {
        int[][] grid = {
                {1, -2},
                {3, 4}
        };

        assertArrayEquals(new int[]{1, -2, 1}, MIN_PATH.min_path(grid, 3));
    }
}