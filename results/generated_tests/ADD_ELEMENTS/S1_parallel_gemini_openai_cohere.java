package humaneval;

import humaneval.correct.ADD_ELEMENTS;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ADD_ELEMENTSTest {
    @Test
        public void test_gemini_0() {
            // Example: arr = [111,21,3,4000,5,6,7,8,9], k = 4
            // First k (4) elements: 111 (3 digits, ignored), 21 (2 digits, included), 3 (1 digit, included), 4000 (4 digits, ignored)
            // Sum: 21 + 3 = 24
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(111, 21, 3, 4000, 5, 6, 7, 8, 9));
            int k = 4;
            assertEquals(24, ADD_ELEMENTS.add_elements(arr, k));
        }

    @Test
        public void test_gemini_1() {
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
        public void test_gemini_2() {
            // Constraint: 1 <= len(arr) <= 100, 1 <= k <= len(arr)
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(42));
            int k = 1;
            // 42 has 2 digits -> included
            assertEquals(42, ADD_ELEMENTS.add_elements(arr, k));
        }

    @Test
        public void test_gemini_3() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(100, 2000, 34567));
            int k = 3;
            // All elements have more than 2 digits
            assertEquals(0, ADD_ELEMENTS.add_elements(arr, k));
        }

    @Test
        public void test_gemini_4() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 22, 333, 4));
            int k = 4;
            // Elements considered: 1 (len 1), 22 (len 2), 333 (len 3, ignored), 4 (len 1)
            // Sum: 1 + 22 + 4 = 27
            assertEquals(27, ADD_ELEMENTS.add_elements(arr, k));
        }

    @Test
        public void test_gemini_5() {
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

    @Test
        void test_openai_0() {
            assertEquals(24, ADD_ELEMENTS.add_elements(
                    list(111, 21, 3, 4000, 5, 6, 7, 8, 9), 4));
        }

    @Test
        void test_openai_1() {
            assertEquals(9, ADD_ELEMENTS.add_elements(list(0, 1, 8), 3));
        }

    @Test
        void test_openai_2() {
            assertEquals(198, ADD_ELEMENTS.add_elements(list(99, 99), 2));
        }

    @Test
        void test_openai_3() {
            assertEquals(-9, ADD_ELEMENTS.add_elements(list(-9), 1));
        }

    @Test
        void test_openai_4() {
            assertEquals(0, ADD_ELEMENTS.add_elements(list(-10), 1));
        }

    @Test
        void test_openai_5() {
            assertEquals(3, ADD_ELEMENTS.add_elements(list(1, 2, 1000, 4), 2));
        }

    @Test
        void test_openai_6() {
            assertEquals(0, ADD_ELEMENTS.add_elements(list(100, 2, 3), 1));
        }

    @Test
        void test_openai_7() {
            assertEquals(15, ADD_ELEMENTS.add_elements(list(1, 2, 3, 4, 5), 5));
        }

    @Test
        void test_openai_8() {
            assertEquals(0, ADD_ELEMENTS.add_elements(list(100, -100, 1000), 3));
        }

    @Test
        void test_openai_9() {
            assertEquals(42, ADD_ELEMENTS.add_elements(list(42), 1));
        }
}
