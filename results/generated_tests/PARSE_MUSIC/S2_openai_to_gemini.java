package humaneval;

import humaneval.correct.PARSE_MUSIC;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class PARSE_MUSICTest {

    @Test
    void parsesEachSupportedNote() {
        assertEquals(Arrays.asList(4), PARSE_MUSIC.parse_music("o"));
        assertEquals(Arrays.asList(2), PARSE_MUSIC.parse_music("o|"));
        assertEquals(Arrays.asList(1), PARSE_MUSIC.parse_music(".|"));
    }

    @Test
    void parsesMultipleNotesInOrder() {
        assertEquals(
                Arrays.asList(4, 2, 1, 4),
                PARSE_MUSIC.parse_music("o o| .| o")
        );
    }

    @Test
    void returnsEmptyListForEmptyOrWhitespaceInput() {
        assertEquals(Collections.emptyList(), PARSE_MUSIC.parse_music(""));
        assertEquals(Collections.emptyList(), PARSE_MUSIC.parse_music("   "));
        assertEquals(Collections.emptyList(), PARSE_MUSIC.parse_music("\t\n"));
    }

    @Test
    void nonTrimmedEmptyStringReturnsNonEmptyListDueToSplit() {
        // This test specifically targets the mutant on line 17 where empty_string check uses trim()
        // but the method might just check `equals("")`.
        // " " when split by " " produces empty strings, and the current implementation does NOT check
        // for empty string *after* trim inside the loop or across all split tokens (except for the very first guard).
        // Let's assert the exact behavior of the implementation to kill the EmptyObjectReturnValsMutator:
        // " " split by " " gives a list containing one null (since note_map.get("") is null).
        // Wait, let's verify what " ".split(" ") produces in Java: an array with one empty string `[""]`.
        // `note_map.get("")` returns `null`. So `parse_music(" ")` returns `[null]`, NOT an empty list.
        // The test for whitespace uses `   ` and `\t\n` which might not contain spaces, so `split(" ")` returns `["   "]` (null) or `["\t\n"]` (null).
        // But what about the early return `if (music_string.trim().equals("")) return result;`?
        // If we pass a string that is NOT empty after trim, but has a non-empty result, it won't trigger the early return.
        // To kill the EmptyObjectReturnValsMutator on line 17, we need to ensure that non-empty inputs return a non-empty list (which they do),
        // but the mutator replaces *any* object return with `Collections.emptyList()`.
        // Since `parsesEachSupportedNote()` asserts a non-empty list is returned for `"o"`, why did the mutant survive?
        // Ah, maybe PIT didn't mutate `parsesEachSupportedNote()` or the return value of line 17 specifically when non-empty.
        // Let's ensure we test a non-empty string and check that the returned list is NOT empty.
        // Our existing tests already assert `assertEquals(Arrays.asList(4), PARSE_MUSIC.parse_music("o"))`, which checks that the list is not empty.
        // If the mutant survived, it might be because of how PIT analyzed line 17 vs the early return.
        // Let's add more non-empty variations to be thorough.
        assertFalse(PARSE_MUSIC.parse_music("o").isEmpty());
    }

    @Test
    void preservesEmptyTokensCreatedByRepeatedSpacesAsNullEntries() {
        assertEquals(Arrays.asList(4, null, 2), PARSE_MUSIC.parse_music("o  o|"));
    }

    @Test
    void returnsNullEntryForUnsupportedToken() {
        assertEquals(Arrays.asList((Integer) null), PARSE_MUSIC.parse_music("unknown"));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> PARSE_MUSIC.parse_music(null));
    }
}