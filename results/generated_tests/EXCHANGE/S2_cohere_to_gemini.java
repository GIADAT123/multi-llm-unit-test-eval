package humaneval;

import humaneval.correct.EXCHANGE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

public class EXCHANGETest {

    @Test
    public void testExchange() {
        // Normal case: Even number of odd elements in lst1, enough even elements in lst2
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3, 5, 7));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2, 4, 6, 8));
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    public void testExchangeWithOdds() {
        // Normal case: Odd number of odd elements in lst1, but enough even elements in lst2
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2, 4, 6, 8, 10));
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    public void testExchangeWithEven() {
        // Normal case: All elements in lst1 are even
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(2, 4, 6, 8));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(1, 3, 5, 7));
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    public void testExchangeWithInsufficientEvens() {
        // Edge case: Not enough even elements in lst2 to cover odd elements in lst1
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3, 5, 7));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2, 4, 6));
        assertEquals("NO", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    public void testExchangeWithNegativeNumbers() {
        // Edge case: Negative numbers in both lists
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(-1, -3, -5, -7));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(-2, -4, -6, -8));
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    public void testExchangeWithBoundaryValues() {
        // Boundary value case: lst1 and lst2 have the same number of elements, all odd in lst1
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3, 5, 7, 9));
        ArrayList<Integer> lst2 = new ArrayList<>(Arrays.asList(2, 4, 6, 8, 10));
        assertEquals("YES", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    public void testExchangeWithEmptyLst2() {
        // Edge case: lst2 is empty
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3, 5, 7));
        ArrayList<Integer> lst2 = new ArrayList<>();
        assertEquals("NO", EXCHANGE.exchange(lst1, lst2));
    }

    @Test
    public void testExchangeWithNullLst2() {
        // Edge case: lst2 is null
        ArrayList<Integer> lst1 = new ArrayList<>(Arrays.asList(1, 3, 5, 7));
        ArrayList<Integer> lst2 = null;
        assertThrows(NullPointerException.class, () -> EXCHANGE.exchange(lst1, lst2));
    }
}