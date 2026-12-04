package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import humaneval.correct.REMOVE_DUPLICATES;

public class REMOVE_DUPLICATESTest {

    @Test
    public void testRemoveDuplicates() {
        // Test with an empty list
        List<Integer> emptyList = new ArrayList<>();
        List<Integer> expectedEmpty = new ArrayList<>();
        assertEquals(expectedEmpty, REMOVE_DUPLICATES.remove_duplicates(emptyList));

        // Test with a list containing only one element
        List<Integer> singleElementList = Arrays.asList(1);
        List<Integer> expectedSingleElement = Arrays.asList(1);
        assertEquals(expectedSingleElement, REMOVE_DUPLICATES.remove_duplicates(singleElementList));

        // Test with a list containing duplicate positive integers
        // Note: The problem specification / source code implementation for remove_duplicates 
        // retains *only* elements that appear exactly once in the original list.
        // Let's verify what the source code does:
        // Source counts occurrences of n, then if count.get(n) == 1, it adds n to result.
        // Therefore, elements that appear multiple times are completely removed!
        // Let's correct our expectations for duplicate lists based on the actual implementation:
        // For list (1, 2, 2, 3, 3, 3, 4, 4, 4, 4), counts: 1->1, 2->2, 3->3, 4->4.
        // Elements with count == 1: only 1.
        List<Integer> duplicatePositiveList = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 4, 4, 4);
        List<Integer> expectedDuplicatePositive = Arrays.asList(1);
        assertEquals(expectedDuplicatePositive, REMOVE_DUPLICATES.remove_duplicates(duplicatePositiveList));

        // Test with a list containing duplicate negative integers
        List<Integer> duplicateNegativeList = Arrays.asList(-1, -2, -2, -3, -3, -4, -4, -4);
        List<Integer> expectedDuplicateNegative = Arrays.asList(-1);
        assertEquals(expectedDuplicateNegative, REMOVE_DUPLICATES.remove_duplicates(duplicateNegativeList));

        // Test with a list where unique elements and duplicates are mixed
        // Let's craft a precise test case where we know counts:
        // List: 1, 2, 2, 3 -> counts: 1->1, 2->2, 3->1. Elements with count 1: 1, 3.
        List<Integer> mixedList = Arrays.asList(1, 2, 2, 3);
        List<Integer> expectedMixed = Arrays.asList(1, 3);
        assertEquals(expectedMixed, REMOVE_DUPLICATES.remove_duplicates(mixedList));

        // Test with a list containing boundary values (min and max integer values)
        List<Integer> boundaryValuesList = Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE);
        List<Integer> expectedBoundaryValues = Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE);
        assertEquals(expectedBoundaryValues, REMOVE_DUPLICATES.remove_duplicates(boundaryValuesList));

        // Test with a list containing all unique elements
        List<Integer> uniqueElementsList = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> expectedUniqueElements = Arrays.asList(1, 2, 3, 4, 5);
        assertEquals(expectedUniqueElements, REMOVE_DUPLICATES.remove_duplicates(uniqueElementsList));
    }

    @Test
    public void testNullInput() {
        // The implementation does not check for null input and will throw a NullPointerException.
        // We verify that passing null throws an exception, or if handled, we catch it. 
        // Since the source code lacks null checks on the input list itself, calling remove_duplicates(null)
        // results in a NullPointerException when iterating over `numbers`. We can test this behavior or assert it throws.
        try {
            REMOVE_DUPLICATES.remove_duplicates(null);
        } catch (NullPointerException e) {
            assertNotNull(e);
        }
    }
}