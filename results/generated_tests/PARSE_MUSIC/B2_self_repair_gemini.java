package humaneval;

import humaneval.correct.PARSE_MUSIC;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PARSE_MUSICTest {

    @Test
    public void testEmptyString() {
        List<Integer> result = PARSE_MUSIC.parse_music("");
        assertNotNull(result, "Result should not be null");
        assertTrue(result.isEmpty(), "Empty string should return an empty list");
    }

    @Test
    public void testWhitespaceString() {
        List<Integer> result = PARSE_MUSIC.parse_music("   ");
        assertNotNull(result, "Result should not be null");
        assertTrue(result.isEmpty(), "Whitespace-only string should return an empty list");
    }

    @Test
    public void testSingleNotes() {
        assertEquals(List.of(4), PARSE_MUSIC.parse_music("o"));
        assertEquals(List.of(2), PARSE_MUSIC.parse_music("o|"));
        assertEquals(List.of(1), PARSE_MUSIC.parse_music(".|"));
    }

    @Test
    public void testMultipleNotesMixed() {
        String music = "o o| .| o| o";
        List<Integer> expected = List.of(4, 2, 1, 2, 4);
        List<Integer> result = PARSE_MUSIC.parse_music(music);
        assertEquals(expected, result, "Should correctly map all musical notes to their beat values");
    }

    @Test
    public void testMultipleSameNotes() {
        String music = "o o o o";
        List<Integer> expected = List.of(4, 4, 4, 4);
        List<Integer> result = PARSE_MUSIC.parse_music(music);
        assertEquals(expected, result, "Should correctly parse repeated notes");
    }
}