package humaneval;

import humaneval.correct.INTERSECTION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class INTERSECTIONTest {
    @Test
        public void test_gemini_1() {
            // intersection((1, 2), (2, 3)) ==> "NO" (Intersection length is 2-2 = 0)
            assertEquals("NO", INTERSECTION.intersection(new int[]{1, 2}, new int[]{2, 3}));
    
            // intersection((-1, 1), (0, 4)) ==> "NO" (Intersection is (0, 1), length is 1-0 = 1, not prime)
            assertEquals("NO", INTERSECTION.intersection(new int[]{-1, 1}, new int[]{0, 4}));
    
            // intersection((-3, -1), (-5, 5)) ==> "YES" (Intersection is (-3, -1), length is -1 - (-3) = 2, prime)
            assertEquals("YES", INTERSECTION.intersection(new int[]{-3, -1}, new int[]{-5, 5}));
        }

    @Test
        public void test_gemini_2() {
            // Completely disjoint intervals
            assertEquals("NO", INTERSECTION.intersection(new int[]{1, 2}, new int[]{3, 4}));
            // Touch at a single point (length 0)
            assertEquals("NO", INTERSECTION.intersection(new int[]{1, 5}, new int[]{5, 10}));
        }

    @Test
        public void test_gemini_4() {
            // Intersection (0, 4) -> length 4 (not prime)
            assertEquals("NO", INTERSECTION.intersection(new int[]{0, 10}, new int[]{0, 4}));
    
            // Intersection (0, 9) -> length 9 (not prime)
            assertEquals("NO", INTERSECTION.intersection(new int[]{0, 20}, new int[]{0, 9}));
        }

    @Test
        public void test_gemini_5() {
            // Interval orders swapped in arguments
            assertEquals("YES", INTERSECTION.intersection(new int[]{-5, 5}, new int[]{-3, -1}));
            assertEquals("NO", INTERSECTION.intersection(new int[]{2, 3}, new int[]{1, 2}));
        }

    @Test
        void test_openai_0() {
            assertEquals("NO", INTERSECTION.intersection(new int[]{1, 2}, new int[]{2, 3}));
            assertEquals("NO", INTERSECTION.intersection(new int[]{-1, 1}, new int[]{0, 4}));
            assertEquals("NO", INTERSECTION.intersection(new int[]{1, 3}, new int[]{2, 4}));
        }

    @Test
        void test_openai_1() {
            assertEquals("YES", INTERSECTION.intersection(new int[]{-3, -1}, new int[]{-5, 5}));
        }

    @Test
        void test_openai_2() {
            assertEquals("NO", INTERSECTION.intersection(new int[]{1, 2}, new int[]{3, 5}));
            assertEquals("NO", INTERSECTION.intersection(new int[]{1, 2}, new int[]{2, 4}));
            assertEquals("NO", INTERSECTION.intersection(new int[]{3, 5}, new int[]{1, 2}));
        }

    @Test
        void test_openai_3() {
            assertEquals("NO", INTERSECTION.intersection(new int[]{4, 4}, new int[]{4, 7}));
            assertEquals("NO", INTERSECTION.intersection(new int[]{1, 3}, new int[]{2, 5}));
        }

    @Test
        void test_openai_6() {
            assertEquals("NO", INTERSECTION.intersection(
                    new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE},
                    new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
            assertEquals("NO", INTERSECTION.intersection(
                    new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE},
                    new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}));
        }

    @Test
        void test_openai_7() {
            assertThrows(NullPointerException.class,
                    () -> INTERSECTION.intersection(null, new int[]{0, 2}));
            assertThrows(NullPointerException.class,
                    () -> INTERSECTION.intersection(new int[]{0, 2}, null));
            assertThrows(ArrayIndexOutOfBoundsException.class,
                    () -> INTERSECTION.intersection(new int[0], new int[]{0, 2}));
            assertThrows(ArrayIndexOutOfBoundsException.class,
                    () -> INTERSECTION.intersection(new int[]{0, 2}, new int[]{1}));
        }

    @Test
        public void test_cohere_0() {
            int[] interval1 = {1, 2};
            int[] interval2 = {3, 4};
            assertEquals("NO", INTERSECTION.intersection(interval1, interval2));
        }

    @Test
        public void test_cohere_1() {
            int[] interval1 = {-3, -1};
            int[] interval2 = {-5, 5};
            assertEquals("YES", INTERSECTION.intersection(interval1, interval2));
        }

    @Test
        public void test_cohere_2() {
            int[] interval1 = {1, 3};
            int[] interval2 = {2, 4};
            assertEquals("NO", INTERSECTION.intersection(interval1, interval2));
        }
}
