package humaneval;

import humaneval.correct.LONGEST;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LONGESTTest {

    @Test
    void returnsTheLongestString() {
        assertEquals("elephant", LONGEST.longest(
                Arrays.asList("cat", "elephant", "dog")));
    }

    @Test
    void returnsFirstStringWhenLongestLengthIsTied() {
        assertEquals("apple", LONGEST.longest(
                Arrays.asList("apple", "grape", "pear")));
    }

    @Test
    void handlesSingleString() {
        assertEquals("single", LONGEST.longest(
                Collections.singletonList("single")));
    }

    @Test
    void handlesEmptyStrings() {
        assertEquals("", LONGEST.longest(Arrays.asList("", "", "")));
    }

    @Test
    void handlesEmptyList() {
        assertNull(LONGEST.longest(Collections.emptyList()));
    }

    @Test
    void handlesStringsWithDifferentLengthsAndPreservesFirstMaximum() {
        assertEquals("longer", LONGEST.longest(
                Arrays.asList("x", "longer", "short", "longer")));
    }

    @Test
    void killsConditionalsBoundaryMutatorByCheckingStrictlyGreaterThan() {
        // If > is mutated to >=, then the second string with the SAME length ("four")
        // would replace the first one ("tree"). By checking that the first occurrence
        // is strictly preserved even when a subsequent element has the exact same length,
        // we ensure the strictly greater comparison (>) is required.
        assertEquals("tree", LONGEST.longest(
                Arrays.asList("tree", "four")));
    }

    @Test
    void nullListThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> LONGEST.longest(null));
    }

    @Test
    void nullElementThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> LONGEST.longest(Arrays.asList("text", null)));
    }
}