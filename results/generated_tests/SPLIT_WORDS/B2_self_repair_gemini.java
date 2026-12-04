package humaneval;

import humaneval.correct.SPLIT_WORDS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SPLIT_WORDSTest {

    @Test
    public void testSplitOnWhitespace() {
        String[] result = SPLIT_WORDS.split_words("Hello world!");
        assertArrayEquals(new String[]{"Hello", "world!"}, result);
    }

    @Test
    public void testSplitOnWhitespaceMultipleSpaces() {
        String[] result = SPLIT_WORDS.split_words("one two three");
        assertArrayEquals(new String[]{"one", "two", "three"}, result);
    }

    @Test
    public void testSplitOnCommaWhenNoWhitespace() {
        String[] result = SPLIT_WORDS.split_words("Hello,world!");
        assertArrayEquals(new String[]{"Hello", "world!"}, result);
    }

    @Test
    public void testSplitOnCommaMultipleCommas() {
        String[] result = SPLIT_WORDS.split_words("apple,banana,cherry");
        assertArrayEquals(new String[]{"apple", "banana", "cherry"}, result);
    }

    @Test
    public void testWhitespaceTakesPrecedenceOverComma() {
        // Contains both space and comma; should split on space first
        String[] result = SPLIT_WORDS.split_words("Hello world,this is a test");
        assertArrayEquals(new String[]{"Hello", "world,this", "is", "a", "test"}, result);
    }

    @Test
    public void testNoWhitespaceAndNoCommaOddOrderLowercaseLetters() {
        // "abcdef" -> 
        // a: 0 (even)
        // b: 1 (odd) -> count = 1
        // c: 2 (even)
        // d: 3 (odd) -> count = 2
        // e: 4 (even)
        // f: 5 (odd) -> count = 3
        String[] result = SPLIT_WORDS.split_words("abcdef");
        assertArrayEquals(new String[]{"3"}, result);
    }

    @Test
    public void testNoWhitespaceAndNoCommaWithUppercaseAndEvenLetters() {
        // Uppercase letters and even order lowercase letters should not be counted.
        // 'b' is 1 (odd) -> count = 1
        // 'B' is uppercase -> ignored
        // 'a' is 0 (even) -> ignored
        String[] result = SPLIT_WORDS.split_words("bBa");
        assertArrayEquals(new String[]{"1"}, result);
    }

    @Test
    public void testNoWhitespaceAndNoCommaAllEvenLowercaseLetters() {
        // 'a' = 0, 'c' = 2, 'e' = 4 -> all even order
        String[] result = SPLIT_WORDS.split_words("ace");
        assertArrayEquals(new String[]{"0"}, result);
    }

    @Test
    public void testEmptyString() {
        // Empty string contains neither space nor comma.
        // Length 0 -> count = 0
        String[] result = SPLIT_WORDS.split_words("");
        assertArrayEquals(new String[]{"0"}, result);
    }

    @Test
    public void testMutantKillSubtractionVsAddition() {
        // 'a' is 0 (even order, index 0). If mutant changes '-' to '+', 
        // ('a' + 'a') % 2 might incorrectly evaluate or differ.
        // Also testing 'b' (index 1) vs 'c' (index 2) ensures precise index subtraction is tested.
        String[] resultB = SPLIT_WORDS.split_words("b");
        assertArrayEquals(new String[]{"1"}, resultB);

        String[] resultC = SPLIT_WORDS.split_words("c");
        assertArrayEquals(new String[]{"0"}, resultC);
    }
}