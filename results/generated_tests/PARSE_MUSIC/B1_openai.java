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