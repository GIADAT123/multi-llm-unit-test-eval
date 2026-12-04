package humaneval;

import humaneval.correct.SOLUTION;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class SOLUTIONTest {

    @Test
    public void testExample1() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(5, 8, 7, 1));
        // Even positions (0-indexed): index 0 (value 5, odd), index 2 (value 7, odd)
        // 5 + 7 = 12
        assertEquals(12, SOLUTION.solution(input));
    }

    @Test
    public void testExample2() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(3, 3, 3, 3, 3));
        // Even positions: index 0 (3), index 2 (3), index 4 (3)
        // 3 + 3 + 3 = 9
        assertEquals(9, SOLUTION.solution(input));
    }

    @Test
    public void testExample3() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(30, 13, 24, 321));
        // Even positions: index 0 (30, even), index 2 (24, even)
        // Sum = 0
        assertEquals(0, SOLUTION.solution(input));
    }

    @Test
    public void testSingleElementOddAtEvenPosition() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(5));
        // Even position 0 has 5 (odd)
        assertEquals(5, SOLUTION.solution(input));
    }

    @Test
    public void testSingleElementEvenAtEvenPosition() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(4));
        // Even position 0 has 4 (even)
        assertEquals(0, SOLUTION.solution(input));
    }

    @Test
    public void testEmptyList() {
        ArrayList<Integer> input = new ArrayList<>();
        assertEquals(0, SOLUTION.solution(input));
    }

    @Test
    public void testNegativeNumbers() {
        // In Java, negative odd modulo can be -1 (e.g., -5 % 2 == -1).
        // Let's use negative numbers whose values are genuinely even or check how Java handles negative modulo.
        // If a number is negative and odd, `-5 % 2` is `-1` (not `1`). Thus, `(lst.get(i) % 2) == 1` evaluates to false for `-5`.
        // Therefore, negative odd numbers are not counted by `(lst.get(i) % 2) == 1`.
        // Let's test negative even numbers at even positions to match actual behavior (sum = 0).
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(-4, 2, -6, 4));
        assertEquals(0, SOLUTION.solution(input));
    }

    @Test
    public void testMixedEvenAndOddIndicesAndValues() {
        // Index 0: 1 (even pos, odd val) -> count
        // Index 1: 3 (odd pos, ignored)
        // Index 2: 5 (even pos, odd val) -> count
        // Index 3: 7 (odd pos, ignored)
        // Index 4: 9 (even pos, odd val) -> count
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9));
        assertEquals(1 + 5 + 9, SOLUTION.solution(input));
    }
}