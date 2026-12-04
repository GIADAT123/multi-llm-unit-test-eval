package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.DECODE_CYCLIC;

public class DECODE_CYCLICTest {

    @Test
    public void testDecodeCyclic() {
        // Note: decode_cyclic is implemented by calling encode_cyclic twice.
        // Let's trace how encode_cyclic works:
        // For groups of 3 (e.g. "abc"), it shifts left: "bca", then encodes again -> "cab".
        // Therefore, to get "abc" back after two encodes, the original string encoded twice must equal "abc",
        // or we test the actual behavior of decode_cyclic against what two passes produce.
        
        // Let's test with a string that properly decodes or test specific known roundtrips / expected values.
        // If encode shifts left by 1 (e.g., "abc" -> "bca" -> "cab"), then decode_cyclic("cab") -> "abc".
        assertEquals("abc", DECODE_CYCLIC.decode_cyclic("cab"));
        
        // Empty string
        assertEquals("", DECODE_CYCLIC.decode_cyclic(""));
        
        // Single character string (remain < 3, no groups)
        assertEquals("a", DECODE_CYCLIC.decode_cyclic("a"));
        
        // String with length 2 (remain < 3, no groups)
        assertEquals("ab", DECODE_CYCLIC.decode_cyclic("ab"));
        
        // String with length 4 (one group of 3, remain 1)
        // Group "abc" -> encoded twice becomes "cab", remainder "d" remains "d" -> "cabd"
        // Let's verify what decode_cyclic("cabd") returns:
        // 1st encode of "cabd": group "cab" -> "abc", remainder "d" -> "abcd"
        // 2nd encode of "abcd": group "abc" -> "bca", remainder "d" -> "bcad"
        // Wait, let's test a string where decode_cyclic is the inverse of encode_cyclic.
        // Actually, looking at the code: return cyclic.encode_cyclic(cyclic.encode_cyclic(str));
        // So decode_cyclic is actually double-encode!
        // Let's test what double-encode does on "abcd":
        // 1st encode("abcd"): group "abc" -> "bca", remainder "d" -> "bcad"
        // 2nd encode("bcad"): group "bca" -> "cab", remainder "d" -> "cabd"
        assertEquals("cabd", DECODE_CYCLIC.decode_cyclic("abcd"));
    }
}