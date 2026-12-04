package humaneval;

import humaneval.correct.SOLUTION;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SOLUTIONTest {

    @Test
    public void testSolution() {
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