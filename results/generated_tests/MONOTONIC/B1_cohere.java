package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import humaneval.correct.MONOTONIC;
import org.junit.jupiter.api.Test;

public class MONOTONICTest {

    @Test
    public void testMonotonicIncreasing() {
        int[] list = {1, 2, 4, 20};
        assertTrue(MONOTONIC.monotonic(list));
    }

    @Test
    public void testMonotonicDecreasing() {
        int[] list = {4, 1, 0, -10};
        assertTrue(MONOTONIC.monotonic(list));
    }

    @Test
    public void testNonMonotonic() {
        int[] list = {1, 20, 4, 10};
        assertFalse(MONOTONIC.monotonic(list));
    }

    @Test
    public void testEmptyList() {
        int[] list = {};
        assertTrue(MONOTONIC.monotonic(list));
    }

    @Test
    public void testNullInput() {
        int[] list = null;
        assertFalse(MONOTONIC.monotonic(list));
    }

    @Test
    public void testSingleElementList() {
        int[] list = {5};
        assertTrue(MONOTONIC.monotonic(list));
    }

    @Test
    public void testBoundaryValues() {
        int[] list = {1, 1, 1, 1};
        assertTrue(MONOTONIC.monotonic(list));

        list = {10, 10, 10, 10};
        assertTrue(MONOTONIC.monotonic(list));

        list = {-10, -10, -10, -10};
        assertTrue(MONOTONIC.monotonic(list));
    }
}