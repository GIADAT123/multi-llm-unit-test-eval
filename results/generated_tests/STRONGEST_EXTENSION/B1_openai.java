package humaneval;

import humaneval.correct.STRONGEST_EXTENSION;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class STRONGEST_EXTENSIONTest {

    @Test
    void selectsExtensionWithHighestStrength() {
        assertEquals(
                "Slices.SErviNGSliCes",
                STRONGEST_EXTENSION.strongest_extension(
                        "Slices",
                        new String[]{"SErviNGSliCes", "Cheese", "StuFfed"}
                )
        );
    }

    @Test
    void selectsFirstExtensionWhenStrengthsAreEqual() {
        assertEquals(
                "my_class.AA",
                STRONGEST_EXTENSION.strongest_extension(
                        "my_class",
                        new String[]{"AA", "Be", "CC"}
                )
        );
    }

    @Test
    void handlesNegativeStrengths() {
        assertEquals(
                "Example.lower",
                STRONGEST_EXTENSION.strongest_extension(
                        "Example",
                        new String[]{"lower", "mixedCase"}
                )
        );
    }

    @Test
    void handlesDigitsAndPunctuationAsNeitherUppercaseNorLowercase() {
        assertEquals(
                "Type.A1!",
                STRONGEST_EXTENSION.strongest_extension(
                        "Type",
                        new String[]{"a1!", "A1!"}
                )
        );
    }

    @Test
    void handlesUnicodeLettersUsingCharacterCaseRules() {
        assertEquals(
                "Unicode.Ä",
                STRONGEST_EXTENSION.strongest_extension(
                        "Unicode",
                        new String[]{"ä", "Ä"}
                )
        );
    }

    @Test
    void handlesEmptyExtension() {
        assertEquals(
                "Class.",
                STRONGEST_EXTENSION.strongest_extension("Class", new String[]{""})
        );
    }

    @Test
    void handlesEmptyClassName() {
        assertEquals(
                ".A",
                STRONGEST_EXTENSION.strongest_extension("", new String[]{"a", "A"})
        );
    }

    @Test
    void handlesNullClassNameByStringConcatenation() {
        assertEquals(
                "null.A",
                STRONGEST_EXTENSION.strongest_extension(null, new String[]{"a", "A"})
        );
    }

    @Test
    void emptyExtensionsArrayProducesNullSuffix() {
        assertEquals(
                "Class.null",
                STRONGEST_EXTENSION.strongest_extension("Class", new String[0])
        );
    }

    @Test
    void nullExtensionsArrayThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> STRONGEST_EXTENSION.strongest_extension("Class", null)
        );
    }

    @Test
    void nullExtensionElementThrowsNullPointerException() {
        assertThrows(
                NullPointerException.class,
                () -> STRONGEST_EXTENSION.strongest_extension(
                        "Class",
                        new String[]{null}
                )
        );
    }
}