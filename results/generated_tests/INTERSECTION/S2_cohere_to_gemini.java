package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.INTERSECTION;

public class INTERSECTIONTest {

    @Test
    public void testIntersection_NonIntersectingIntervals() {
        int[] interval1 = {1, 2};
        int[] interval2 = {3, 4};
        assertEquals("NO", INTERSECTION.intersection(interval1, interval2));
    }

    @Test
    public void testIntersection_IntersectingIntervalsWithPrimeLength() {
        int[] interval1 = {-3, -1};
        int[] interval2 = {-5, 5};
        assertEquals("YES", INTERSECTION.intersection(interval1, interval2));
    }

    @Test
    public void testIntersection_IntersectingIntervalsWithNonPrimeLength() {
        int[] interval1 = {1, 3};
        int[] interval2 = {2, 4};
        assertEquals("NO", INTERSECTION.intersection(interval1, interval2));
    }

    @Test
    public void testIntersection_BoundaryValues() {
        int[] interval1 = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        int[] interval2 = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        assertEquals("YES", INTERSECTION.intersection(interval1, interval2));
    }

    @Test
    public void testIntersection_EdgeCases() {
        int[] interval1 = {0, 0};
        int[] interval2 = {0, 0};
        assertEquals("YES", INTERSECTION.intersection(interval1, interval2));

        int[] interval3 = {-1, 1};
        int[] interval4 = {0, 4};
        assertEquals("NO", INTERSECTION.intersection(interval3, interval4));
    }

    @Test
    public void testIntersection_EmptyInputs() {
        int[] interval1 = {};
        int[] interval2 = {1, 2};
        assertEquals("NO", INTERSECTION.intersection(interval1, interval2));

        int[] interval3 = {1, 2};
        int[] interval4 = {};
        assertEquals("NO", INTERSECTION.intersection(interval3, interval4));
    }

    @Test
    public void testIntersection_NegativeNumbers() {
        int[] interval1 = {-5, -3};
        int[] interval2 = {-4, -2};
        assertEquals("YES", INTERSECTION.intersection(interval1, interval2));
    }
}