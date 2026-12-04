package humaneval;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.COMPARE;

public class COMPARETest {

    @Test
    public void testCompare() {
        int[] game1 = {10, 20, 30};
        int[] guess1 = {10, 20, 30};
        int[] expected1 = {0, 0, 0};
        assertArrayEquals(expected1, COMPARE.compare(game1, guess1));
    }

    @Test
    public void testCompareWithNegativeNumbers() {
        int[] game2 = {-5, -10, -20};
        int[] guess2 = {-5, -10, -25};
        int[] expected2 = {0, 0, 5};
        assertArrayEquals(expected2, COMPARE.compare(game2, guess2));
    }

    @Test
    public void testCompareWithBoundaryValues() {
        int[] game3 = {1, 100, 200};
        int[] guess3 = {0, 100, 201};
        int[] expected3 = {1, 0, 1};
        assertArrayEquals(expected3, COMPARE.compare(game3, guess3));
    }

    @Test
    public void testCompareWithEmptyArrays() {
        int[] game4 = {};
        int[] guess4 = {};
        int[] expected4 = {};
        assertArrayEquals(expected4, COMPARE.compare(game4, guess4));
    }

    @Test
    public void testCompareWithNullArrays() {
        int[] game5 = null;
        int[] guess5 = null;
        int[] expected5 = null;
        assertArrayEquals(expected5, COMPARE.compare(game5, guess5));
    }
}