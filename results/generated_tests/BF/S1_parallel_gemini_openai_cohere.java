package humaneval;

import humaneval.correct.BF;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BFTest {
    @Test
        public void test_gemini_0() {
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("Saturn", "Uranus"));
            ArrayList<String> actual = BF.bf("Jupiter", "Neptune");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_1() {
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("Venus"));
            ArrayList<String> actual = BF.bf("Earth", "Mercury");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_2() {
            ArrayList<String> expected = new ArrayList<>(Arrays.asList("Venus", "Earth", "Mars", "Jupiter", "Saturn"));
            ArrayList<String> actual = BF.bf("Mercury", "Uranus");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_3() {
            // Between Earth and Mars there are no planets
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = BF.bf("Earth", "Mars");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_4() {
            // Same planet provided twice should return empty list
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = BF.bf("Earth", "Earth");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_5() {
            // First planet is invalid
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = BF.bf("Pluto", "Earth");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_6() {
            // Second planet is invalid
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = BF.bf("Earth", "Pluto");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_7() {
            // Both planets are invalid
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = BF.bf("Pluto", "Ceres");
            assertEquals(expected, actual);
        }

    @Test
        public void test_gemini_8() {
            // Planet names are case-sensitive according to the list ("Mercury", etc.)
            ArrayList<String> expected = new ArrayList<>();
            ArrayList<String> actual = BF.bf("mercury", "venus");
            assertEquals(expected, actual);
        }

    @Test
        void test_openai_0() {
            assertEquals(Arrays.asList("Saturn", "Uranus"), BF.bf("Jupiter", "Neptune"));
            assertEquals(Arrays.asList("Venus"), BF.bf("Earth", "Mercury"));
            assertEquals(
                    Arrays.asList("Venus", "Earth", "Mars", "Jupiter", "Saturn"),
                    BF.bf("Mercury", "Uranus")
            );
        }

    @Test
        void test_openai_1() {
            assertEquals(BF.bf("Jupiter", "Neptune"), BF.bf("Neptune", "Jupiter"));
            assertEquals(BF.bf("Earth", "Mercury"), BF.bf("Mercury", "Earth"));
        }

    @Test
        void test_openai_2() {
            assertEquals(Collections.emptyList(), BF.bf("Mercury", "Venus"));
            assertEquals(Collections.emptyList(), BF.bf("Venus", "Mercury"));
            assertEquals(Collections.emptyList(), BF.bf("Earth", "Earth"));
        }

    @Test
        void test_openai_3() {
            assertEquals(
                    Arrays.asList("Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus"),
                    BF.bf("Mercury", "Neptune")
            );
            assertEquals(
                    Arrays.asList("Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus"),
                    BF.bf("Neptune", "Mercury")
            );
            assertEquals(Collections.emptyList(), BF.bf("Mercury", "Mercury"));
            assertEquals(Collections.emptyList(), BF.bf("Neptune", "Neptune"));
        }

    @Test
        void test_openai_4() {
            assertEquals(Collections.emptyList(), BF.bf("Pluto", "Earth"));
            assertEquals(Collections.emptyList(), BF.bf("Earth", "Pluto"));
            assertEquals(Collections.emptyList(), BF.bf("", "Earth"));
            assertEquals(Collections.emptyList(), BF.bf("Earth", ""));
            assertEquals(Collections.emptyList(), BF.bf("earth", "Mars"));
            assertEquals(Collections.emptyList(), BF.bf("Mars", "MARS"));
        }

    @Test
        void test_openai_5() {
            assertEquals(Collections.emptyList(), BF.bf(null, "Earth"));
            assertEquals(Collections.emptyList(), BF.bf("Earth", null));
            assertEquals(Collections.emptyList(), BF.bf(null, null));
        }

    @Test
        void test_openai_6() {
            assertInstanceOf(ArrayList.class, BF.bf("Mercury", "Earth"));
        }
}
