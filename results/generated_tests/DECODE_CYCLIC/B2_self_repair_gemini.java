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
        // Let's trace "abcdef":
        // groups: "abc", "def"
        // 1st encode: "bca" + "efd" = "bcaefd"
        // 2nd encode on "bcaefd": groups "bca" -> "cab", "efd" -> "fde" => "cabfde"
        // So decode_cyclic("cabfde") should return "abcdef".
        assertEquals("abcdef", DECODE_CYCLIC.decode_cyclic("cabfde"));
    }

    @Test
    public void testStringWithRemainderOne() {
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
        // DECODE_CYCLIC.decode_cyclic calls encode twice. 
        // To get testStr back, we pass the double-encoded version of testStr.
        String twiceEncoded = h.encode(h.encode(testStr));
        
        assertEquals(testStr, DECODE_CYCLIC.decode_cyclic(twiceEncoded));
    }
}