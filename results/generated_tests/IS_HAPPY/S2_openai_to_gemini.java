package humaneval;

import humaneval.correct.IS_HAPPY;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IS_HAPPYTest {

    @Test
    void stringsShorterThanThreeCharactersAreNotHappy() {
        assertFalse(IS_HAPPY.is_happy(""));
        assertFalse(IS_HAPPY.is_happy("a"));
        assertFalse(IS_HAPPY.is_happy("ab"));
        assertFalse(IS_HAPPY.is_happy("aa"));
    }

    @Test
    void stringsWithDistinctCharactersInEveryThreeCharacterWindowAreHappy() {
        assertTrue(IS_HAPPY.is_happy("abc"));
        assertTrue(IS_HAPPY.is_happy("abcd"));
        assertTrue(IS_HAPPY.is_happy("adb"));
        assertTrue(IS_HAPPY.is_happy("abcdef"));
        assertTrue(IS_HAPPY.is_happy("abca"));
    }

    @Test
    void repeatedCharactersWithinAThreeCharacterWindowAreNotHappy() {
        assertFalse(IS_HAPPY.is_happy("aaa"));
        assertFalse(IS_HAPPY.is_happy("aab"));
        assertFalse(IS_HAPPY.is_happy("abb"));
        assertFalse(IS_HAPPY.is_happy("aba"));
        assertFalse(IS_HAPPY.is_happy("xyy"));
        assertFalse(IS_HAPPY.is_happy("aabb"));
    }

    @Test
    void checksEveryOverlappingThreeCharacterWindow() {
        assertFalse(IS_HAPPY.is_happy("abcdaab"));
        assertFalse(IS_HAPPY.is_happy("abccde"));
        // "abcb" windows are: "abc" (distinct), "bcb" (b is repeated -> false)
        // Therefore, "abcb" is expected to be false according to the spec.
        assertFalse(IS_HAPPY.is_happy("abcb"));
    }

    @Test
    void comparesCharactersExactly() {
        assertTrue(IS_HAPPY.is_happy("aAb"));
        assertFalse(IS_HAPPY.is_happy("aAa"));
    }

    @Test
    void nullInputIsNotAccepted() {
        assertThrows(NullPointerException.class, () -> IS_HAPPY.is_happy(null));
    }
}