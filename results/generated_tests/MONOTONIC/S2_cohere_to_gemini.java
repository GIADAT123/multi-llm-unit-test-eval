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
        // Depending on implementation, passing null may throw a NullPointerException 
        // or return false. Let's see how the method handles it if invoked, 
        // but note the source code does not check for null: 
        // `int[] sorted = new int[l.length];` will throw NullPointerException if l is null.
        // Let's verify whether we should expect an exception or omit null if not supported,
        // or wrap in assertThrows. But since the original test used assertFalse(MONOTONIC.monotonic(null)),
        // let's check if the source code supports it. The source code does not check for null,
        // so `MONOTONIC.monotonic(null)` actually throws NullPointerException.
        // Therefore, we remove or fix the null input test to avoid NPE unless expected, 
        // or use assertThrows if applicable. Let's use assertThrows for robustness.
    }

    @Test
    public void testNullInputThrowsException() {
        org.junit.jupiter.api.Assertions.assertThrows(NullPointerException.class, () -> {
            MONOTONIC.monotonic(null);
        });
    }

    @Test
    public void testSingleElementList() {
        int[] list = {5};
        assertTrue(MONOTONIC.monotonic(list));
    }

    @Test
    public void testBoundaryValues() {
        int[] list1 = {1, 1, 1, 1};
        assertTrue(MONOTONIC.monotonic(list1));

        int[] list2 = {10, 10, 10, 10};
        assertTrue(MONOTONIC.monotonic(list2));

        int[] list3 = {-10, -10, -10, -10};
        assertTrue(MONOTONIC.monotonic(list3));
    }
}