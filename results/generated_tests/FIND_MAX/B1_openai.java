package humaneval;

import humaneval.correct.FIND_MAX;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FIND_MAXTest {

    @Test
    void returnsWordWithMostUniqueCharacters() {
        assertEquals("string", FIND_MAX.find_max(new String[]{"name", "of", "string"}));
    }

    @Test
    void breaksTiesByLexicographicalOrder() {
        assertEquals("enam", FIND_MAX.find_max(new String[]{"name", "enam", "game"}));
    }

    @Test
    void handlesWordsWithRepeatedCharacters() {
        assertEquals("aaaaaaa", FIND_MAX.find_max(new String[]{"aaaaaaa", "bb", "cc"}));
    }

    @Test
    void returnsOnlyWordWhenArrayHasOneElement() {
        assertEquals("abracadabra", FIND_MAX.find_max(new String[]{"abracadabra"}));
    }

    @Test
    void handlesAnEmptyString() {
        assertEquals("", FIND_MAX.find_max(new String[]{"", "a", "bb"}));
    }

    @Test
    void choosesLexicographicallyFirstAmongEqualScores() {
        assertEquals("abc", FIND_MAX.find_max(new String[]{"cba", "bca", "abc"}));
    }

    @Test
    void handlesWordsContainingNegativeSignCharacters() {
        assertEquals("-ab", FIND_MAX.find_max(new String[]{"-ab", "a-b", "aa"}));
    }

    @Test
    void nullArrayThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> FIND_MAX.find_max(null));
    }

    @Test
    void emptyArrayThrowsIndexOutOfBoundsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> FIND_MAX.find_max(new String[0]));
    }

    @Test
    void nullElementThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> FIND_MAX.find_max(new String[]{"a", null}));
    }
}