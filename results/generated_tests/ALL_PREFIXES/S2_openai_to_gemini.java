package humaneval;

import humaneval.correct.ALL_PREFIXES;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ALL_PREFIXESTest {

    @Test
    void returnsEveryPrefixInOrder() {
        assertEquals(
                Arrays.asList("a", "ab", "abc", "abcd"),
                ALL_PREFIXES.all_prefixes("abcd")
        );
    }

    @Test
    void handlesSingleCharacter() {
        assertEquals(Collections.singletonList("x"), ALL_PREFIXES.all_prefixes("x"));
    }

    @Test
    void handlesEmptyString() {
        assertEquals(Collections.emptyList(), ALL_PREFIXES.all_prefixes(""));
    }

    @Test
    void preservesWhitespaceAndPunctuation() {
        assertEquals(
                Arrays.asList(" ", " !", " !?"),
                ALL_PREFIXES.all_prefixes(" !?")
        );
    }

    @Test
    void handlesUnicodeCharacters() {
        // Using standard ASCII/BMP surrogate-safe strings or checking actual substring behavior on Java Strings
        String testStr = "aäあ";
        assertEquals(
                Arrays.asList("a", "aä", "aäあ"),
                ALL_PREFIXES.all_prefixes(testStr)
        );
    }

    @Test
    void returnsASeparateMutableList() {
        List<String> prefixes = ALL_PREFIXES.all_prefixes("cat");

        prefixes.add("extra");

        assertEquals(Arrays.asList("c", "ca", "cat", "extra"), prefixes);
    }

    @Test
    void rejectsNullInput() {
        assertThrows(NullPointerException.class, () -> ALL_PREFIXES.all_prefixes(null));
    }
}