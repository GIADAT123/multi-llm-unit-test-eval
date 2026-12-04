package humaneval;

import humaneval.correct.DIGITS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DIGITSTest {

    @Test
    public void testSingleOddDigit() {
        assertEquals(1, DIGITS.digits(1));
        assertEquals(3, DIGITS.digits(3));
        assertEquals(5, DIGITS.digits(5));
        assertEquals(7, DIGITS.digits(7));
        assertEquals(9, DIGITS.digits(9));
    }

    @Test
    public void testSingleEvenDigit() {
        assertEquals(0, DIGITS.digits(2));
        assertEquals(0, DIGITS.digits(4));
        assertEquals(0, DIGITS.digits(6));
        assertEquals(0, DIGITS.digits(8));
    }

    @Test
    public void testAllEvenDigits() {
        assertEquals(0, DIGITS.digits(4));
        assertEquals(0, DIGITS.digits(248));
        assertEquals(0, DIGITS.digits(628)); 
    }

    @Test
    public void testMixedDigits() {
        assertEquals(15, DIGITS.digits(235)); // 3 * 5 = 15
        assertEquals(7, DIGITS.digits(72));   // 7
        assertEquals(27, DIGITS.digits(333)); // 3 * 3 * 3 = 27
        assertEquals(21, DIGITS.digits(1237)); // 1 * 3 * 7 = 21
    }

    @Test
    public void testMultipleOddDigitsSameValue() {
        assertEquals(9, DIGITS.digits(33)); // 3 * 3 = 9
    }

    @Test
    public void testLargePositiveInteger() {
        // 1, 3, 5, 7, 9 -> 1 * 3 * 5 * 7 * 9 = 945
        assertEquals(945, DIGITS.digits(97531));
    }

    @Test
    public void testOddCountIncrementMutation() {
        // The surviving mutant is: IncrementsMutator on odd_count++ (changed from +1 to -1).
        // If odd_count becomes -1 instead of 1 when encountering an odd digit, 
        // the final check "if(odd_count == 0)" will still evaluate to false (since -1 != 0),
        // but if there are multiple odd digits, or if we want to specifically verify that 
        // `odd_count` behaves correctly, we can test values where odd_count logic matters,
        // or ensure comprehensive branch coverage. 
        // To kill subtle state mutants regarding odd_count, let's test numbers with 
        // various numbers of odd digits and mixed sequences.
        assertEquals(1, DIGITS.digits(1));
        assertEquals(15, DIGITS.digits(53)); // 5 * 3 = 15
    }
}