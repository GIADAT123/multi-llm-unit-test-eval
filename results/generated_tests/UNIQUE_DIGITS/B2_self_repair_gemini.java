package humaneval;

import humaneval.correct.UNIQUE_DIGITS;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class UNIQUE_DIGITSTest {

    @Test
    public void testExample1() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(15, 33, 1422, 1));
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 15, 33));
        ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testExample2() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(152, 323, 1422, 10));
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testAllOddDigitsSorted() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(75, 13, 9, 31));
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(9, 13, 31, 75));
        ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleDigitNumbers() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(2, 4, 6, 8, 0, 1, 3, 5, 7, 9));
        // Note: 0 is not > 0, so the loop wouldn't enter for 0, but 0 has an even digit anyway.
        // Let's test with strictly positive single digits.
        ArrayList<Integer> inputPositive = new ArrayList<>(Arrays.asList(2, 4, 1, 3, 5));
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 3, 5));
        ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(inputPositive);
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyList() {
        ArrayList<Integer> input = new ArrayList<>();
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testNumberWithAllEvenDigits() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(246, 88, 2));
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
        assertEquals(expected, actual);
    }

    @Test
    public void testNumberWithMixedEvenAndOddDigits() {
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(123, 354, 789, 555));
        // 123 -> contains 2 (even) -> excluded
        // 354 -> contains 4 (even) -> excluded
        // 789 -> contains 8 (even) -> excluded
        // 555 -> all odd -> included
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(555));
        ArrayList<Integer> actual = UNIQUE_DIGITS.unique_digits(input);
        assertEquals(expected, actual);
    }
}