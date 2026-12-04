package humaneval;

import humaneval.correct.EVEN_ODD_COUNT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EVEN_ODD_COUNTTest {

    @Test
    void countsDigitsInPositiveNumbers() {
        // 123 -> even: 1 ('2'), odd: 2 ('1', '3') -> {1, 2}
        assertArrayEquals(new int[]{1, 2}, EVEN_ODD_COUNT.even_odd_count(123));
        // 2468 -> even: 4 ('2', '4', '6', '8'), odd: 0 -> {4, 0}
        assertArrayEquals(new int[]{4, 0}, EVEN_ODD_COUNT.even_odd_count(2468));
        // 135 -> even: 0, odd: 3 ('1', '3', '5') -> {0, 3}
        assertArrayEquals(new int[]{0, 3}, EVEN_ODD_COUNT.even_odd_count(135));
    }

    @Test
    void countsDigitsInNegativeNumbers() {
        // -12 -> even: 1 ('2'), odd: 1 ('1') -> {1, 1}
        assertArrayEquals(new int[]{1, 1}, EVEN_ODD_COUNT.even_odd_count(-12));
        // -2468 -> even: 4 ('2', '4', '6', '8'), odd: 0 -> {4, 0}
        assertArrayEquals(new int[]{4, 0}, EVEN_ODD_COUNT.even_odd_count(-2468));
        // -135 -> even: 0, odd: 3 ('1', '3', '5') -> {0, 3}
        assertArrayEquals(new int[]{0, 3}, EVEN_ODD_COUNT.even_odd_count(-135));
    }

    @Test
    void handlesZeroAndSingleDigitValues() {
        assertArrayEquals(new int[]{1, 0}, EVEN_ODD_COUNT.even_odd_count(0));
        assertArrayEquals(new int[]{1, 0}, EVEN_ODD_COUNT.even_odd_count(8));
        assertArrayEquals(new int[]{0, 1}, EVEN_ODD_COUNT.even_odd_count(7));
        assertArrayEquals(new int[]{0, 1}, EVEN_ODD_COUNT.even_odd_count(-9));
    }

    @Test
    void handlesIntegerBoundaries() {
        // Integer.MAX_VALUE = 2147483647
        // Digits: 2(E), 1(O), 4(E), 7(O), 4(E), 8(E), 3(O), 6(E), 4(E), 7(O)
        // Even count: 6 ('2', '4', '4', '8', '6', '4')
        // Odd count: 4 ('1', '7', '3', '7')
        assertArrayEquals(new int[]{6, 4}, EVEN_ODD_COUNT.even_odd_count(Integer.MAX_VALUE));
        
        // Math.abs(Integer.MIN_VALUE) in Java overflows back to Integer.MIN_VALUE (-2147483648)
        // String representation: "-2147483648" -> absolute digits: 2, 1, 4, 7, 4, 8, 3, 6, 4, 8
        // Even count: 6 ('2', '4', '4', '8', '6', '4', '8') -> Wait, let's trace:
        // '2'(E), '1'(O), '4'(E), '7'(O), '4'(E), '8'(E), '3'(O), '6'(E), '4'(E), '8'(E)
        // Even: 2, 4, 4, 8, 6, 4, 8 -> total 7 evens
        // Odd: 1, 7, 3 -> total 3 odds
        // Let's verify standard Math.abs(Integer.MIN_VALUE):
        // Math.abs(-2147483648) == -2147483648 due to integer overflow!
        // So Math.abs(Integer.MIN_VALUE) + "" results in "-2147483648".
        // The loop does: `for (char c : (Math.abs(num) + "").toCharArray())`
        // Since it contains '-' character, let's check how the code handles '-':
        // c - '0' for '-' gives a negative number or non-digit? Wait! 
        // Character '-' has an ASCII value, '-' - '0' is not 0-9. But does it count as even or odd?
        // Let's check: '-' is ASCII 45, '0' is 48. 45 - 48 = -3.
        // -3 % 2 is -1. Neither `n % 2 == 0` nor `n % 2 == 1` is true! 
        // Ah, `n % 2 == 1` checks for positive remainder 1, but for -3, `n % 2` is `-1`. 
        // Therefore, '-' is ignored by both conditions.
        // For Integer.MIN_VALUE, Math.abs yields Integer.MIN_VALUE itself, string is "-2147483648".
        // Digits are 2, 1, 4, 7, 4, 8, 3, 6, 4, 8.
        // Even digits: 2, 4, 4, 8, 6, 4, 8 -> 7 evens.
        // Odd digits: 1, 7, 3 -> 3 odds.
        assertArrayEquals(new int[]{7, 3}, EVEN_ODD_COUNT.even_odd_count(Integer.MIN_VALUE));
    }
}