package humaneval;

import humaneval.correct.COUNT_UP_TO;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class COUNT_UP_TOTest {

    @Test
    void returnsPrimesLessThanInput() {
        assertEquals(Arrays.asList(2, 3), COUNT_UP_TO.count_up_to(5));
        assertEquals(Arrays.asList(2, 3, 5, 7), COUNT_UP_TO.count_up_to(11));
        assertEquals(Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19),
                COUNT_UP_TO.count_up_to(20));
        assertEquals(Arrays.asList(2, 3, 5, 7, 11, 13, 17),
                COUNT_UP_TO.count_up_to(18));
    }

    @Test
    void returnsEmptyListAtAndBelowSmallestPrime() {
        assertEquals(Collections.emptyList(), COUNT_UP_TO.count_up_to(0));
        assertEquals(Collections.emptyList(), COUNT_UP_TO.count_up_to(1));
        assertEquals(Collections.emptyList(), COUNT_UP_TO.count_up_to(2));
    }

    @Test
    void excludesInputWhenItIsPrime() {
        // count_up_to(7) should return primes strictly less than 7, which are [2, 3, 5]
        assertEquals(Arrays.asList(2, 3, 5), COUNT_UP_TO.count_up_to(7));
    }

    @Test
    void handlesCompositeBoundaries() {
        // count_up_to(9) should return primes strictly less than 9, which are [2, 3, 5, 7]
        assertEquals(Arrays.asList(2, 3, 5, 7), COUNT_UP_TO.count_up_to(9));
        assertEquals(Arrays.asList(2, 3, 5, 7), COUNT_UP_TO.count_up_to(10));
    }

    @Test
    void negativeInputReturnsEmptyList() {
        assertEquals(Collections.emptyList(), COUNT_UP_TO.count_up_to(-5));
    }
}