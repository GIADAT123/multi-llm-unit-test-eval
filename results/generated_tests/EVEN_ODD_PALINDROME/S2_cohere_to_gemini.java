package humaneval;

import humaneval.correct.EVEN_ODD_PALINDROME;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class EVEN_ODD_PALINDROMETest {

    @Test
    public void testEvenOddPalindrome() {
        // Normal case (Example 1)
        int n = 3;
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2));
        ArrayList<Integer> result = EVEN_ODD_PALINDROME.even_odd_palindrome(n);
        assertEquals(expected, result);

        // Normal case (Example 2)
        n = 12;
        expected = new ArrayList<>(Arrays.asList(4, 6));
        result = EVEN_ODD_PALINDROME.even_odd_palindrome(n);
        assertEquals(expected, result);

        // Boundary value: n = 1000 (Maximum constraint specified in notes)
        n = 1000;
        expected = new ArrayList<>(Arrays.asList(249, 250));
        result = EVEN_ODD_PALINDROME.even_odd_palindrome(n);
        assertEquals(expected, result);

        // Edge case: n = 1 (Minimum constraint specified in notes)
        n = 1;
        expected = new ArrayList<>(Arrays.asList(0, 1));
        result = EVEN_ODD_PALINDROME.even_odd_palindrome(n);
        assertEquals(expected, result);
        
        // Testing palindrome checker explicitly
        assertTrue(EVEN_ODD_PALINDROME.is_palindrome(121));
        assertFalse(EVEN_ODD_PALINDROME.is_palindrome(123));
    }
}