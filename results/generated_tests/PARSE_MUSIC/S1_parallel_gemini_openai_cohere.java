package humaneval;

import humaneval.correct.PARSE_MUSIC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PARSE_MUSICTest {
    @Test
        public void test_gemini_0() {
            List<Integer> result = PARSE_MUSIC.parse_music("");
            assertTrue(result.isEmpty(), "Empty string should return an empty list");
        }

    @Test
        public void test_gemini_1() {
            List<Integer> result = PARSE_MUSIC.parse_music("   ");
            assertTrue(result.isEmpty(), "Whitespace-only string should return an empty list");
        }

    @Test
        public void test_gemini_2() {
            assertEquals(List.of(4), PARSE_MUSIC.parse_music("o"));
            assertEquals(List.of(2), PARSE_MUSIC.parse_music("o|"));
            assertEquals(List.of(1), PARSE_MUSIC.parse_music(".|"));
        }

    @Test
        public void test_gemini_3() {
            String music = "o o| .| o| o";
            List<Integer> expected = List.of(4, 2, 1, 2, 4);
            List<Integer> result = PARSE_MUSIC.parse_music(music);
            assertEquals(expected, result, "Should correctly map all musical notes to their beat values");
        }

    @Test
        public void test_gemini_4() {
            String music = "o o o o";
            List<Integer> expected = List.of(4, 4, 4, 4);
            List<Integer> result = PARSE_MUSIC.parse_music(music);
            assertEquals(expected, result, "Should correctly parse repeated notes");
        }

    @Test
        void test_openai_0() {
            assertEquals(Arrays.asList(4), PARSE_MUSIC.parse_music("o"));
            assertEquals(Arrays.asList(2), PARSE_MUSIC.parse_music("o|"));
            assertEquals(Arrays.asList(1), PARSE_MUSIC.parse_music(".|"));
        }

    @Test
        void test_openai_1() {
            assertEquals(
                    Arrays.asList(4, 2, 1, 4),
                    PARSE_MUSIC.parse_music("o o| .| o")
            );
        }

    @Test
        void test_openai_2() {
            assertEquals(Collections.emptyList(), PARSE_MUSIC.parse_music(""));
            assertEquals(Collections.emptyList(), PARSE_MUSIC.parse_music("   "));
            assertEquals(Collections.emptyList(), PARSE_MUSIC.parse_music("\t\n"));
        }

    @Test
        void test_openai_3() {
            assertEquals(Arrays.asList(4, null, 2), PARSE_MUSIC.parse_music("o  o|"));
        }

    @Test
        void test_openai_4() {
            assertEquals(Arrays.asList((Integer) null), PARSE_MUSIC.parse_music("unknown"));
        }

    @Test
        void test_openai_5() {
            assertThrows(NullPointerException.class, () -> PARSE_MUSIC.parse_music(null));
        }

    @Test
        public void test_cohere_0() {
            List<Integer> expected = new ArrayList<>();
            expected.add(4);
            expected.add(2);
            expected.add(1);
            assertEquals(expected, PARSE_MUSIC.parse_music("o o| .|"));
        }

    @Test
        public void test_cohere_1() {
            List<Integer> expected = new ArrayList<>();
            expected.add(4);
            expected.add(2);
            expected.add(1);
            expected.add(4);
            assertEquals(expected, PARSE_MUSIC.parse_music("o o| .| o"));
        }

    @Test
        public void test_cohere_2() {
            List<Integer> expected = new ArrayList<>();
            expected.add(4);
            expected.add(2);
            expected.add(1);
            expected.add(4);
            expected.add(2);
            assertEquals(expected, PARSE_MUSIC.parse_music("o o| .| o o|"));
        }

    @Test
        public void test_cohere_3() {
            List<Integer> expected = new ArrayList<>();
            assertEquals(expected, PARSE_MUSIC.parse_music(""));
        }
}
