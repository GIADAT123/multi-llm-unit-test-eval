package humaneval;

import humaneval.correct.ADD_ELEMENTS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

public class ADD_ELEMENTSTest {

    @Test
    public void testAddElements() {
        // Normal case
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(111);
        arr.add(21);
        arr.add(3);
        arr.add(4000);
        arr.add(5);
        int k = 4;
        int expected = 24;
        int actual = ADD_ELEMENTS.add_elements(arr, k);
        assertEquals(expected, actual);
    }

    @Test
    public void testBoundaryValues() {
        // Boundary values for k
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        int k = 1;
        int expected = 1;
        int actual = ADD_ELEMENTS.add_elements(arr, k);
        assertEquals(expected, actual);

        k = 5;
        expected = 15;
        actual = ADD_ELEMENTS.add_elements(arr, k);
        assertEquals(expected, actual);
    }

    @Test
    public void testEdgeCases() {
        // Edge case: empty array
        ArrayList<Integer> emptyArr = new ArrayList<>();
        int k = 0;
        int expected = 0;
        int actual = ADD_ELEMENTS.add_elements(emptyArr, k);
        assertEquals(expected, actual);

        // Edge case: array with only one-digit numbers
        arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        k = 3;
        expected = 6;
        actual = ADD_ELEMENTS.add_elements(arr, k);
        assertEquals(expected, actual);
    }

    @Test
    public void testNegativeNumbers() {
        // Negative numbers
        arr = new ArrayList<>();
        arr.add(-11);
        arr.add(-2);
        arr.add(-3);
        k = 3;
        expected = -16;
        actual = ADD_ELEMENTS.add_elements(arr, k);
        assertEquals(expected, actual);
    }
}