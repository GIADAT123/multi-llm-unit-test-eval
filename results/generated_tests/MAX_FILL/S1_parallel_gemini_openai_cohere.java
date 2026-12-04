package humaneval;

import humaneval.correct.MAX_FILL;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MAX_FILLTest {
    @Test
        public void test_gemini_0() {
            int[][] grid = {
                {0, 0, 1, 0}, 
                {0, 1, 0, 0}, 
                {1, 1, 1, 1}
            };
            int capacity = 1;
            assertEquals(6, MAX_FILL.max_fill(grid, capacity));
        }

    @Test
        public void test_gemini_1() {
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
        public void test_gemini_2() {
            int[][] grid = {
                {0, 0, 0}, 
                {0, 0, 0}
            };
            int capacity = 5;
            assertEquals(0, MAX_FILL.max_fill(grid, capacity));
        }

    @Test
        public void test_gemini_3() {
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
        public void test_gemini_4() {
            int[][] grid = {
                {1, 1, 1}
            };
            int capacity = 2;
            // Row 1: 3 units, capacity 2 -> ceil(3/2) = 2 lifts
            assertEquals(2, MAX_FILL.max_fill(grid, capacity));
        }

    @Test
        public void test_gemini_5() {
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
        public void test_gemini_6() {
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

    @Test
        void test_openai_0() {
            assertEquals(6, MAX_FILL.max_fill(
                    new int[][]{{0, 0, 1, 0}, {0, 1, 0, 0}, {1, 1, 1, 1}}, 1));
            assertEquals(5, MAX_FILL.max_fill(
                    new int[][]{{0, 0, 1, 1}, {0, 0, 0, 0}, {1, 1, 1, 1}, {0, 1, 1, 1}}, 2));
            assertEquals(0, MAX_FILL.max_fill(
                    new int[][]{{0, 0, 0}, {0, 0, 0}}, 5));
        }

    @Test
        void test_openai_1() {
            assertEquals(4, MAX_FILL.max_fill(new int[][]{{1, 1, 1, 1}}, 1));
        }

    @Test
        void test_openai_2() {
            assertEquals(2, MAX_FILL.max_fill(new int[][]{{1, 1, 1, 1}}, 2));
            assertEquals(2, MAX_FILL.max_fill(new int[][]{{1, 1, 1}}, 2));
        }

    @Test
        void test_openai_4() {
            assertEquals(1, MAX_FILL.max_fill(new int[][]{{1}}, 10));
        }

    @Test
        void test_openai_5() {
            int[][] grid = new int[100][100];
            for (int[] row : grid) {
                for (int j = 0; j < row.length; j++) {
                    row[j] = 1;
                }
            }
            assertEquals(1000, MAX_FILL.max_fill(grid, 10));
        }

    @Test
        void test_openai_6() {
            assertEquals(0, MAX_FILL.max_fill(new int[0][], 1));
        }

    @Test
        void test_openai_7() {
            // Null input is outside the stated constraints; the implementation throws.
            assertThrows(NullPointerException.class, () -> MAX_FILL.max_fill(null, 1));
        }

    @Test
        void test_openai_8() {
            // Grid entries are specified to be only 0 or 1; no result is asserted for other values.
            assertEquals(0, MAX_FILL.max_fill(new int[][]{{0, 0}}, 1));
        }

    @Test
        public void test_cohere_0() {
            int[][] grid = {{0,0,1,0}, {0,1,0,0}, {1,1,1,1}};
            int bucketCapacity = 1;
            int expected = 6;
            int actual = MAX_FILL.max_fill(grid, bucketCapacity);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_1() {
            int[][] grid = {{0,0,1,1}, {0,0,0,0}, {1,1,1,1}, {0,1,1,1}};
            int bucketCapacity = 2;
            int expected = 5;
            int actual = MAX_FILL.max_fill(grid, bucketCapacity);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_2() {
            int[][] grid = {{0,0,0}, {0,0,0}};
            int bucketCapacity = 5;
            int expected = 0;
            int actual = MAX_FILL.max_fill(grid, bucketCapacity);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_3() {
            int[][] grid = {{1,1,1,1}, {1,1,1,1}};
            int bucketCapacity = 1;
            int expected = 8;
            int actual = MAX_FILL.max_fill(grid, bucketCapacity);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_4() {
            int[][] grid = {{0,0,0,0}, {0,0,0,0}};
            int bucketCapacity = 1;
            int expected = 0;
            int actual = MAX_FILL.max_fill(grid, bucketCapacity);
            assertEquals(expected, actual);
        }

    @Test
        public void test_cohere_5() {
            int[][] grid = {};
            int bucketCapacity = 1;
            int expected = 0;
            int actual = MAX_FILL.max_fill(grid, bucketCapacity);
            assertEquals(expected, actual);
        }
}
