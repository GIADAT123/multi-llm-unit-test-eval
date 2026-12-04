package humaneval;

import humaneval.correct.FIND_MAX;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FIND_MAXTest {

    @Test
    public void testExample1() {
        String[] words = {"name", "of", "string"};
        assertEquals("string", FIND_MAX.find_max(words));
    }

    @Test
    public void testExample2LexicographicalTie() {
        // "name", "enam", "game" all have 4 unique characters ('n', 'a', 'm', 'e' / 'g').
        // "enam" comes first lexicographically.
        String[] words = {"name", "enam", "game"};
        assertEquals("enam", FIND_MAX.find_max(words));
    }

    @Test
    public void testExample3RepeatedChars() {
        String[] words = {"aaaaaaa", "bb", "cc"};
        assertEquals("aaaaaaa", FIND_MAX.find_max(words));
    }

    @Test
    public void testSingleWord() {
        String[] words = {"hello"};
        assertEquals("hello", FIND_MAX.find_max(words));
    }

    @Test
    public void testTieDifferentLengthsSameUniqueCount() {
        // "abc" has unique: a, b, c (3)
        // "cab" has unique: c, a, b (3)
        // Lexicographically "abc" comes before "cab".
        String[] words = {"cab", "abc"};
        assertEquals("abc", FIND_MAX.find_max(words));
    }

    @Test
    public void testMixedUniqueCountsAndLexicographicalTie() {
        // "apple" -> a, p, l, e (4)
        // "banana" -> b, a, n (3)
        // "maple" -> m, a, p, l, e (5) -> Maximum unique characters
        String[] words = {"apple", "banana", "maple"};
        assertEquals("maple", FIND_MAX.find_max(words));
    }
}