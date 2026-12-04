package humaneval;

import humaneval.correct.EVEN_ODD_PALINDROME;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class EVEN_ODD_PALINDROMETest {

    @Test
    void exampleInputs() {
        assertEquals(Arrays.asList(1, 2), EVEN_ODD_PALINDROME.even_odd_palindrome(3));
        assertEquals(Arrays.asList(4, 6), EVEN_ODD_PALINDROME.even_odd_palindrome(12));
    }

    @Test
    void boundaryValues() {
        assertEquals(Arrays.asList(0, 1), EVEN_ODD_PALINDROME.even_odd_palindrome(1));
        assertEquals(Arrays.asList(1, 1), EVEN_ODD_PALINDROME.even_odd_palindrome(2));
    }

    @Test
    void countsPalindromesAcrossDigitLengths() {
        assertEquals(Arrays.asList(4, 5), EVEN_ODD_PALINDROME.even_odd_palindrome(10));
        assertEquals(Arrays.asList(4, 6), EVEN_ODD_PALINDROME.even_odd_palindrome(11));
        assertEquals(Arrays.asList(8, 10), EVEN_ODD_PALINDROME.even_odd_palindrome(99));
        assertEquals(Arrays.asList(8, 10), EVEN_ODD_PALINDROME.even_odd_palindrome(100));
        assertEquals(Arrays.asList(8, 11), EVEN_ODD_PALINDROME.even_odd_palindrome(101));
    }

    @Test
    void maximumSpecifiedInput() {
        // Range 1 to 1000 contains 48 even palindromes and 60 odd palindromes.
        assertEquals(Arrays.asList(48, 60), EVEN_ODD_PALINDROME.even_odd_palindrome(1000));
    }

    @Test
    void palindromeDetection() {
        assertTrue(EVEN_ODD_PALINDROME.is_palindrome(1));
        assertTrue(EVEN_ODD_PALINDROME.is_palindrome(11));
        assertTrue(EVEN_ODD_PALINDROME.is_palindrome(101));
        assertTrue(EVEN_ODD_PALINDROME.is_palindrome(2));
        assertFalse(EVEN_ODD_PALINDROME.is_palindrome(12));
        assertFalse(EVEN_ODD_PALINDROME.is_palindrome(120));
    }

    @Test
    void resultContainsEvenCountThenOddCount() {
        ArrayList<Integer> result = EVEN_ODD_PALINDROME.even_odd_palindrome(12);

        assertEquals(2, result.size());
        assertEquals(Integer.valueOf(4), result.get(0));
        assertEquals(Integer.valueOf(6), result.get(1));
    }
}