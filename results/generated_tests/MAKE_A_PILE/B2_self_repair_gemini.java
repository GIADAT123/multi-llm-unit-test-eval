package humaneval;

import humaneval.correct.MAKE_A_PILE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

public class MAKE_A_PILETest {

    @Test
    public void testExampleFromPrompt() {
        // Example: make_a_pile(3) -> [3, 5, 7]
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(3, 5, 7));
        ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(3);
        assertEquals(expected, actual);
    }

    @Test
    public void testSmallestPositiveInteger() {
        // n = 1 -> [1]
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1));
        ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(1);
        assertEquals(expected, actual);
    }

    @Test
    public void testEvenNumber() {
        // n = 4 -> [4, 6, 8, 10]
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(4, 6, 8, 10));
        ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(4);
        assertEquals(expected, actual);
    }

    @Test
    public void testLargerOddNumber() {
        // n = 5 -> [5, 7, 9, 11, 13]
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(5, 7, 9, 11, 13));
        ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(5);
        assertEquals(expected, actual);
    }

    @Test
    public void testLargerEvenNumber() {
        // n = 6 -> [6, 8, 10, 12, 14, 16]
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(6, 8, 10, 12, 14, 16));
        ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(6);
        assertEquals(expected, actual);
    }

    @Test
    public void testZeroInput() {
        // Specification says "Given a positive integer n", but checking behavior for 0
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(0);
        assertEquals(expected, actual);
    }

    @Test
    public void testNegativeInput() {
        // Specification says "Given a positive integer n", checking behavior for negative numbers
        ArrayList<Integer> expected = new ArrayList<>();
        ArrayList<Integer> actual = MAKE_A_PILE.make_a_pile(-3);
        assertEquals(expected, actual);
    }
}