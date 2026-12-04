package humaneval;

import humaneval.correct.INTERSECTION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class INTERSECTIONTest {

    @Test
    public void testIsPrimeDirectly() {
        assertFalse(INTERSECTION.is_prime(0));
        assertFalse(INTERSECTION.is_prime(1));
        assertTrue(INTERSECTION.is_prime(2));
        assertTrue(INTERSECTION.is_prime(3));
        assertFalse(INTERSECTION.is_prime(4));
        assertTrue(INTERSECTION.is_prime(5));
        assertFalse(INTERSECTION.is_prime(9));
        assertTrue(INTERSECTION.is_prime(13));
        assertFalse(INTERSECTION.is_prime(15));
    }

    @Test
    public void testSampleCases() {
        // intersection((1, 2), (2, 3)) ==> "NO" (Intersection length is 2-2 = 0)
        assertEquals("NO", INTERSECTION.intersection(new int[]{1, 2}, new int[]{2, 3}));

        // intersection((-1, 1), (0, 4)) ==> "NO" (Intersection is (0, 1), length is 1-0 = 1, not prime)
        assertEquals("NO", INTERSECTION.intersection(new int[]{-1, 1}, new int[]{0, 4}));

        // intersection((-3, -1), (-5, 5)) ==> "YES" (Intersection is (-3, -1), length is -1 - (-3) = 2, prime)
        assertEquals("YES", INTERSECTION.intersection(new int[]{-3, -1}, new int[]{-5, 5}));
    }

    @Test
    public void testNoIntersection() {
        // Completely disjoint intervals
        assertEquals("NO", INTERSECTION.intersection(new int[]{1, 2}, new int[]{3, 4}));
        // Touch at a single point (length 0)
        assertEquals("NO", INTERSECTION.intersection(new int[]{1, 5}, new int[]{5, 10}));
    }

    @Test
    public void testPrimeIntersectionLengths() {
        // Intersection (0, 3) -> length 3 (prime)
        assertEquals("YES", INTERSECTION.intersection(new int[]{0, 5}, new int[]{0, 3}));

        // Intersection (1, 6) -> length 5 (prime)
        assertEquals("YES", INTERSECTION.intersection(new int[]{1, 10}, new int[]{1, 6}));
    }

    @Test
    public void testCompositeIntersectionLengths() {
        // Intersection (0, 4) -> length 4 (not prime)
        assertEquals("NO", INTERSECTION.intersection(new int[]{0, 10}, new int[]{0, 4}));

        // Intersection (0, 9) -> length 9 (not prime)
        assertEquals("NO", INTERSECTION.intersection(new int[]{0, 20}, new int[]{0, 9}));
    }

    @Test
    public void testIntervalOrderVariations() {
        // Interval orders swapped in arguments
        assertEquals("YES", INTERSECTION.intersection(new int[]{-5, 5}, new int[]{-3, -1}));
        assertEquals("NO", INTERSECTION.intersection(new int[]{2, 3}, new int[]{1, 2}));
    }
}