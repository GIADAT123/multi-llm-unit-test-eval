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
    void nullListThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> LONGEST.longest(null));
    }

    @Test
    void nullElementThrowsNullPointerException() {
        assertThrows(NullPointerException.class,
                () -> LONGEST.longest(Arrays.asList("text", null)));
    }
}