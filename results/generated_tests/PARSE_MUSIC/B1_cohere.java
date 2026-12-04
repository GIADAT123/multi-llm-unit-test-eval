package humaneval;

import humaneval.correct.PARSE_MUSIC;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PARSE_MUSICTest {

    @Test
    public void testParseMusicNormalCases() {
        List<Integer> expected = new ArrayList<>();
        expected.add(4);
        expected.add(2);
        expected.add(1);
        assertEquals(expected, PARSE_MUSIC.parse_music("o o| .|"));
    }

    @Test
    public void testParseMusicBoundaryValues() {
        List<Integer> expected = new ArrayList<>();
        expected.add(4);
        expected.add(2);
        expected.add(1);
        expected.add(4);
        assertEquals(expected, PARSE_MUSIC.parse_music("o o| .| o"));
    }

    @Test
    public void testParseMusicEdgeCases() {
        List<Integer> expected = new ArrayList<>();
        expected.add(4);
        expected.add(2);
        expected.add(1);
        expected.add(4);
        expected.add(2);
        assertEquals(expected, PARSE_MUSIC.parse_music("o o| .| o o|"));
    }

    @Test
    public void testParseMusicEmptyInput() {
        List<Integer> expected = new ArrayList<>();
        assertEquals(expected, PARSE_MUSIC.parse_music(""));
    }

    @Test
    public void testParseMusicNullInput() {
        List<Integer> expected = new ArrayList<>();
        assertEquals(expected, PARSE_MUSIC.parse_music(null));
    }

    @Test
    public void testParseMusicNegativeNumbers() {
        List<Integer> expected = new ArrayList<>();
        expected.add(4);
        expected.add(2);
        expected.add(1);
        expected.add(-1);
        assertEquals(expected, PARSE_MUSIC.parse_music("o o| .| -1"));
    }
}