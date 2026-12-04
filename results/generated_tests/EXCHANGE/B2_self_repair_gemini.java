package humaneval;

import humaneval.correct.EXCHANGE;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class EXCHANGETest {

    @Test
    void testExample1() {
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    void testExample2() {
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(1, 5, 3, 4));
        assertEquals("NO", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    void testLst1AlreadyAllEven() {
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(2, 4, 6));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(1, 3, 5));
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    void testLst1AllOddAndLst2HasEnoughEven() {
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3, 5));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2, 4, 6, 8));
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    void testLst1AllOddAndLst2NotEnoughEven() {
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3, 5));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2, 4));
        assertEquals("NO", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    void testExactMatchOfEvenToOdd() {
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2, 4));
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    void testWithNegativeNumbers() {
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(-1, -3, 2));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(-2, -4, 5));
        // lst1 has 2 odds (-1, -3), lst2 has 2 evens (-2, -4)
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    void testSingleElementListsYes() {
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2));
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    void testSingleElementListsNo() {
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(3));
        assertEquals("NO", EXCHANGE.exchange(lst1, lst2));
    }
}