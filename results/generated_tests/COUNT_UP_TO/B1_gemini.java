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
        assertEquals(expected, actual, "For n = 0, should return an empty list");
    }

    @Test
    public void testCountUpToOne() {
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = COUNT_UP_TO.count_up_to(1);
        assertEquals(expected, actual, "For n = 1, should return an empty list");
    }

    @Test
    public void testCountUpToTwo() {
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = COUNT_UP_TO.count_up_to(2);
        assertEquals(expected, actual, "For n = 2, should return an empty list because primes must be strictly less than n");
    }

    @Test
    public void testCountUpToThree() {
        List<Integer> expected = List.of(2);
        List<Integer> actual = COUNT_UP_TO.count_up_to(3);
        assertEquals(expected, actual, "For n = 3, primes less than 3 should be [2]");
    }

    @Test
    public void testCountUpToFive() {
        List<Integer> expected = List.of(2, 3);
        List<Integer> actual = COUNT_UP_TO.count_up_to(5);
        assertEquals(expected, actual, "For n = 5, primes less than 5 should be [2, 3]");
    }

    @Test
    public void testCountUpToEleven() {
        List<Integer> expected = List.of(2, 3, 5, 7);
        List<Integer> actual = COUNT_UP_TO.count_up_to(11);
        assertEquals(expected, actual, "For n = 11, primes less than 11 should be [2, 3, 5, 7]");
    }

    @Test
    public void testCountUpToEighteen() {
        List<Integer> expected = List.of(2, 3, 5, 7, 11, 13, 17);
        List<Integer> actual = COUNT_UP_TO.count_up_to(18);
        assertEquals(expected, actual, "For n = 18, primes less than 18 should be [2, 3, 5, 7, 11, 13, 17]");
    }

    @Test
    public void testCountUpToTwenty() {
        List<Integer> expected = List.of(2, 3, 5, 7, 11, 13, 17, 19);
        List<Integer> actual = COUNT_UP_TO.count_up_to(20);
        assertEquals(expected, actual, "For n = 20, primes less than 20 should be [2, 3, 5, 7, 11, 13, 17, 19]");
    }

    @Test
    public void testCountUpToNegative() {
        List<Integer> expected = Collections.emptyList();
        List<Integer> actual = COUNT_UP_TO.count_up_to(-5);
        assertEquals(expected, actual, "For negative numbers, should return an empty list");
    }
}