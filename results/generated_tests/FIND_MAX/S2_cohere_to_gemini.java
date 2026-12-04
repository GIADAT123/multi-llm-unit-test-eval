package humaneval;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import humaneval.correct.FIND_MAX;

public class FIND_MAXTest {

    @Test
    public void testFindMax() {
        String[] words = {"name", "of", "string"};
        assertEquals("string", FIND_MAX.find_max(words));
    }

    @Test
    public void testFindMaxWithSameUniqueChars() {
        // "name" (n, a, m -> 3), "enam" (e, n, a, m -> 4), "game" (g, a, m, e -> 4)
        // "enam" and "game" both have 4 unique characters. Lexicographically, "enam" comes first.
        String[] words = {"name", "enam", "game"};
        assertEquals("enam", FIND_MAX.find_max(words));
    }

    @Test
    public void testFindMaxWithLongestWord() {
        String[] words = {"aaaaaaa", "bb", "cc"};
        assertEquals("aaaaaaa", FIND_MAX.find_max(words));
    }

    @Test
    public void testFindMaxWithEmptyInput() {
        // According to the implementation, empty input leads to IndexOutOfBoundsException 
        // because words_list.get(0) is called on an empty list.
        String[] words = {};
        assertThrows(IndexOutOfBoundsException.class, () -> FIND_MAX.find_max(words));
    }

    @Test
    public void testFindMaxWithNullInput() {
        String[] words = null;
        assertThrows(NullPointerException.class, () -> FIND_MAX.find_max(words));
    }

    @Test
    public void testFindMaxWithSingleWord() {
        String[] words = {"hello"};
        assertEquals("hello", FIND_MAX.find_max(words));
    }

    @Test
    public void testFindMaxWithSpecialCharacters() {
        String[] words = {"!@#$%", "abc", "def"};
        assertEquals("!@#$%", FIND_MAX.find_max(words));
    }
}