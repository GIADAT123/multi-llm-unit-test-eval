package humaneval;

import humaneval.correct.SIMPLIFY;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SIMPLIFYTest {

    @Test
    public void testSimplifyExample1() {
        // "1/5" * "5/1" = 5 / 5 = 1.0 (whole number) -> True
        assertTrue(SIMPLIFY.simplify("1/5", "5/1"));
    }

    @Test
    public void testSimplifyExample2() {
        // "1/6" * "2/1" = 2 / 6 = 0.333... (not a whole number) -> False
        assertFalse(SIMPLIFY.simplify("1/6", "2/1"));
    }

    @Test
    public void testSimplifyExample3() {
        // "7/10" * "10/2" = 70 / 20 = 3.5 (not a whole number) -> False
        assertFalse(SIMPLIFY.simplify("7/10", "10/2"));
    }

    @Test
    public void testResultIsWholeNumberIntegerDivision() {
        // "4/2" * "3/1" = 12 / 2 = 6 (whole number) -> True
        assertTrue(SIMPLIFY.simplify("4/2", "3/1"));
    }

    @Test
    public void testResultIsNumeratorEqualsDenominator() {
        // "3/4" * "4/3" = 12 / 12 = 1 (whole number) -> True
        assertTrue(SIMPLIFY.simplify("3/4", "4/3"));
    }

    @Test
    public void testFractionMultiplicationResultingInNonWhole() {
        // "2/3" * "3/4" = 6 / 12 = 0.5 (not whole) -> False
        assertFalse(SIMPLIFY.simplify("2/3", "3/4"));
    }

    @Test
    public void testLargeNumbers() {
        // "100/1" * "1/100" = 100 / 100 = 1 -> True
        assertTrue(SIMPLIFY.simplify("100/1", "1/100"));
    }

    @Test
    public void testNumeratorDivisibleByDenominatorResultingInZero() {
        // "0/5" * "5/1" -> Note: problem states "positive whole numbers", 
        // but let's test a case where numerator ends up being 0 if allowed:
        // 0 * 5 / 5 = 0 (whole number) -> True
        assertTrue(SIMPLIFY.simplify("0/5", "5/1"));
    }
}