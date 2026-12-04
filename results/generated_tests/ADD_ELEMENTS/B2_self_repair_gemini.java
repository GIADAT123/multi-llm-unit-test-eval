package humaneval;

import humaneval.correct.ADD_ELEMENTS;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class ADD_ELEMENTSTest {

    @Test
    public void testExampleCase() {
        // Example: arr = [111,21,3,4000,5,6,7,8,9], k = 4
        // First k (4) elements: 111 (3 digits, ignored), 21 (2 digits, included), 3 (1 digit, included), 4000 (4 digits, ignored)
        // Sum: 21 + 3 = 24
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(111, 21, 3, 4000, 5, 6, 7, 8, 9));
        int k = 4;
        assertEquals(24, ADD_ELEMENTS.add_elements(arr, k));
    }

    @Test
    public void testNegativeNumbersWithSignCountingAsDigit() {
        // Specification: "Assume that the negative sign counts as a digit, e.g. -5 has two digits"
        // -5 -> length is 2 ('-' and '5') -> should be included if k allows
        // -12 -> length is 3 ('-', '1', '2') -> should be excluded
        // 9 -> length is 1 -> included
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-5, -12, 9, 100));
        int k = 3; // consider -5, -12, 9
        // -5 has 2 digits (included)
        // -12 has 3 digits (excluded)
        // 9 has 1 digit (included)
        // Sum: -5 + 9 = 4
        assertEquals(4, ADD_ELEMENTS.add_elements(arr, k));
    }

    @Test
    public void testSingleElementArray() {
        // Constraint: 1 <= len(arr) <= 100, 1 <= k <= len(arr)
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(42));
        int k = 1;
        // 42 has 2 digits -> included
        assertEquals(42, ADD_ELEMENTS.add_elements(arr, k));
    }

    @Test
    public void testAllElementsExcluded() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(100, 2000, 34567));
        int k = 3;
        // All elements have more than 2 digits
        assertEquals(0, ADD_ELEMENTS.add_elements(arr, k));
    }

    @Test
    public void testFullLengthK() {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 22, 333, 4));
        int k = 4;
        // Elements considered: 1 (len 1), 22 (len 2), 333 (len 3, ignored), 4 (len 1)
        // Sum: 1 + 22 + 4 = 27
        assertEquals(27, ADD_ELEMENTS.add_elements(arr, k));
    }

    @Test
    public void testBoundaryValuesForDigitLength() {
        // Testing exactly 2 digits and 3 digits boundaries
        // 99 -> 2 digits (included)
        // 100 -> 3 digits (excluded)
        // -9 -> 2 digits ('-' and '9', included)
        // -10 -> 3 digits ('-', '1', '0', excluded)
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(99, 100, -9, -10));
        int k = 4;
        // 99 + (-9) = 90
        assertEquals(90, ADD_ELEMENTS.add_elements(arr, k));
    }
}