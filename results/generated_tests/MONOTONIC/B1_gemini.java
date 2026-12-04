package humaneval;

import humaneval.correct.MONOTONIC;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MONOTONICTest {

    @Test
    public void testMonotonicallyIncreasing() {
        int[] input = {1, 2, 4, 20};
        assertTrue(MONOTONIC.monotonic(input));
    }

    @Test
    public void testMonotonicallyDecreasing() {
        int[] input = {4, 1, 0, -10};
        assertTrue(MONOTONIC.monotonic(input));
    }

    @Test
    public void testNotMonotonic() {
        int[] input = {1, 20, 4, 10};
        assertFalse(MONOTONIC.monotonic(input));
    }

    @Test
    public void testFlatList() {
        int[] input = {5, 5, 5, 5};
        assertTrue(MONOTONIC.monotonic(input));
    }

    @Test
    public void testSingleElement() {
        int[] input = {42};
        assertTrue(MONOTONIC.monotonic(input));
    }

    @Test
    public void testEmptyList() {
        int[] input = {};
        assertTrue(MONOTONIC.monotonic(input));
    }

    @Test
    public void testTwoElementsIncreasing() {
        int[] input = {1, 2};
        assertTrue(MONOTONIC.monotonic(input));
    }

    @Test
    public void testTwoElementsDecreasing() {
        int[] input = {2, 1};
        assertTrue(MONOTONIC.monotonic(input));
    }

    @Test
    public void testNegativeNumbersIncreasing() {
        int[] input = {-10, -5, -2, 0};
        assertTrue(MONOTONIC.monotonic(input));
    }

    @Test
    public void testNearlyMonotonic() {
        int[] input = {1, 2, 3, 2, 5};
        assertFalse(MONOTONIC.monotonic(input));
    }
}