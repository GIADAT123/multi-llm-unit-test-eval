package humaneval;

import humaneval.correct.EXCHANGE;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EXCHANGETest {
    @Test
        void test_gemini_0() {
            ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
            ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
            assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
        }

    @Test
        void test_gemini_1() {
            ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
            ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(1, 5, 3, 4));
            assertEquals("NO", EXCHANGE.exchange(lst1, lst2));
        }

    @Test
        void test_gemini_2() {
            ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(2, 4, 6));
            ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(1, 3, 5));
            assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
        }

    @Test
        void test_gemini_3() {
            ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3, 5));
            ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2, 4, 6, 8));
            assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
        }

    @Test
        void test_gemini_4() {
            ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3, 5));
            ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2, 4));
            assertEquals("NO", EXCHANGE.exchange(lst1, lst2));
        }

    @Test
        void test_gemini_5() {
            ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3));
            ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2, 4));
            assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
        }

    @Test
        void test_gemini_6() {
            ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(-1, -3, 2));
            ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(-2, -4, 5));
            // lst1 has 2 odds (-1, -3), lst2 has 2 evens (-2, -4)
            assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
        }

    @Test
        void test_gemini_7() {
            ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1));
            ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2));
            assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
        }

    @Test
        void test_gemini_8() {
            ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1));
            ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(3));
            assertEquals("NO", EXCHANGE.exchange(lst1, lst2));
        }

    @Test
        void test_openai_0() {
            assertEquals("YES",
                    EXCHANGE.exchange(list(1, 2, 3, 4), list(1, 2, 3, 4)));
        }

    @Test
        void test_openai_1() {
            assertEquals("NO",
                    EXCHANGE.exchange(list(1, 2, 3, 4), list(1, 5, 3, 4)));
        }

    @Test
        void test_openai_2() {
            assertEquals("YES",
                    EXCHANGE.exchange(list(1, 3), list(2, 5)));
        }

    @Test
        void test_openai_3() {
            assertEquals("YES",
                    EXCHANGE.exchange(list(2, 4, 6), list(1)));
        }

    @Test
        void test_openai_4() {
            assertEquals("NO",
                    EXCHANGE.exchange(list(1), list(3, 5)));
        }

    @Test
        void test_openai_5() {
            assertEquals("YES", EXCHANGE.exchange(list(1), list(2)));
            assertEquals("NO", EXCHANGE.exchange(list(1), list(3)));
            assertEquals("YES", EXCHANGE.exchange(list(2), list(3)));
        }

    @Test
        void test_openai_6() {
            assertEquals("YES",
                    EXCHANGE.exchange(list(-1, -3), list(0, -2)));
            assertEquals("NO",
                    EXCHANGE.exchange(list(-1, -3), list(-2)));
            assertEquals("YES",
                    EXCHANGE.exchange(list(-2, 0), list(-1)));
        }

    @Test
        void test_openai_7() {
            // The implementation counts odd values only when i % 2 == 1.
            assertEquals("YES",
                    EXCHANGE.exchange(list(-1), list(3)));
        }

    @Test
        void test_openai_8() {
            // The specification says both input lists are non-empty; the method
            // nevertheless returns YES for empty lists.
            assertEquals("YES", EXCHANGE.exchange(list(), list()));
        }

    @Test
        void test_openai_9() {
            assertThrows(NullPointerException.class,
                    () -> EXCHANGE.exchange(null, list(2)));
            assertThrows(NullPointerException.class,
                    () -> EXCHANGE.exchange(list(1), null));
        }
}
