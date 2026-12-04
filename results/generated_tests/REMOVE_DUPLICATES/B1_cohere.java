package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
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
        List<Integer> duplicatePositiveList = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 4, 4, 4);
        List<Integer> expectedDuplicatePositive = Arrays.asList(1, 2, 3, 4);
        assertEquals(expectedDuplicatePositive, REMOVE_DUPLICATES.remove_duplicates(duplicatePositiveList));

        // Test with a list containing duplicate negative integers
        List<Integer> duplicateNegativeList = Arrays.asList(-1, -2, -2, -3, -3, -4, -4, -4);
        List<Integer> expectedDuplicateNegative = Arrays.asList(-1, -2, -3, -4);
        assertEquals(expectedDuplicateNegative, REMOVE_DUPLICATES.remove_duplicates(duplicateNegativeList));

        // Test with a list containing both positive and negative duplicates
        List<Integer> mixedDuplicateList = Arrays.asList(1, 2, -2, 2, -1, 3, 3, -3, 4, -4, 4);
        List<Integer> expectedMixedDuplicate = Arrays.asList(1, 2, -2, -1, 3, -3, 4, -4);
        assertEquals(expectedMixedDuplicate, REMOVE_DUPLICATES.remove_duplicates(mixedDuplicateList));

        // Test with a list containing null values (should be ignored)
        List<Integer> nullValueList = Arrays.asList(1, null, 2, null, 2, 3);
        List<Integer> expectedNullValue = Arrays.asList(1, 2, 3);
        assertEquals(expectedNullValue, REMOVE_DUPLICATES.remove_duplicates(nullValueList));

        // Test with a list containing only null values (should return an empty list)
        List<Integer> allNullList = Arrays.asList(null, null, null);
        List<Integer> expectedAllNull = new ArrayList<>();
        assertEquals(expectedAllNull, REMOVE_DUPLICATES.remove_duplicates(allNullList));

        // Test with a list containing boundary values (min and max integer values)
        List<Integer> boundaryValuesList = Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE);
        List<Integer> expectedBoundaryValues = Arrays.asList(Integer.MIN_VALUE, Integer.MAX_VALUE);
        assertEquals(expectedBoundaryValues, REMOVE_DUPLICATES.remove_duplicates(boundaryValuesList));

        // Test with a list containing a single duplicate at the end
        List<Integer> singleDuplicateEndList = Arrays.asList(1, 2, 3, 4, 4);
        List<Integer> expectedSingleDuplicateEnd = Arrays.asList(1, 2, 3, 4);
        assertEquals(expectedSingleDuplicateEnd, REMOVE_DUPLICATES.remove_duplicates(singleDuplicateEndList));

        // Test with a list containing a single duplicate at the beginning
        List<Integer> singleDuplicateStartList = Arrays.asList(2, 2, 3, 4, 5);
        List<Integer> expectedSingleDuplicateStart = Arrays.asList(3, 4, 5);
        assertEquals(expectedSingleDuplicateStart, REMOVE_DUPLICATES.remove_duplicates(singleDuplicateStartList));

        // Test with a list containing consecutive duplicates
        List<Integer> consecutiveDuplicatesList = Arrays.asList(1, 1, 2, 2, 3, 3, 4, 4);
        List<Integer> expectedConsecutiveDuplicates = Arrays.asList(1, 2, 3, 4);
        assertEquals(expectedConsecutiveDuplicates, REMOVE_DUPLICATES.remove_duplicates(consecutiveDuplicatesList));

        // Test with a list containing all unique elements
        List<Integer> uniqueElementsList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> expectedUniqueElements = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        assertEquals(expectedUniqueElements, REMOVE_DUPLICATES.remove_duplicates(uniqueElementsList));

        // Test with a list containing a mix of positive and negative unique elements
        List<Integer> mixedUniqueElementsList = Arrays.asList(1, -2, 3, -4, 5, -6, 7, -8, 9, -10);
        List<Integer> expectedMixedUniqueElements = Arrays.asList(1, -2, 3, -4, 5, -6, 7, -8, 9, -10);
        assertEquals(expectedMixedUniqueElements, REMOVE_DUPLICATES.remove_duplicates(mixedUniqueElementsList));

        // Test with a list containing a mix of duplicates and unique elements
        List<Integer> mixedDuplicatesUniqueList = Arrays.asList(1, 2, 2, 3, 4, 4, 5, 6, 6, 7);
        List<Integer> expectedMixedDuplicatesUnique = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        assertEquals(expectedMixedDuplicatesUnique, REMOVE_DUPLICATES.remove_duplicates(mixedDuplicatesUniqueList));

        // Test with a list containing a mix of positive and negative duplicates and unique elements
        List<Integer> mixedDuplicatesUniqueNegativeList = Arrays.asList(1, -2, 2, -3, 3, -4, 4, -5, 5, -6, 6);
        List<Integer> expectedMixedDuplicatesUniqueNegative = Arrays.asList(1, -2, 2, -3, 3, -4, 4, -5, 5, -6, 6);
        assertEquals(expectedMixedDuplicatesUniqueNegative, REMOVE_DUPLICATES.remove_duplicates(mixedDuplicatesUniqueNegativeList));
    }

    @Test
    public void testNullInput() {
        List<Integer> nullList = null;
        assertTrue(REMOVE_DUPLICATES.remove_duplicates(nullList).isEmpty());
    }
}