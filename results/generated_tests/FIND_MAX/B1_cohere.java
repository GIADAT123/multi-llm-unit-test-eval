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
        String[] words = {};
        assertEquals("", FIND_MAX.find_max(words));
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