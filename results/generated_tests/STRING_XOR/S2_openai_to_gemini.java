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
        // "1010" XOR "1100" based on method implementation:
        // index 0: '1' == '1' -> '0'
        // index 1: '0' != '1' -> '1'
        // index 2: '1' != '0' -> '1'
        // index 3: '0' == '0' -> '0'
        // Result should be "0110"
        assertEquals("0110", STRING_XOR.string_xor("1010", "1100"));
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
        // '0' == '1' (false -> '1'), '1' == '0' (false -> '1') => "11"
        assertEquals("11", STRING_XOR.string_xor("01", "10"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        // The implementation does not explicitly check for null, so calling a.length() on null throws NullPointerException.
        // However, if the first argument is non-null and second is null, a.length() runs first, so null second argument throws NPE.
        // If the first argument is null, a.length() throws NPE immediately.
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