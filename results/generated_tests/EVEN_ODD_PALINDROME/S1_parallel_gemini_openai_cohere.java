package humaneval;

import humaneval.correct.EVEN_ODD_PALINDROME;
import java.util.ArrayList;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EVEN_ODD_PALINDROMETest {
    @Test
        public void test_gemini_0() {
            assertTrue(EVEN_ODD_PALINDROME.is_palindrome(5));
        }

    @Test
        public void test_gemini_1() {
            assertTrue(EVEN_ODD_PALINDROME.is_palindrome(11));
            assertFalse(EVEN_ODD_PALINDROME.is_palindrome(12));
        }

    @Test
        public void test_gemini_2() {
            assertTrue(EVEN_ODD_PALINDROME.is_palindrome(121));
            assertFalse(EVEN_ODD_PALINDROME.is_palindrome(123));
        }

    @Test
        public void test_gemini_3() {
            // Input: 3 -> Output: (1, 2)
            // Palindromes: 1, 2, 3 (1 even: 2; 2 odd: 1, 3)
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 2));
            assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(3));
        }

    @Test
        public void test_gemini_4() {
            // Input: 12 -> Output: (4, 6)
            // Palindromes: 1, 2, 3, 4, 5, 6, 7, 8, 9, 11
            // Even palindromes: 2, 4, 6, 8 (4)
            // Odd palindromes: 1, 3, 5, 7, 9, 11 (6)
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(4, 6));
            assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(12));
        }

    @Test
        public void test_gemini_5() {
            // Input: 1 -> Range [1, 1] -> Palindrome: 1 (0 even, 1 odd)
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(0, 1));
            assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(1));
        }

    @Test
        public void test_gemini_6() {
            // Input: 2 -> Range [1, 2] -> Palindromes: 1, 2 (1 even, 1 odd)
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(1, 1));
            assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(2));
        }

    @Test
        public void test_gemini_7() {
            // Test up to 20
            // Palindromes: 1, 2, 3, 4, 5, 6, 7, 8, 9, 11
            // Even: 2, 4, 6, 8 (4)
            // Odd: 1, 3, 5, 7, 9, 11 (6)
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(4, 6));
            assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(20));
        }

    @Test
        public void test_gemini_8() {
            // Test up to 22
            // Palindromes added: 22 (even)
            // Even: 2, 4, 6, 8, 22 (5)
            // Odd: 1, 3, 5, 7, 9, 11 (6)
            ArrayList<Integer> expected = new ArrayList<>(Arrays.asList(5, 6));
            assertEquals(expected, EVEN_ODD_PALINDROME.even_odd_palindrome(22));
        }

    @Test
        void test_openai_0() {
            assertEquals(Arrays.asList(1, 2), EVEN_ODD_PALINDROME.even_odd_palindrome(3));
            assertEquals(Arrays.asList(4, 6), EVEN_ODD_PALINDROME.even_odd_palindrome(12));
        }

    @Test
        void test_openai_1() {
            assertEquals(Arrays.asList(0, 1), EVEN_ODD_PALINDROME.even_odd_palindrome(1));
            assertEquals(Arrays.asList(1, 1), EVEN_ODD_PALINDROME.even_odd_palindrome(2));
        }

    @Test
        void test_openai_4() {
            assertTrue(EVEN_ODD_PALINDROME.is_palindrome(1));
            assertTrue(EVEN_ODD_PALINDROME.is_palindrome(11));
            assertTrue(EVEN_ODD_PALINDROME.is_palindrome(101));
            assertFalse(EVEN_ODD_PALINDROME.is_palindrome(12));
            assertFalse(EVEN_ODD_PALINDROME.is_palindrome(120));
        }

    @Test
        void test_openai_5() {
            ArrayList<Integer> result = EVEN_ODD_PALINDROME.even_odd_palindrome(12);
    
            assertEquals(2, result.size());
            assertEquals(Integer.valueOf(4), result.get(0));
            assertEquals(Integer.valueOf(6), result.get(1));
        }
}
