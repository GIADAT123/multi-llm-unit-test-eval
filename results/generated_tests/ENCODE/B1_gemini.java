package humaneval;

import humaneval.correct.ENCODE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ENCODETest {

    @Test
    public void testExample1() {
        // 'test' -> case swap -> 'TEST' -> vowels ('e') + 2 -> 'TGST'
        assertEquals("TGST", ENCODE.encode("test"));
    }

    @Test
    public void testExample2() {
        // 'This is a message'
        // 'T' -> 't'
        // 'h' -> 'H'
        // 'i' -> 'I' -> 'I' + 2 = 'K' (wait, case is swapped first, so 'i' becomes 'I', then +2 -> 'K')
        // 's' -> 'S'
        assertEquals("tHKS KS C MGSSCGG", ENCODE.encode("This is a message"));
    }

    @Test
    public void testAllVowelsLowercase() {
        // 'a', 'e', 'i', 'o', 'u' become uppercase 'A', 'E', 'I', 'O', 'U', then +2
        // A -> C, E -> G, I -> K, O -> Q, U -> W
        assertEquals("C", ENCODE.encode("a"));
        assertEquals("G", ENCODE.encode("e"));
        assertEquals("K", ENCODE.encode("i"));
        assertEquals("Q", ENCODE.encode("o"));
        assertEquals("W", ENCODE.encode("u"));
    }

    @Test
    public void testAllVowelsUppercase() {
        // 'A', 'E', 'I', 'O', 'U' become lowercase 'a', 'e', 'i', 'o', 'u', then +2
        // a -> c, e -> g, i -> k, o -> q, u -> w
        assertEquals("c", ENCODE.encode("A"));
        assertEquals("g", ENCODE.encode("E"));
        assertEquals("k", ENCODE.encode("I"));
        assertEquals("q", ENCODE.encode("O"));
        assertEquals("w", ENCODE.encode("U"));
    }

    @Test
    public void testConsonantsCaseSwap() {
        // 'b' -> 'B', 'Z' -> 'z'
        assertEquals("B", ENCODE.encode("b"));
        assertEquals("z", ENCODE.encode("Z"));
    }

    @Test
    public void testEmptyString() {
        assertEquals("", ENCODE.encode(""));
    }

    @Test
    public void testMixedCaseString() {
        // 'AbCd' -> case swapped: 'aBCd' -> vowels: 'a' + 2 -> 'cBCd'
        assertEquals("cBCd", ENCODE.encode("AbCd"));
    }
}