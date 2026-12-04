package humaneval;

import humaneval.correct.MAKE_A_PILE;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MAKE_A_PILETest {
    @Test
        public void test_gemini_0() {
            // Example: make_a_pile(3) -> [3, 5, 7]
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(3, 5, 7));
            ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(3);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            // n = 1 -> [1]
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1));
            ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(1);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            // n = 4 -> [4, 6, 8, 10]
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(4, 6, 8, 10));
            ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(4);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            // n = 5 -> [5, 7, 9, 11, 13]
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(5, 7, 9, 11, 13));
            ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(5);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            // n = 6 -> [6, 8, 10, 12, 14, 16]
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(6, 8, 10, 12, 14, 16));
            ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(6);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            // Specification says "Given a positive integer n", but checking behavior for 0
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(0);
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            // Specification says "Given a positive integer n", checking behavior for negative numbers
            ArrayList<Integer> expected = new ArrayList<>();
            ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(-3);
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(Arrays.asList(3, 5, 7), MAKE_A_PILE.make_a_pile(3));
        }

    @Test
        void test_openai_1() {
            assertEquals(Arrays.asList(4, 6, 8, 10), MAKE_A_PILE.make_a_pile(4));
        }

    @Test
        void test_openai_2() {
            assertEquals(Arrays.asList(1), MAKE_A_PILE.make_a_pile(1));
        }

    @Test
        void test_openai_3() {
            assertEquals(Arrays.asList(2, 4), MAKE_A_PILE.make_a_pile(2));
        }

    @Test
        void test_openai_4() {
            assertEquals(new ArrayList<Integer>(), MAKE_A_PILE.make_a_pile(0));
        }

    @Test
        void test_openai_5() {
            assertEquals(new ArrayList<Integer>(), MAKE_A_PILE.make_a_pile(-3));
        }

    @Test
        void test_openai_6() {
            int n = 7;
            ArrayList<Integer> pile = MAKE_A_PILE.make_a_pile(n);
    
            assertEquals(n, pile.size());
            assertEquals(n, pile.get(0));
            for (int i = 1; i < pile.size(); i++) {
                assertEquals(pile.get(i - 1) + 2, pile.get(i));
            }
        }
}
