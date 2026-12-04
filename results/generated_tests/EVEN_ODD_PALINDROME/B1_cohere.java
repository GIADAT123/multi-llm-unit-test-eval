package humaneval;

import humaneval.correct.EVEN_ODD_PALINDROME;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class EVEN_ODD_PALINDROMETest {

    @Test
    public void testEvenOddPalindrome() {
        // Normal case
        int n = 3;
        ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2));
        ArrayList<Integer> result = EVEN_ODD_PALINDROME.even_odd_palindrome(n);
        assertEquals(expected, result);

        // Boundary value: n = 1000
        n = 1000;
        expected = new ArrayList<>(Arrays.asList(249, 250));
        result = EVEN_ODD_PALINDROME.even_odd_palindrome(n);
        assertEquals(expected, result);

        // Edge case: n = 1
        n = 1;
        expected = new ArrayList<>(Arrays.asList(0, 1));
        result = EVEN_ODD_PALINDROME.even_odd_palindrome(n);
        assertEquals(expected, result);

        // Negative number: n = -1
        n = -1;
        assertThrows(IllegalArgumentException.class, () -> EVEN_ODD_PALINDROME.even_odd_palindrome(n));
    }
}