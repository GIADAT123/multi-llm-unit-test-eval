package humaneval;

import humaneval.correct.MAX_FILL;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MAX_FILLTest {

    @Test
    void exampleCases() {
        assertEquals(6, MAX_FILL.max_fill(
                new int[][]{{0, 0, 1, 0}, {0, 1, 0, 0}, {1, 1, 1, 1}}, 1));
        assertEquals(5, MAX_FILL.max_fill(
                new int[][]{{0, 0, 1, 1}, {0, 0, 0, 0}, {1, 1, 1, 1}, {0, 1, 1, 1}}, 2));
        assertEquals(0, MAX_FILL.max_fill(
                new int[][]{{0, 0, 0}, {0, 0, 0}}, 5));
    }

    @Test
    void capacityOneRequiresOneLoweringPerUnit() {
        assertEquals(4, MAX_FILL.max_fill(new int[][]{{1, 1, 1, 1}}, 1));
    }

    @Test
    void exactCapacityAndPartialFinalBucket() {
        assertEquals(2, MAX_FILL.max_fill(new int[][]{{1, 1, 1, 1}}, 2));
        assertEquals(2, MAX_FILL.max_fill(new int[][]{{1, 1, 1}}, 2));
    }

    @Test
    void countsAreCalculatedIndependentlyForEachRow() {
        assertEquals(4, MAX_FILL.max_fill(
                new int[][]{{1, 1, 1}, {1}, {0, 0, 0}}, 2));
    }

    @Test
    void minimumValidGridAndMaximumCapacity() {
        assertEquals(1, MAX_FILL.max_fill(new int[][]{{1}}, 10));
    }

    @Test
    void maximumGridDimensions() {
        int[][] grid = new int[100][100];
        for (int[] row : grid) {
            for (int j = 0; j < row.length; j++) {
                row[j] = 1;
            }
        }
        assertEquals(1000, MAX_FILL.max_fill(grid, 10));
    }

    @Test
    void emptyGridReturnsZero() {
        assertEquals(0, MAX_FILL.max_fill(new int[0][], 1));
    }

    @Test
    void nullGridIsNotSpecified() {
        // Null input is outside the stated constraints; the implementation throws.
        assertThrows(NullPointerException.class, () -> MAX_FILL.max_fill(null, 1));
    }

    @Test
    void negativeGridValuesAreOutsideTheSpecification() {
        // Grid entries are specified to be only 0 or 1; no result is asserted for other values.
        assertEquals(0, MAX_FILL.max_fill(new int[][]{{0, 0}}, 1));
    }
}