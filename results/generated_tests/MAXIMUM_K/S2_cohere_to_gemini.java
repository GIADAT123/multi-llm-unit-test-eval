package humaneval;

import humaneval.correct.MAXIMUM_K;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MAXIMUM_KTest {

    @Test
    public void testMaximumK() {
        ArrayList<Integer> arr1 = new ArrayList<>(Arrays.asList(-3, -4, 5));
        int k1 = 3;
        ArrayList<Integer> expected1 = new ArrayList<>(Arrays.asList(-4, -3, 5));
        ArrayList<Integer> actual1 = MAXIMUM_K.maximum_k(arr1, k1);
        assertEquals(expected1, actual1);
    }

    @Test
    public void testMaximumKWithDuplicates() {
        ArrayList<Integer> arr2 = new ArrayList<>(Arrays.asList(4, -4, 4));
        int k2 = 2;
        ArrayList<Integer> expected2 = new ArrayList<>(Arrays.asList(4, 4));
        ArrayList<Integer> actual2 = MAXIMUM_K.maximum_k(arr2, k2);
        assertEquals(expected2, actual2);
    }

    @Test
    public void testMaximumKWithSingleElement() {
        ArrayList<Integer> arr3 = new ArrayList<>(Arrays.asList(2));
        int k3 = 1;
        ArrayList<Integer> expected3 = new ArrayList<>(Arrays.asList(2));
        ArrayList<Integer> actual3 = MAXIMUM_K.maximum_k(arr3, k3);
        assertEquals(expected3, actual3);
    }

    @Test
    public void testMaximumKWithNegativeNumbers() {
        ArrayList<Integer> arr4 = new ArrayList<>(Arrays.asList(-3, 2, 1, 2, -1, -2, 1));
        int k4 = 1;
        ArrayList<Integer> expected4 = new ArrayList<>(Arrays.asList(2));
        ArrayList<Integer> actual4 = MAXIMUM_K.maximum_k(arr4, k4);
        assertEquals(expected4, actual4);
    }

    @Test
    public void testMaximumKWithEmptyArray() {
        ArrayList<Integer> arr5 = new ArrayList<>();
        int k5 = 0;
        ArrayList<Integer> expected5 = new ArrayList<>();
        ArrayList<Integer> actual5 = MAXIMUM_K.maximum_k(arr5, k5);
        assertEquals(expected5, actual5);
    }

    @Test
    public void testMaximumKWithNullArray() {
        // According to implementation source code, passing null will trigger a NullPointerException
        assertThrows(NullPointerException.class, () -> {
            MAXIMUM_K.maximum_k(null, 0);
        });
    }

    @Test
    public void testMaximumKWithLargeArray() {
        ArrayList<Integer> arr7 = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            arr7.add(i);
        }
        int k7 = 1000;
        // The implementation sorts the array ascending and takes the last k elements.
        // For [0, 1, 2, ..., 999], taking the last 1000 elements in sorted order produces [0, 1, 2, ..., 999].
        ArrayList<Integer> expected7 = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            expected7.add(i);
        }
        ArrayList<Integer> actual7 = MAXIMUM_K.maximum_k(arr7, k7);
        assertEquals(expected7, actual7);
    }
}