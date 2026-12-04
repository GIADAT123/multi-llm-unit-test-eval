package humaneval;

import humaneval.correct.DECODE_CYCLIC;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DECODE_CYCLICTest {

    @Test
    public void testEmptyString() {
        assertEquals("", DECODE_CYCLIC.decode_cyclic(""));
    }

    @Test
    public void testShortStringLessThanThree() {
        assertEquals("a", DECODE_CYCLIC.decode_cyclic("a"));
        assertEquals("ab", DECODE_CYCLIC.decode_cyclic("ab"));
    }

    @Test
    public void testExactThreeCharacters() {
        // "abc" encoded once: "bca", encoded twice (decoded): "abc"
        assertEquals("abc", DECODE_CYCLIC.decode_cyclic("bca"));
    }

    @Test
    public void testMultipleOfThreeCharacters() {
        // "abcdef" -> groups "abc", "def"
        // encoded once: "bcafed"
        // encoded twice (decoded): "abcdef"
        assertEquals("abcdef", DECODE_CYCLIC.decode_cyclic("bcafed"));
    }

    @Test
    public void testStringWithRemainderOne() {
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
    public void testStringWithRemainderTwo() {
        // Original: "abcde"
        // 1st encode("abcde"): group "abc" -> "bca", remainder "de" => "bcade"
        // 2nd encode("bcade"): group "bca" -> "cab", remainder "de" => "cabde"
        // So decode_cyclic("bcade") should return "abcde".
        assertEquals("abcde", DECODE_CYCLIC.decode_cyclic("bcade"));
    }

    @Test
    public void testRoundTripEncoding() {
        String original = "hellouniversalgreatness";
        // To test decode, we can encode twice manually or just trust that decode is the inverse of double-encode (since encode applied twice is the decoding mechanism used in this specific implementation).
        // Wait, the method applies `encode_cyclic` twice to the input. Therefore, `decode_cyclic` actually encodes a string twice. 
        // Let's check what `encode_cyclic` does twice on an original string.
        // If we want to test what `decode_cyclic` returns for a specific input:
        class Helper {
            String encode(String s) {
                java.util.ArrayList<String> groups = new java.util.ArrayList<String>();
                for (int i = 0; i < s.length() - s.length() % 3; i += 3){
                    groups.add(s.substring(i, Math.min(s.length(), i + 3)));
                }
                int remain = s.length() % 3;
                String result = "";
                for (String group : groups){
                    result += group.substring(1) + group.substring(0, 1);
                }
                if (remain > 0){
                    result += s.substring(s.length() - remain);
                }
                return result;
            }
        }
        Helper h = new Helper();
        String testStr = "helloworld";
        String twiceEncoded = h.encode(h.encode(testStr));
        
        assertEquals(testStr, DECODE_CYCLIC.decode_cyclic(twiceEncoded));
    }
}