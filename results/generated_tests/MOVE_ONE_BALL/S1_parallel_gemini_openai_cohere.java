package humaneval;

import humaneval.correct.MOVE_ONE_BALL;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MOVE_ONE_BALLTest {
    @Test
        public void test_gemini_0() {
            ArrayList<Integer> arr = new ArrayList<>();
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "An empty array should return true");
        }

    @Test
        public void test_gemini_1() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5));
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "A single-element array should return true");
        }

    @Test
        public void test_gemini_2() {
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "An already sorted array should return true");
        }

    @Test
        public void test_gemini_3() {
            // [3, 4, 5, 1, 2] is a sorted array [1, 2, 3, 4, 5] shifted right
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(3, 4, 5, 1, 2));
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "An array that can be sorted by right shifts should return true");
        }

    @Test
        public void test_gemini_4() {
            // [1, 3, 2, 4, 5] cannot be sorted by right shifts
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 3, 2, 4, 5));
            assertFalse(MOVE_ONE_BALL.move_one_ball(arr), "An array that cannot be sorted by right shifts should return false");
        }

    @Test
        public void test_gemini_5() {
            // [5, 4, 3, 2, 1] cannot be sorted by right shifts
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5, 4, 3, 2, 1));
            assertFalse(MOVE_ONE_BALL.move_one_ball(arr), "A reverse sorted array of size > 1 should return false");
        }

    @Test
        public void test_gemini_6() {
            // [-3, -1, 0, 2] shifted -> [-1, 0, 2, -3]
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(-1, 0, 2, -3));
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "Shifted array with negative numbers should return true");
        }

    @Test
        public void test_gemini_7() {
            // [2, 2, 1, 2] -> sorted is [1, 2, 2, 2], min is 1 at index 2
            ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(2, 2, 1, 2));
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr), "Array with duplicates that forms a valid shift should return true");
        }

    @Test
        void test_openai_0() {
            assertTrue(MOVE_ONE_BALL.move_one_ball(new ArrayList<>()));
        }

    @Test
        void test_openai_1() {
            assertTrue(MOVE_ONE_BALL.move_one_ball(list(1, 2, 3, 4)));
        }

    @Test
        void test_openai_2() {
            assertTrue(MOVE_ONE_BALL.move_one_ball(list(3, 4, 1, 2)));
            assertTrue(MOVE_ONE_BALL.move_one_ball(list(4, 1, 2, 3)));
            assertTrue(MOVE_ONE_BALL.move_one_ball(list(2, 3, 4, 1)));
        }

    @Test
        void test_openai_3() {
            assertTrue(MOVE_ONE_BALL.move_one_ball(list(7)));
            assertTrue(MOVE_ONE_BALL.move_one_ball(list(2, 2, 2)));
            assertTrue(MOVE_ONE_BALL.move_one_ball(list(1, 2, 1)));
        }

    @Test
        void test_openai_4() {
            assertTrue(MOVE_ONE_BALL.move_one_ball(list(-3, -1, 0, -5)));
            assertFalse(MOVE_ONE_BALL.move_one_ball(list(-2, -5, -3, -4)));
        }

    @Test
        void test_openai_5() {
            assertFalse(MOVE_ONE_BALL.move_one_ball(list(3, 1, 4, 2)));
            assertFalse(MOVE_ONE_BALL.move_one_ball(list(2, 1, 3)));
        }

    @Test
        void test_openai_6() {
            assertTrue(MOVE_ONE_BALL.move_one_ball(list(1, 2, 1)));
            assertFalse(MOVE_ONE_BALL.move_one_ball(list(1, 3, 1, 2)));
        }

    @Test
        void test_openai_7() {
            ArrayList<Integer> input = list(3, 4, 1, 2);
            ArrayList<Integer> original = new ArrayList<>(input);
    
            MOVE_ONE_BALL.move_one_ball(input);
    
            assertEquals(original, input);
        }

    @Test
        void test_openai_8() {
            assertThrows(NullPointerException.class,
                    () -> MOVE_ONE_BALL.move_one_ball(null));
        }

    @Test
        public void test_cohere_0() {
            // Normal case: Array with multiple elements
            ArrayList<Integer> arr1 = new ArrayList<>();
            arr1.add(3);
            arr1.add(1);
            arr1.add(2);
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr1));
    
            // Boundary value: Array with one element
            ArrayList<Integer> arr2 = new ArrayList<>();
            arr2.add(5);
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr2));
    
            // Edge case: Array with duplicate elements
            ArrayList<Integer> arr3 = new ArrayList<>();
            arr3.add(2);
            arr3.add(2);
            arr3.add(1);
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr3));
    
            // Empty array
            ArrayList<Integer> arr4 = new ArrayList<>();
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr4));
    
            // Null input
            ArrayList<Integer> arr5 = null;
            assertThrows(NullPointerException.class, () -> MOVE_ONE_BALL.move_one_ball(arr5));
    
            // Negative numbers
            ArrayList<Integer> arr6 = new ArrayList<>();
            arr6.add(-3);
            arr6.add(-1);
            arr6.add(-2);
            assertTrue(MOVE_ONE_BALL.move_one_ball(arr6));
        }
}
