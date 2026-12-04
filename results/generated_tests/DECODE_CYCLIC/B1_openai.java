package humaneval;

import humaneval.correct.DECODE_CYCLIC;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DECODE_CYCLICTest {

    @Test
    void decodesGroupsOfThree() {
        assertEquals("abcdef", DECODE_CYCLIC.decode_cyclic("abcdef"));
        assertEquals("abc", DECODE_CYCLIC.decode_cyclic("bca"));
        assertEquals("abcdefghi", DECODE_CYCLIC.decode_cyclic("bcafgheidh"));
    }

    @Test
    void preservesIncompleteTrailingGroups() {
        assertEquals("ab", DECODE_CYCLIC.decode_cyclic("ab"));
        assertEquals("abc", DECODE_CYCLIC.decode_cyclic("abc"));
        assertEquals("abcd", DECODE_CYCLIC.decode_cyclic("bcad"));
        assertEquals("abcde", DECODE_CYCLIC.decode_cyclic("bcade"));
        assertEquals("abcdefg", DECODE_CYCLIC.decode_cyclic("bcadefg"));
    }

    @Test
    void handlesBoundaryAndEmptyInputs() {
        assertEquals("", DECODE_CYCLIC.decode_cyclic(""));
        assertEquals("a", DECODE_CYCLIC.decode_cyclic("a"));
        assertEquals("ab", DECODE_CYCLIC.decode_cyclic("ab"));
        assertEquals("abc", DECODE_CYCLIC.decode_cyclic("abc"));
    }

    @Test
    void handlesRepeatedCharactersAndWhitespace() {
        assertEquals("aaaaaa", DECODE_CYCLIC.decode_cyclic("aaaaaa"));
        assertEquals(" a b ", DECODE_CYCLIC.decode_cyclic("a  b "));
        assertEquals("x\ny", DECODE_CYCLIC.decode_cyclic("x\ny"));
    }

    @Test
    void handlesNullInput() {
        assertThrows(NullPointerException.class, () -> DECODE_CYCLIC.decode_cyclic(null));
    }
}