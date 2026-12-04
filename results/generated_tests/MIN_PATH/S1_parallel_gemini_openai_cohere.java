package humaneval;

import humaneval.correct.MIN_PATH;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MIN_PATHTest {
    @Test
        public void test_gemini_0() {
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
        public void test_gemini_1() {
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
        public void test_gemini_2() {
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
        public void test_gemini_3() {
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
        public void test_gemini_4() {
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

    @Test
        void test_openai_0() {
            int[][] grid = {
                    {1, 2, 3},
                    {4, 5, 6},
                    {7, 8, 9}
            };
    
            assertArrayEquals(new int[]{1, 2, 1}, MIN_PATH.min_path(grid, 3));
        }

    @Test
        void test_openai_1() {
            int[][] grid = {
                    {5, 9, 3},
                    {4, 1, 6},
                    {7, 8, 2}
            };
    
            assertArrayEquals(new int[]{1}, MIN_PATH.min_path(grid, 1));
        }

    @Test
        void test_openai_2() {
            int[][] grid = {
                    {1, 8, 9},
                    {7, 2, 3},
                    {6, 5, 4}
            };
    
            assertArrayEquals(new int[]{1, 7, 1, 7, 1}, MIN_PATH.min_path(grid, 5));
        }

    @Test
        void test_openai_3() {
            int[][] grid = {
                    {1, 2},
                    {4, 3}
            };
    
            assertArrayEquals(new int[]{1, 2, 1, 2}, MIN_PATH.min_path(grid, 4));
        }

    @Test
        void test_openai_4() {
            int[][] grid = {
                    {4, 1, 3},
                    {8, 2, 5},
                    {9, 6, 7}
            };
    
            assertArrayEquals(new int[]{1, 2, 1}, MIN_PATH.min_path(grid, 3));
        }

    @Test
        void test_openai_5() {
            int[][] grid = {
                    {9, 8, 7},
                    {6, 1, 2},
                    {5, 4, 3}
            };
    
            assertArrayEquals(new int[]{1, 2, 1, 2}, MIN_PATH.min_path(grid, 4));
        }

    @Test
        void test_openai_6() {
            int[][] grid = {
                    {4, 3},
                    {1, 2}
            };
    
            assertArrayEquals(new int[]{1, 2, 1}, MIN_PATH.min_path(grid, 3));
        }

    @Test
        void test_openai_7() {
            int[][] grid = {
                    {1, 2},
                    {3, 4}
            };
    
            assertArrayEquals(new int[0], MIN_PATH.min_path(grid, 0));
        }

    @Test
        void test_openai_9() {
            assertThrows(NullPointerException.class, () -> MIN_PATH.min_path(null, 1));
        }

    @Test
        void test_openai_11() {
            int[][] grid = {
                    {1, -2},
                    {3, 4}
            };
    
            assertArrayEquals(new int[]{1, -2, 1}, MIN_PATH.min_path(grid, 3));
        }

    @Test
        public void test_cohere_4() {
            int[][] grid = null;
            int k = 3;
            assertThrows(NullPointerException.class, () -> MIN_PATH.min_path(grid, k));
        }
}
