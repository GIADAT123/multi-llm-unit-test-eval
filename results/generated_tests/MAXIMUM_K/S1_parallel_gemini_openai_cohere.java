package humaneval;

import humaneval.correct.MAXIMUM_K;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MAXIMUM_KTest {
    @Test
        public void test_gemini_0() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-3, -4, 5));
            int k = 3;
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(-4, -3, 5));
            ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(4, -4, 4));
            int k = 2;
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(4, 4));
            ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-3, 2, 1, 2, -1, -2, 1));
            int k = 1;
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2));
            ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
            int k = 0;
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 1, 2));
            int k = 3;
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2, 3));
            ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(42));
            int k = 1;
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(42));
            ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-10, -2, -50, -1));
            int k = 2;
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(-2, -1));
            ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_7() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 5, 5, 1, 2));
            int k = 3;
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(5, 5, 5));
            ArrayList<Integer> actual = MAXIMUM_K.maximum_k(arr, k);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(list(-4, -3, 5),
                    MAXIMUM_K.maximum_k(list(-3, -4, 5), 3));
        }

    @Test
        void test_openai_1() {
            assertEquals(list(4, 4),
                    MAXIMUM_K.maximum_k(list(4, -4, 4), 2));
            assertEquals(list(1, 2, 2),
                    MAXIMUM_K.maximum_k(list(-3, 2, 1, 2, -1, -2, 1), 3));
        }

    @Test
        void test_openai_2() {
            assertEquals(list(2),
                    MAXIMUM_K.maximum_k(list(-3, 2, 1, 2, -1, -2, 1), 1));
        }

    @Test
        void test_openai_3() {
            assertEquals(list(),
                    MAXIMUM_K.maximum_k(list(3, -1, 2), 0));
        }

    @Test
        void test_openai_4() {
            assertEquals(list(-7), MAXIMUM_K.maximum_k(list(-7), 1));
            assertEquals(list(), MAXIMUM_K.maximum_k(list(8), 0));
        }

    @Test
        void test_openai_5() {
            assertEquals(list(-5, -5, -2),
                    MAXIMUM_K.maximum_k(list(-5, -2, -5, -9), 3));
        }

    @Test
        void test_openai_6() {
            assertEquals(list(2, 4, 6),
                    MAXIMUM_K.maximum_k(list(1, 2, 4, 6), 3));
            assertEquals(list(2, 4, 6),
                    MAXIMUM_K.maximum_k(list(6, 4, 2, 1), 3));
        }

    @Test
        void test_openai_7() {
            assertEquals(list(-1000, 1000),
                    MAXIMUM_K.maximum_k(list(1000, -1000), 2));
            assertEquals(list(999, 1000),
                    MAXIMUM_K.maximum_k(list(-1000, 999, 1000), 2));
        }

    @Test
        void test_openai_8() {
            ArrayList<Integer> result = MAXIMUM_K.maximum_k(list(7, 1, 5, 3), 2);
    
            assertEquals(2, result.size());
            assertEquals(list(5, 7), result);
        }

    @Test
        void test_openai_9() {
            assertEquals(list(), MAXIMUM_K.maximum_k(new ArrayList<>(), 0));
        }

    @Test
        void test_openai_10() {
            // The specification only defines non-null arrays with length from 1 to 1000.
            assertThrows(NullPointerException.class,
                    () -> MAXIMUM_K.maximum_k(null, 0));
        }

    @Test
        public void test_cohere_0() {
            ArrayList<Integer> arr1 = new ArrayList<>(Arrays.asList(-3, -4, 5));
            int k1 = 3;
            ArrayList<Integer> expected1 = new ArrayList<>(Arrays.asList(-4, -3, 5));
            ArrayList<Integer> actual1 = MAXIMUM_K.maximum_k(arr1, k1);
            assertEquals(expected1, actual1);
        }

    @Test
        public void test_cohere_1() {
            ArrayList<Integer> arr2 = new ArrayList<>(Arrays.asList(4, -4, 4));
            int k2 = 2;
            ArrayList<Integer> expected2 = new ArrayList<>(Arrays.asList(4, 4));
            ArrayList<Integer> actual2 = MAXIMUM_K.maximum_k(arr2, k2);
            assertEquals(expected2, actual2);
        }

    @Test
        public void test_cohere_2() {
            ArrayList<Integer> arr3 = new ArrayList<>(Arrays.asList(2));
            int k3 = 1;
            ArrayList<Integer> expected3 = new ArrayList<>(Arrays.asList(2));
            ArrayList<Integer> actual3 = MAXIMUM_K.maximum_k(arr3, k3);
            assertEquals(expected3, actual3);
        }

    @Test
        public void test_cohere_3() {
            ArrayList<Integer> arr4 = new ArrayList<>(Arrays.asList(-3, 2, 1, 2, -1, -2, 1));
            int k4 = 1;
            ArrayList<Integer> expected4 = new ArrayList<>(Arrays.asList(2));
            ArrayList<Integer> actual4 = MAXIMUM_K.maximum_k(arr4, k4);
            assertEquals(expected4, actual4);
        }

    @Test
        public void test_cohere_4() {
            ArrayList<Integer> arr5 = new ArrayList<>();
            int k5 = 0;
            ArrayList<Integer> expected5 = new ArrayList<>();
            ArrayList<Integer> actual5 = MAXIMUM_K.maximum_k(arr5, k5);
            assertEquals(expected5, actual5);
        }

    @Test
        public void test_cohere_5() {
            ArrayList<Integer> arr6 = null;
            int k6 = 0;
            ArrayList<Integer> expected6 = new ArrayList<>();
            ArrayList<Integer> actual6 = MAXIMUM_K.maximum_k(arr6, k6);
            assertEquals(expected6, actual6);
        }

    @Test
        public void test_cohere_6() {
            ArrayList<Integer> arr7 = new ArrayList<>();
            for (int i = 0; i < 1000; i++) {
                arr7.add(i);
            }
            int k7 = 1000;
            ArrayList<Integer> expected7 = new ArrayList<>();
            for (int i = 999; i >= 0; i--) {
                expected7.add(i);
            }
            ArrayList<Integer> actual7 = MAXIMUM_K.maximum_k(arr7, k7);
            assertEquals(expected7, actual7);
        }
}
