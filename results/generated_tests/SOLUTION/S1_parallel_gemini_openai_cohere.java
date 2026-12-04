package humaneval;

import humaneval.correct.SOLUTION;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SOLUTIONTest {
    @Test
        public void test_gemini_0() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(5, 8, 7, 1));
            // Even positions (0-indexed): index 0 (value 5, odd), index 2 (value 7, odd)
            // 5 + 7 = 12
            assertEquals(12, SOLUTION.solution(input));
        }

    @Test
        public void test_gemini_1() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(3, 3, 3, 3, 3));
            // Even positions: index 0 (3), index 2 (3), index 4 (3)
            // 3 + 3 + 3 = 9
            assertEquals(9, SOLUTION.solution(input));
        }

    @Test
        public void test_gemini_2() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(30, 13, 24, 321));
            // Even positions: index 0 (30, even), index 2 (24, even)
            // Sum = 0
            assertEquals(0, SOLUTION.solution(input));
        }

    @Test
        public void test_gemini_3() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(5));
            // Even position 0 has 5 (odd)
            assertEquals(5, SOLUTION.solution(input));
        }

    @Test
        public void test_gemini_4() {
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(4));
            // Even position 0 has 4 (even)
            assertEquals(0, SOLUTION.solution(input));
        }

    @Test
        public void test_gemini_5() {
            ArrayList<Integer> input = new ArrayList<>();
            assertEquals(0, SOLUTION.solution(input));
        }

    @Test
        public void test_gemini_6() {
            // -5 is at index 0 (even position, odd value)
            // -3 is at index 2 (even position, odd value)
            // Indices 1 and 3 are ignored
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(-5, 2, -3, 4));
            assertEquals(-8, SOLUTION.solution(input));
        }

    @Test
        public void test_gemini_7() {
            // Index 0: 1 (even pos, odd val) -> count
            // Index 1: 3 (odd pos, ignored)
            // Index 2: 5 (even pos, odd val) -> count
            // Index 3: 7 (odd pos, ignored)
            // Index 4: 9 (even pos, odd val) -> count
            ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9));
            assertEquals(1 + 5 + 9, SOLUTION.solution(input));
        }

    @Test
        void test_openai_0() {
            assertEquals(12, SOLUTION.solution(list(5, 8, 7, 1)));
            assertEquals(9, SOLUTION.solution(list(3, 3, 3, 3, 3)));
            assertEquals(0, SOLUTION.solution(list(30, 13, 24, 321)));
        }

    @Test
        void test_openai_1() {
            assertEquals(5, SOLUTION.solution(list(5)));
            assertEquals(0, SOLUTION.solution(list(4)));
        }

    @Test
        void test_openai_2() {
            assertEquals(0, SOLUTION.solution(list(2, 7, 4, 9)));
        }

    @Test
        void test_openai_3() {
            assertEquals(0, SOLUTION.solution(list(0, 2, 4, 6)));
            assertEquals(10, SOLUTION.solution(list(1, 2, 9, 4)));
        }

    @Test
        void test_openai_4() {
            assertEquals(-4, SOLUTION.solution(list(-3, 5, -1, 7)));
            assertEquals(0, SOLUTION.solution(list(-2, -3, 4, -5)));
        }

    @Test
        void test_openai_5() {
            assertEquals(0, SOLUTION.solution(new ArrayList<>()));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> SOLUTION.solution(null));
        }

    @Test
        public void test_cohere_0() {
            // Normal case
            ArrayList<Integer> list1 = new ArrayList<>();
            list1.add(5);
            list1.add(8);
            list1.add(7);
            list1.add(1);
            assertEquals(12, SOLUTION.solution(list1));
    
            // Edge case: odd length list
            ArrayList<Integer> list2 = new ArrayList<>();
            list2.add(3);
            list2.add(3);
            list2.add(3);
            list2.add(3);
            list2.add(3);
            assertEquals(9, SOLUTION.solution(list2));
    
            // Edge case: all odd elements
            ArrayList<Integer> list3 = new ArrayList<>();
            list3.add(1);
            list3.add(3);
            list3.add(5);
            list3.add(7);
            assertEquals(16, SOLUTION.solution(list3));
    
            // Boundary value: empty list
            ArrayList<Integer> list4 = new ArrayList<>();
            assertEquals(0, SOLUTION.solution(list4));
    
            // Boundary value: list with one element
            ArrayList<Integer> list5 = new ArrayList<>();
            list5.add(5);
            assertEquals(0, SOLUTION.solution(list5));
    
            // Negative numbers
            ArrayList<Integer> list6 = new ArrayList<>();
            list6.add(-3);
            list6.add(8);
            list6.add(-7);
            list6.add(1);
            assertEquals(0, SOLUTION.solution(list6));
        }
}
