package humaneval;

import humaneval.correct.MAXIMUM_K;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class MAXIMUM_KTest {

    @Test
    public void testExample1() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-3, -4, 5));
        int k = 3;
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(-4, -3, 5));
        ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
        assertEquals(expected, actual);
    }

    @Test
    public void testExample2() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(4, -4, 4));
        int k = 2;
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(4, 4));
        ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
        assertEquals(expected, actual);
    }

    @Test
    public void testExample3() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-3, 2, 1, 2, -1, -2, 1));
        int k = 1;
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2));
        ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
        assertEquals(expected, actual);
    }

    @Test
    public void testZeroK() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        int k = 0;
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
        assertEquals(expected, actual);
    }

    @Test
    public void testKEqualsLength() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 1, 2));
        int k = 3;
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2, 3));
        ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleElementArray() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(42));
        int k = 1;
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(42));
        ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
        assertEquals(expected, actual);
    }

    @Test
    public void testAllNegativeNumbers() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-10, -2, -50, -1));
        int k = 2;
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(-2, -1));
        ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
        assertEquals(expected, actual);
    }

    @Test
    public void testDuplicatesInArray() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 5, 5, 1, 2));
        int k = 3;
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(5, 5, 5));
        ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
        assertEquals(expected, actual);
    }
}