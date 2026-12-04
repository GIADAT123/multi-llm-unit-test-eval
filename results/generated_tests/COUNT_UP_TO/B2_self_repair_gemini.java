package humaneval;

import humaneval.correct.COUNT_UP_TO;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class COUNT_UP_TOTest {

    @Test
    public void testCountUpToZero() {
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = COUNT_UP_TO.count_up_to(0);
        assertEquals(expected, actual, "For n = 0, primes should be empty");
    }

    @Test
    public void testCountUpToOne() {
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = COUNT_UP_TO.count_up_to(1);
        assertEquals(expected, actual, "For n = 1, primes should be empty");
    }

    @Test
    public void testCountUpToTwo() {
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = COUNT_UP_TO.count_up_to(2);
        assertEquals(expected, actual, "For n = 2, primes strictly less than 2 should be empty");
    }

    @Test
    public void testCountUpToFive() {
        List<Integer> expected = List.of(2, 3);
        List<Integer> actual = COUNT_UP_TO.count_up_to(5);
        assertEquals(expected, actual, "For n = 5, primes should be [2, 3]");
    }

    @Test
    public void testCountUpToEleven() {
        List<Integer> expected = List.of(2, 3, 5, 7);
        List<Integer> actual = COUNT_UP_TO.count_up_to(11);
        assertEquals(expected, actual, "For n = 11, primes should be [2, 3, 5, 7]");
    }

    @Test
    public void testCountUpToEighteen() {
        List<Integer> expected = List.of(2, 3, 5, 7, 11, 13, 17);
        List<Integer> actual = COUNT_UP_TO.count_up_to(18);
        assertEquals(expected, actual, "For n = 18, primes should be [2, 3, 5, 7, 11, 13, 17]");
    }

    @Test
    public void testCountUpToTwenty() {
        List<Integer> expected = List.of(2, 3, 5, 7, 11, 13, 17, 19);
        List<Integer> actual = COUNT_UP_TO.count_up_to(20);
        assertEquals(expected, actual, "For n = 20, primes should be [2, 3, 5, 7, 11, 13, 17, 19]");
    }

    @Test
    public void testCountUpToNegative() {
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = COUNT_UP_TO.count_up_to(-5);
        assertEquals(expected, actual, "For negative n, primes should be empty");
    }
}