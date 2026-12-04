package humaneval;

import humaneval.correct.SEARCH;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SEARCHTest {

    @Test
    void testSearch() {
        // Normal case
        int[] input1 = {4, 1, 2, 2, 3, 1};
        int expected1 = 2;
        assertEquals(expected1, SEARCH.search(input1));

        // Boundary value: max integer
        int[] input2 = {Integer.MAX_VALUE};
        int expected2 = Integer.MAX_VALUE;
        assertEquals(expected2, SEARCH.search(input2));

        // Edge case: single element with frequency equal to itself
        int[] input3 = {5};
        int expected3 = 5;
        assertEquals(expected3, SEARCH.search(input3));

        // Edge case: single element with frequency greater than itself
        int[] input4 = {3, 3, 3};
        int expected4 = 3;
        assertEquals(expected4, SEARCH.search(input4));

        // Edge case: multiple elements with frequency greater than or equal to themselves
        int[] input5 = {2, 2, 3, 3, 3, 4, 4, 4};
        int expected5 = 3;
        assertEquals(expected5, SEARCH.search(input5));

        // Empty input
        int[] input6 = {};
        int expected6 = -1;
        assertEquals(expected6, SEARCH.search(input6));

        // Null input
        int[] input7 = null;
        int expected7 = -1;
        assertEquals(expected7, SEARCH.search(input7));

        // Negative numbers
        int[] input8 = {-5, -3, -3, -2, -2, -1, -1};
        int expected8 = -1;
        assertEquals(expected8, SEARCH.search(input8));
    }
}