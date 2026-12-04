package humaneval;

import humaneval.correct.ENCODE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ENCODETest {
    @Test
        public void test_gemini_0() {
            // 'test' -> case swap -> 'TEST' -> vowels ('e') + 2 -> 'TGST'
            assertEquals("TGST", ENCODE.encode("test"));
        }

    @Test
        public void test_gemini_1() {
            // 'This is a message'
            // 'T' -> 't'
            // 'h' -> 'H'
            // 'i' -> 'I' -> 'I' + 2 = 'K' (wait, case is swapped first, so 'i' becomes 'I', then +2 -> 'K')
            // 's' -> 'S'
            assertEquals("tHKS KS C MGSSCGG", ENCODE.encode("This is a message"));
        }

    @Test
        public void test_gemini_2() {
            // 'a', 'e', 'i', 'o', 'u' become uppercase 'A', 'E', 'I', 'O', 'U', then +2
            // A -> C, E -> G, I -> K, O -> Q, U -> W
            assertEquals("C", ENCODE.encode("a"));
            assertEquals("G", ENCODE.encode("e"));
            assertEquals("K", ENCODE.encode("i"));
            assertEquals("Q", ENCODE.encode("o"));
            assertEquals("W", ENCODE.encode("u"));
        }

    @Test
        public void test_gemini_3() {
            // 'A', 'E', 'I', 'O', 'U' become lowercase 'a', 'e', 'i', 'o', 'u', then +2
            // a -> c, e -> g, i -> k, o -> q, u -> w
            assertEquals("c", ENCODE.encode("A"));
            assertEquals("g", ENCODE.encode("E"));
            assertEquals("k", ENCODE.encode("I"));
            assertEquals("q", ENCODE.encode("O"));
            assertEquals("w", ENCODE.encode("U"));
        }

    @Test
        public void test_gemini_4() {
            // 'b' -> 'B', 'Z' -> 'z'
            assertEquals("B", ENCODE.encode("b"));
            assertEquals("z", ENCODE.encode("Z"));
        }

    @Test
        public void test_gemini_5() {
            assertEquals("", ENCODE.encode(""));
        }

    @Test
        void test_openai_0() {
            assertEquals("TGST", ENCODE.encode("test"));
            assertEquals("tHKS KS C MGSSCGG", ENCODE.encode("This is a message"));
        }

    @Test
        void test_openai_2() {
            assertEquals("bCdFgHjKlMnPqRsTvWxYz", ENCODE.encode("BcDfGhJkLmNpQrStVwXyZ"));
        }

    @Test
        void test_openai_4() {
            assertEquals("tHKS KS C MGSSCGG!", ENCODE.encode("This is a message!"));
            assertEquals("  ", ENCODE.encode("  "));
        }

    @Test
        void test_openai_6() {
            assertThrows(NullPointerException.class, () -> ENCODE.encode(null));
        }
}
