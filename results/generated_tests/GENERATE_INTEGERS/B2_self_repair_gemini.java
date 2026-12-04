package humaneval;

import humaneval.correct.GENERATE_INTEGERS;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class GENERATE_INTEGERSTest {

    @Test
    public void testNormalRangeAscending() {
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 4, 6, 8));
        ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(2, 8);
        assertEquals(expected, actual);
    }

    @Test
    public void testNormalRangeDescending() {
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 4, 6, 8));
        ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(8, 2);
        assertEquals(expected, actual);
    }

    @Test
    public void testNoEvenDigitsInRange() {
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(10, 14);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleEvenNumberRange() {
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(4));
        ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(4, 4);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleOddNumberRange() {
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(3, 3);
        assertEquals(expected, actual);
    }

    @Test
    public void testUpperLimitRestriction() {
        // Upper is capped at 8 by Math.min(8, Math.max(a, b))
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(6, 8));
        ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(5, 12);
        assertEquals(expected, actual);
    }

    @Test
    public void testLowerLimitRestriction() {
        // Lower is capped at 2 by Math.max(2, Math.min(a, b))
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(2, 4));
        ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(-3, 5);
        assertEquals(expected, actual);
    }

    @Test
    public void testSubZeroRangeBothInputs() {
        // Both negative inputs, bounded by [2, 8] resulting in empty list
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = GENERATE_INTEGERS.generate_integers(-10, -2);
        assertEquals(expected, actual);
    }
}