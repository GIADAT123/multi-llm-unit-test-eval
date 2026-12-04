package humaneval;

import humaneval.correct.EVEN_ODD_COUNT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EVEN_ODD_COUNTTest {

    @Test
    public void testNegativeNumberExample() {
        int[] result = EVEN_ODD_COUNT.even_odd_count(-12);
        assertArrayEquals(new int[] {1, 1}, result, "For -12, expected 1 even and 1 odd digit");
    }

    @Test
    public void testPositiveNumberExample() {
        int[] result = EVEN_ODD_COUNT.even_odd_count(123);
        assertArrayEquals(new int[] {1, 2}, result, "For 123, expected 1 even and 2 odd digits");
    }

    @Test
    public void testZero() {
        int[] result = EVEN_ODD_COUNT.even_odd_count(0);
        assertArrayEquals(new int[] {1, 0}, result, "For 0, expected 1 even and 0 odd digits");
    }

    @Test
    public void testAllEvenDigitsPositive() {
        int[] result = EVEN_ODD_COUNT.even_odd_count(2468);
        assertArrayEquals(new int[] {4, 0}, result, "For 2468, expected 4 even and 0 odd digits");
    }

    @Test
    public void testAllOddDigitsPositive() {
        int[] result = EVEN_ODD_COUNT.even_odd_count(13579);
        assertArrayEquals(new int[] {0, 5}, result, "For 13579, expected 0 even and 5 odd digits");
    }

    @Test
    public void testNegativeNumberAllEven() {
        int[] result = EVEN_ODD_COUNT.even_odd_count(-8642);
        assertArrayEquals(new int[] {4, 0}, result, "For -8642, expected 4 even and 0 odd digits");
    }

    @Test
    public void testNegativeNumberAllOdd() {
        int[] result = EVEN_ODD_COUNT.even_odd_count(-97531);
        assertArrayEquals(new int[] {0, 5}, result, "For -97531, expected 0 even and 5 odd digits");
    }

    @Test
    public void testMixedDigits() {
        int[] result = EVEN_ODD_COUNT.even_odd_count(20485);
        assertArrayEquals(new int[] {4, 1}, result, "For 20485, expected 4 even and 1 odd digit");
    }

    @Test
    public void testCharConversionSubtractedZeroExplicitly() {
        // This test ensures that the character-to-integer conversion correctly subtracts '0'
        // rather than adding it (which would mutate c - '0' into c + '0').
        // If '0' (ASCII 48) had '+' instead of '-', '0' would become 48 + 48 = 96,
        // which is completely out of range or maps to the wrong digits.
        int[] result = EVEN_ODD_COUNT.even_odd_count(0);
        assertArrayEquals(new int[] {1, 0}, result);

        int[] resultNine = EVEN_ODD_COUNT.even_odd_count(9);
        assertArrayEquals(new int[] {0, 1}, resultNine, "For 9, expected 0 even and 1 odd digit");
    }
}