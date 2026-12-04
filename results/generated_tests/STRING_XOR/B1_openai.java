package humaneval;

import humaneval.correct.STRING_XOR;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class STRING_XORTest {

    @Test
    void returnsZeroForMatchingCharacters() {
        assertEquals("0000", STRING_XOR.string_xor("0000", "0000"));
        assertEquals("000", STRING_XOR.string_xor("abc", "abc"));
    }

    @Test
    void returnsOneForDifferentCharacters() {
        assertEquals("1111", STRING_XOR.string_xor("0000", "1111"));
        assertEquals("111", STRING_XOR.string_xor("abc", "xyz"));
    }

    @Test
    void handlesMixedMatchingAndDifferentCharacters() {
        assertEquals("0101", STRING_XOR.string_xor("1010", "1100"));
        assertEquals("101", STRING_XOR.string_xor("abc", "bac"));
    }

    @Test
    void handlesEmptyStrings() {
        assertEquals("", STRING_XOR.string_xor("", ""));
    }

    @Test
    void handlesSingleCharacterStrings() {
        assertEquals("0", STRING_XOR.string_xor("x", "x"));
        assertEquals("1", STRING_XOR.string_xor("x", "y"));
    }

    @Test
    void comparesCharactersAsCharactersRatherThanNumericBits() {
        assertEquals("01", STRING_XOR.string_xor("a1", "ab"));
        assertEquals("10", STRING_XOR.string_xor("01", "10"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> STRING_XOR.string_xor(null, ""));
        assertThrows(NullPointerException.class,
                () -> STRING_XOR.string_xor("", null));
    }

    @Test
    void shorterSecondInputThrowsWhenItsCharactersAreAccessed() {
        assertThrows(StringIndexOutOfBoundsException.class,
                () -> STRING_XOR.string_xor("ab", "a"));
    }

    @Test
    void longerSecondInputIsIgnoredPastFirstInputLength() {
        assertEquals("01", STRING_XOR.string_xor("ab", "acxyz"));
    }
}