package humaneval;

import humaneval.correct.STRONGEST_EXTENSION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class STRONGEST_EXTENSIONTest {

    @Test
    void testStrongestExtension() {
        // Example from comments: Slices, extensions: ['SErviNGSliCes', 'Cheese', 'StuFfed'] -> Slices.SErviNGSliCes
        assertEquals("Slices.SErviNGSliCes", STRONGEST_EXTENSION.strongest_extension("Slices", new String[]{"SErviNGSliCes", "Cheese", "StuFfed"}));
        
        // Example from comments: Strongest_Extension('my_class', ['AA', 'Be', 'CC']) == 'my_class.AA'
        assertEquals("my_class.AA", STRONGEST_EXTENSION.strongest_extension("my_class", new String[]{"AA", "Be", "CC"}));
        
        // Test tie-breaking rule: choose the one that comes first in the list if strengths are equal
        // 'AA' (CAP=2, SM=0, strength=2), 'BB' (CAP=2, SM=0, strength=2) -> 'AA' comes first
        assertEquals("Class.AA", STRONGEST_EXTENSION.strongest_extension("Class", new String[]{"AA", "BB", "cc"}));
        
        // Test negative strengths and symbols/non-alphabetic characters if any (Character.toUpperCase(c) == c counts non-letters too if they match uppercase, wait: check code logic)
        // Code: `if (Character.toUpperCase(c) == c) CAP += 1;` and `if (Character.toLowerCase(c) == c) SM += 1;`
        // Let's test standard uppercase/lowercase mixes
        assertEquals("Uppercase.AA", STRONGEST_EXTENSION.strongest_extension("Uppercase", new String[]{"AA", "bb", "CC"}));
        assertEquals("LowerCase.BB", STRONGEST_EXTENSION.strongest_extension("LowerCase", new String[]{"aa", "BB", "cc"}));
        assertEquals("MixedCase.AB", STRONGEST_EXTENSION.strongest_extension("MixedCase", new String[]{"AB", "ab", "Ba"}));
    }
}