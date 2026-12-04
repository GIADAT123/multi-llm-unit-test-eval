package humaneval;

import humaneval.correct.COUNT_DISTINCT_CHARACTERS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COUNT_DISTINCT_CHARACTERSTest {

    @Test
    public void testEmptyString() {
        assertEquals(0, COUNT_DISTINCT_CHARACTERS.count_distinct_characters(""));
    }

    @Test
    public void testSingleCharacter() {
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("a"));
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("Z"));
    }

    @Test
    public void testCaseInsensitivity() {
        // 'a' and 'A' should be treated as the same character
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("aA"));
        assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("aAbBcC"));
    }

    @Test
    public void testRepeatedCharacters() {
        assertEquals(3, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("banana"));
        assertEquals(1, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("aaaaa"));
    }

    @Test
    public void testWhitespaceAndSpecialCharacters() {
        // "a b c" -> distinct characters: 'a', ' ', 'b', ' ', 'c' -> size 4 ('a', ' ', 'b', 'c')
        assertEquals(4, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("a b c"));
        // "a!a@a#" -> distinct characters: 'a', '!', '@', '#' -> size 4
        assertEquals(4, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("a!a@a#"));
    }

    @Test
    public void testMixedString() {
        // "JerryXYZ" -> 'j', 'e', 'r', 'y', 'x', 'y', 'z' -> 6 distinct characters (j, e, r, y, x, z)
        assertEquals(6, COUNT_DISTINCT_CHARACTERS.count_distinct_characters("JerryXYZ"));
        // "JerryJerry" -> 'j', 'e', 'r', 'y' -> 4 distinct characters
        assertEquals(4, COUNT_DISTINCT_CHARACTERST_helper("JerryJerry"));
    }

    private static int COUNT_DISTINCT_CHARACTERST_helper(String str) {
        return COUNT_DISTINCT_CHARACTERS.count_distinct_characters(str);
    }
}