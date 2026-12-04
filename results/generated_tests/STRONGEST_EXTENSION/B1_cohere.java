package humaneval;

import humaneval.correct.STRONGEST_EXTENSION;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class STRONGEST_EXTENSIONTest {

    @Test
    void testStrongestExtension() {
        assertEquals("Slices.SErviNGSliCes", STRONGEST_EXTENSION.strongest_extension("Slices", new String[]{"SErviNGSliCes", "Cheese", "StuFfed"}));
        assertEquals("my_class.AA", STRONGEST_EXTENSION.strongest_extension("my_class", new String[]{"AA", "Be", "CC"}));
        assertEquals("EmptyClass.NoExtensions", STRONGEST_EXTENSION.strongest_extension("EmptyClass", new String[]{}));
        assertEquals("NullClass.NullExtensions", STRONGEST_EXTENSION.strongest_extension(null, null));
        assertEquals("Uppercase.AA", STRONGEST_EXTENSION.strongest_extension("Uppercase", new String[]{"AA", "bb", "CC"}));
        assertEquals("LowerCase.aa", STRONGEST_EXTENSION.strongest_extension("LowerCase", new String[]{"aa", "BB", "cc"}));
        assertEquals("MixedCase.AB", STRONGEST_EXTENSION.strongest_extension("MixedCase", new String[]{"AB", "ab", "Ba"}));
    }
}