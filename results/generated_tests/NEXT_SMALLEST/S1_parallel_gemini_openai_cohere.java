package humaneval;

import humaneval.correct.NEXT_SMALLEST;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NEXT_SMALLESTTest {
    @Test
        void test_openai_0() {
            assertEquals(Integer.valueOf(2), NEXT_SMALLEST.next_smallest(new int[]{1, 2, 3, 4, 5}));
            assertEquals(Integer.valueOf(2), NEXT_SMALLEST.next_smallest(new int[]{5, 1, 4, 3, 2}));
        }

    @Test
        void test_openai_2() {
            assertNull(NEXT_SMALLEST.next_smallest(new int[]{}));
            assertNull(NEXT_SMALLEST.next_smallest(new int[]{1}));
            assertNull(NEXT_SMALLEST.next_smallest(new int[]{1, 1}));
            assertNull(NEXT_SMALLEST.next_smallest(new int[]{0, 0, 0}));
        }

    @Test
        void test_openai_4() {
            assertEquals(Integer.valueOf(Integer.MIN_VALUE + 1),
                    NEXT_SMALLEST.next_smallest(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE + 1, Integer.MIN_VALUE}));
            assertEquals(Integer.valueOf(Integer.MAX_VALUE),
                    NEXT_SMALLEST.next_smallest(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE}));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> NEXT_SMALLEST.next_smallest(null));
        }

    @Test
        void test_cohere_0() {
            // Normal case
            int[] list1 = {1, 2, 3, 4, 5};
            assertEquals(Integer.valueOf(2), NEXT_SMALLEST.next_smallest(list1));
    
            // Edge case: list with one element
            int[] list2 = {1};
            assertNull(NEXT_SMALLEST.next_smallest(list2));
    
            // Edge case: list with duplicate elements
            int[] list3 = {5, 1, 4, 3, 2, 2};
            assertEquals(Integer.valueOf(2), NEXT_SMALLEST.next_smallest(list3));
    
            // Boundary value: empty list
            int[] list4 = {};
            assertNull(NEXT_SMALLEST.next_smallest(list4));
    
            // Boundary value: list with negative numbers
            int[] list5 = {-5, -10, -3, -2};
            assertEquals(Integer.valueOf(-5), NEXT_SMALLEST.next_smallest(list5));
        }
}
