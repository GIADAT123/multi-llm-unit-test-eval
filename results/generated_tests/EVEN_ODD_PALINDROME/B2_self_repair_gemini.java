package humaneval;

import humaneval.correct.EVEN_ODD_PALINDROME;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class EVEN_ODD_PALINDROMETest {

    @Test
    public void testIsPalindromeSingleDigit() {
        assertTrue(EVEN_ODD_PALINDROME.is_palindrome(5));
    }

    @Test
    public void testIsPalindromeEvenDigit() {
        assertTrue(EVEN_ODD_PALINDROME.is_palindrome(11));
        assertFalse(EVEN_ODD_PALINDROME.is_palindrome(12));
    }

    @Test
    public void testIsPalindromeOddDigit() {
        assertTrue(EVEN_ODD_PALINDROME.is_palindrome(121));
        assertFalse(EVEN_ODD_PALINDROME.is_palindrome(123));
    }

    @Test
    public void testExample1() {
        // Input: 3 -> Output: (1, 2)
        // Palindromes: 1, 2, 3 (1 even: 2; 2 odd: 1, 3)
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2));
        assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(3));
    }

    @Test
    public void testExample2() {
        // Input: 12 -> Output: (4, 6)
        // Palindromes: 1, 2, 3, 4, 5, 6, 7, 8, 9, 11
        // Even palindromes: 2, 4, 6, 8 (4)
        // Odd palindromes: 1, 3, 5, 7, 9, 11 (6)
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(4, 6));
        assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(12));
    }

    @Test
    public void testBoundaryLowerLimit() {
        // Input: 1 -> Range [1, 1] -> Palindrome: 1 (0 even, 1 odd)
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(0, 1));
        assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(1));
    }

    @Test
    public void testBoundaryTwo() {
        // Input: 2 -> Range [1, 2] -> Palindromes: 1, 2 (1 even, 1 odd)
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 1));
        assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(2));
    }

    @Test
    public void testLargerRangeWithPalindromes() {
        // Test up to 20
        // Palindromes: 1, 2, 3, 4, 5, 6, 7, 8, 9, 11
        // Even: 2, 4, 6, 8 (4)
        // Odd: 1, 3, 5, 7, 9, 11 (6)
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(4, 6));
        assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(20));
    }

    @Test
    public void testRangeIncludingTwoDigitPalindromes() {
        // Test up to 22
        // Palindromes added: 22 (even)
        // Even: 2, 4, 6, 8, 22 (5)
        // Odd: 1, 3, 5, 7, 9, 11 (6)
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(5, 6));
        assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(22));
    }
}