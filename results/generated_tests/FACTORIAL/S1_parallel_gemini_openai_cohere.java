package humaneval;

import humaneval.correct.FACTORIAL;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FACTORIALTest {
    @Test
        public void test_gemini_0() {
            // Example: f(5) == [1, 2, 6, 24, 15]
            // i = 1 (odd): sum(1..1) = 1
            // i = 2 (even): fact(2) = 1 * 2 = 2
            // i = 3 (odd): sum(1..3) = 1 + 2 + 3 = 6
            // i = 4 (even): fact(4) = 1 * 2 * 3 * 4 = 24
            // i = 5 (odd): sum(1..5) = 1 + 2 + 3 + 4 + 5 = 15
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2, 6, 24, 15));
            ArrayList<Integer> actual = FACTORIAL.factorial(5);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            // n = 1 -> [1]
            // i = 1 (odd): sum(1..1) = 1
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1));
            ArrayList<Integer> actual = FACTORIAL.factorial(1);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            // n = 0 -> loop doesn't run, returns empty list
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = FACTORIAL.factorial(0);
            assertEquals(expected, actual);
        }
    
        @Test
        public void testNegativeInput() {
            // n = -5 -> loop doesn't run, returns empty list
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = FACTORIAL.factorial(-5);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            // n = 6
            // i = 1: sum(1) = 1
            // i = 2: fact(2) = 2
            // i = 3: sum(1..3) = 6
            // i = 4: fact(4) = 24
            // i = 5: sum(1..5) = 15
            // i = 6: fact(6) = 720
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2, 6, 24, 15, 720));
            ArrayList<Integer> actual = FACTORIAL.factorial(6);
            assertEquals(expected, actual);
            assertEquals(6, actual.size());
        }

    @Test
        void test_openai_0() {
            assertEquals(Arrays.asList(1, 2, 6, 24, 15), FACTORIAL.factorial(5));
        }

    @Test
        void test_openai_1() {
            assertEquals(Arrays.asList(1), FACTORIAL.factorial(1));
            assertEquals(Arrays.asList(1, 2), FACTORIAL.factorial(2));
        }

    @Test
        void test_openai_2() {
            assertEquals(
                    Arrays.asList(1, 2, 6, 24, 15, 720, 28, 40320),
                    FACTORIAL.factorial(8)
            );
        }

    @Test
        void test_openai_3() {
            assertEquals(new ArrayList<>(), FACTORIAL.factorial(0));
        }

    @Test
        void test_openai_4() {
            assertEquals(new ArrayList<>(), FACTORIAL.factorial(-3));
        }

    @Test
        void test_openai_5() {
            ArrayList<Integer> first = FACTORIAL.factorial(2);
            ArrayList<Integer> second = FACTORIAL.factorial(2);
    
            assertNotSame(first, second);
            first.add(99);
            assertEquals(Arrays.asList(1, 2), second);
        }
}
