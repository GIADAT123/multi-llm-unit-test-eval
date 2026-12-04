package humaneval;

import humaneval.correct.COMPARE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COMPARETest {

    @Test
    public void testNormalCase() {
        int[] game = {1, 2, 3, 4, 5};
        int[] guess = {1, 5, 3, 2, 6};
        int[] expected = {0, 3, 0, 2, 1};
        assertArrayEquals(expected, COMPARE.compare(game, guess));
    }

    @Test
    public void testAllCorrect() {
        int[] game = {10, 20, 30};
        int[] guess = {10, 20, 30};
        int[] expected = {0, 0, 0};
        assertArrayEquals(expected, COMPARE.compare(game, guess));
    }

    @Test
    public void testAllIncorrect() {
        int[] game = {1, 2, 3};
        int[] guess = {4, 5, 6};
        int[] expected = {3, 3, 3};
        assertArrayEquals(expected, COMPARE.compare(game, guess));
    }

    @Test
    public void testNegativeNumbers() {
        int[] game = {-1, -5, 10};
        int[] guess = {-3, 5, -10};
        int[] expected = {2, 10, 20};
        assertArrayEquals(expected, COMPARE.compare(game, guess));
    }

    @Test
    public void testZerosAndMixedValues() {
        int[] game = {0, 0, -5};
        int[] guess = {5, -5, 0};
        int[] expected = {5, 5, 5};
        assertArrayEquals(expected, COMPARE.compare(game, guess));
    }

    @Test
    public void testSingleElementArray() {
        int[] game = {42};
        int[] guess = {40};
        int[] expected = {2};
        assertArrayEquals(expected, COMPARE.compare(game, guess));
    }

    @Test
    public void testEmptyArrays() {
        int[] game = {};
        int[] guess = {};
        int[] expected = {};
        assertArrayEquals(expected, COMPARE.compare(game, guess));
    }
}