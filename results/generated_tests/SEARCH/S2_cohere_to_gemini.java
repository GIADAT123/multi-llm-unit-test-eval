package humaneval;

import humaneval.correct.SEARCH;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SEARCHTest {

    @Test
    void testSearch() {
        // Normal case 1: search([4, 1, 2, 2, 3, 1]) == 2
        int[] input1 = {4, 1, 2, 2, 3, 1};
        int expected1 = 2;
        assertEquals(expected1, SEARCH.search(input1));

        // Normal case 2: search([1, 2, 2, 3, 3, 3, 4, 4, 4]) == 3
        int[] input2 = {1, 2, 2, 3, 3, 3, 4, 4, 4};
        int expected2 = 3;
        assertEquals(expected2, SEARCH.search(input2));

        // Example from comments: search([5, 5, 4, 4, 4]) == -1
        int[] input3 = {5, 5, 4, 4, 4};
        int expected3 = -1;
        assertEquals(expected3, SEARCH.search(input3));

        // Edge case: single element with frequency equal to itself (e.g., [1] -> freq[1] = 1 >= 1)
        int[] input4 = {1};
        int expected4 = 1;
        assertEquals(expected4, SEARCH.search(input4));

        // Edge case: single element with frequency less than itself (e.g., [5] -> freq[5] = 1 < 5) -> -1
        int[] input5 = {5};
        int expected5 = -1;
        assertEquals(expected5, SEARCH.search(input5));

        // Multiple values satisfying the condition, should return the greatest integer
        int[] input6 = {1, 2, 2, 2}; // 1 appears 1 time (1>=1), 2 appears 3 times (3>=2), greatest is 2
        int expected6 = 2;
        assertEquals(expected6, SEARCH.search(input6));

        // Empty input (problem statement says "non-empty list of positive integers", but let's test robustness if handled)
        int[] input7 = {};
        int expected7 = -1;
        assertEquals(expected7, SEARCH.search(input7));

        // Null input
        int[] input8 = null;
        int expected8 = -1;
        assertEquals(expected8, SEARCH.search(input8));
    }
}