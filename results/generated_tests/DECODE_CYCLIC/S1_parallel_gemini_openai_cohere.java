package humaneval;

import humaneval.correct.DECODE_CYCLIC;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DECODE_CYCLICTest {
    @Test
        public void test_gemini_0() {
            assertEquals("", DECODE_CYCLIC.decode_cyclic(""));
        }

    @Test
        public void test_gemini_1() {
            assertEquals("a", DECODE_CYCLIC.decode_cyclic("a"));
            assertEquals("ab", DECODE_CYCLIC.decode_cyclic("ab"));
        }

    @Test
        public void test_gemini_2() {
            // "abc" encoded once: "bca", encoded twice (decoded): "abc"
            assertEquals("abc", DECODE_CYCLIC.decode_cyclic("bca"));
        }

    @Test
        public void test_gemini_4() {
            // "abcd" -> groups "abc", remainder "d"
            // encode_cyclic("abcd") -> "bcad"
            // encode_cyclic("bcad") -> "cbad"
            // Let's verify by checking what encode_cyclic(encode_cyclic("abcd")) produces.
            // If encode decodes, then decoding an encoded string should yield original.
            // Let's take a known encoded string.
            // Original: "abcd"
            // 1st encode("abcd"): group "abc" -> "bca", remainder "d" => "bcad"
            // 2nd encode("bcad"): group "bca" -> "cab", remainder "d" => "cabd"
            // So decode_cyclic("bcad") should return "abcd".
            assertEquals("abcd", DECODE_CYCLIC.decode_cyclic("bcad"));
        }

    @Test
        public void test_gemini_5() {
            // Original: "abcde"
            // 1st encode("abcde"): group "abc" -> "bca", remainder "de" => "bcade"
            // 2nd encode("bcade"): group "bca" -> "cab", remainder "de" => "cabde"
            // So decode_cyclic("bcade") should return "abcde".
            assertEquals("abcde", DECODE_CYCLIC.decode_cyclic("bcade"));
        }

    @Test
        void test_openai_4() {
            assertThrows(NullPointerException.class, () -> DECODE_CYCLIC.decode_cyclic(null));
        }
}
