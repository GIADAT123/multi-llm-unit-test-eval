package humaneval;

import humaneval.correct.MAX_FILL;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MAX_FILLTest {

    @Test
    public void testExample1() {
        int[][] grid = {
            {0, 0, 1, 0}, 
            {0, 1, 0, 0}, 
            {1, 1, 1, 1}
        };
        int capacity = 1;
        assertEquals(6, MAX_FILL.max_fill(grid, capacity));
    }

    @Test
    public void testExample2() {
        int[][] grid = {
            {0, 0, 1, 1}, 
            {0, 0, 0, 0}, 
            {1, 1, 1, 1}, 
            {0, 1, 1, 1}
        };
        int capacity = 2;
        assertEquals(5, MAX_FILL.max_fill(grid, capacity));
    }

    @Test
    public void testExample3() {
        int[][] grid = {
            {0, 0, 0}, 
            {0, 0, 0}
        };
        int capacity = 5;
        assertEquals(0, MAX_FILL.max_fill(grid, capacity));
    }

    @Test
    public void testExactCapacityMatch() {
        int[][] grid = {
            {1, 1, 1, 1},
            {1, 1, 0, 0}
        };
        int capacity = 2;
        // Row 1: 4 units, capacity 2 -> 4 / 2 = 2 lifts
        // Row 2: 2 units, capacity 2 -> 2 / 2 = 1 lift
        // Total = 3
        assertEquals(3, MAX_FILL.max_fill(grid, capacity));
    }

    @Test
    public void testCeilingDivisionHandling() {
        int[][] grid = {
            {1, 1, 1}
        };
        int capacity = 2;
        // Row 1: 3 units, capacity 2 -> ceil(3/2) = 2 lifts
        assertEquals(2, MAX_FILL.max_fill(grid, capacity));
    }

    @Test
    public void testSingleElementGrid() {
        int[][] grid = {
            {1}
        };
        int capacity = 1;
        assertEquals(1, MAX_FILL.max_fill(grid, capacity));

        int[][] gridZero = {
            {0}
        };
        assertEquals(0, MAX_FILL.max_fill(gridZero, capacity));
    }

    @Test
    public void testLargeCapacity() {
        int[][] grid = {
            {1, 1, 1, 1},
            {1, 1, 1, 1}
        };
        int capacity = 10; // capacity larger than water units per row
        // Row 1: 4 units -> ceil(4/10) = 1 lift
        // Row 2: 4 units -> ceil(4/10) = 1 lift
        // Total = 2
        assertEquals(2, MAX_FILL.max_fill(grid, capacity));
    }
}