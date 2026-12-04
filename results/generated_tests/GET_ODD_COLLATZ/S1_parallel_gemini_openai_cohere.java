package humaneval;

import humaneval.correct.GET_ODD_COLLATZ;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GET_ODD_COLLATZTest {
    @Test
        public void test_gemini_0() {
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1));
            ArrayList<Integer> actual = GET_ODD_COLLATZ.get_odd_collatz(1);
            assertEquals(expected, actual, "Collatz(1) should return [1]");
        }

    @Test
        public void test_gemini_1() {
            // Collatz sequence for 5: [5, 16, 8, 4, 2, 1], odd numbers: 1, 5 -> sorted: [1, 5]
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 5));
            ArrayList<Integer> actual = GET_ODD_COLLATZ.get_odd_collatz(5);
            assertEquals(expected, actual, "Collatz(5) should return [1, 5]");
        }

    @Test
        public void test_gemini_2() {
            // Collatz sequence for 6: [6, 3, 10, 5, 16, 8, 4, 2, 1], odd numbers: 3, 5, 1 -> sorted: [1, 3, 5]
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 3, 5));
            ArrayList<Integer> actual = GET_ODD_COLLATZ.get_odd_collatz(6);
            assertEquals(expected, actual, "Collatz(6) should return [1, 3, 5]");
        }

    @Test
        public void test_gemini_3() {
            // Collatz sequence for 3: [3, 10, 5, 16, 8, 4, 2, 1], odd numbers: 3, 5, 1 -> sorted: [1, 3, 5]
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 3, 5));
            ArrayList<Integer> actual = GET_ODD_COLLATZ.get_odd_collatz(3);
            assertEquals(expected, actual, "Collatz(3) should return [1, 3, 5]");
        }

    @Test
        void test_openai_0() {
            assertEquals(new ArrayList<>(Collections.singletonList(1)),
                    GET_ODD_COLLATZ.get_odd_collatz(1));
        }

    @Test
        void test_openai_1() {
            assertEquals(new ArrayList<>(Arrays.asList(1, 5)),
                    GET_ODD_COLLATZ.get_odd_collatz(5));
        }

    @Test
        void test_openai_4() {
            assertEquals(new ArrayList<>(Collections.singletonList(1)),
                    GET_ODD_COLLATZ.get_odd_collatz(8));
        }

    @Test
        void test_openai_6() {
            assertEquals(new ArrayList<>(Arrays.asList(1, 5)),
                    GET_ODD_COLLATZ.get_odd_collatz(10));
        }

    @Test
        void test_openai_7() {
            assertEquals(new ArrayList<>(), GET_ODD_COLLATZ.get_odd_collatz(0));
        }

    @Test
        void test_openai_8() {
            assertEquals(new ArrayList<>(), GET_ODD_COLLATZ.get_odd_collatz(-5));
        }
}
