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
        // Edge case: empty array with k=0
        ArrayList<Integer> emptyArr = new ArrayList<>();
        int k = 0;
        int expected = 0;
        int actual = ADD_ELEMENTS.add_elements(emptyArr, k);
        assertEquals(expected, actual);

        // Edge case: array with only one-digit numbers
        ArrayList<Integer> arr = new ArrayList<>();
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
        // Negative numbers (negative sign counts as a digit, e.g., -5 has two digits, -11 has three)
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(-11); // length 3 ('-', '1', '1') -> excluded
        arr.add(-2);  // length 2 ('-', '2') -> included (-2)
        arr.add(-3);  // length 2 ('-', '3') -> included (-3)
        int k = 3;
        int expected = -5;
        int actual = ADD_ELEMENTS.add_elements(arr, k);
        assertEquals(expected, actual);
    }
}