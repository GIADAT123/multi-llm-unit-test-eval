package humaneval;

import humaneval.correct.BF;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

public class BFTest {

    @Test
    public void testBF() {
        // Normal cases
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Saturn", "Uranus"));
        ArrayList<String> actual = BF.bf("Jupiter", "Neptune");
        assertEquals(expected, actual);

        expected = new ArrayList<>(Arrays.asList("Venus"));
        actual = BF.bf("Earth", "Mercury");
        assertEquals(expected, actual);

        expected = new ArrayList<>(Arrays.asList("Venus", "Earth", "Mars", "Jupiter", "Saturn"));
        actual = BF.bf("Mercury", "Uranus");
        assertEquals(expected, actual);

        // Boundary values (adjacent planets should have an empty list between them)
        expected = new ArrayList<>();
        actual = BF.bf("Mercury", "Venus");
        assertEquals(expected, actual);

        expected = new ArrayList<>();
        actual = BF.bf("Earth", "Mars");
        assertEquals(expected, actual);

        // More boundary values
        expected = new ArrayList<>(Arrays.asList("Venus", "Earth", "Mars"));
        actual = BF.bf("Mercury", "Jupiter");
        assertEquals(expected, actual);

        expected = new ArrayList<>(Arrays.asList("Earth", "Mars", "Jupiter", "Saturn", "Uranus"));
        actual = BF.bf("Venus", "Neptune");
        assertEquals(expected, actual);

        // Reverse order cases (should still work properly due to symmetry in implementation)
        expected = new ArrayList<>(Arrays.asList("Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus"));
        actual = BF.bf("Neptune", "Mercury");
        assertEquals(expected, actual);

        expected = new ArrayList<>(Arrays.asList("Earth", "Mars", "Jupiter", "Saturn"));
        actual = BF.bf("Uranus", "Venus");
        assertEquals(expected, actual);

        // Invalid planet names
        expected = new ArrayList<>();
        actual = BF.bf("Pluto", "Mars");
        assertEquals(expected, actual);

        expected = new ArrayList<>();
        actual = BF.bf("Earth", "Pluto");
        assertEquals(expected, actual);

        // Empty/null inputs
        expected = new ArrayList<>();
        actual = BF.bf("", "");
        assertEquals(expected, actual);

        expected = new ArrayList<>();
        actual = BF.bf(null, null);
        assertEquals(expected, actual);

        expected = new ArrayList<>();
        actual = BF.bf("Earth", null);
        assertEquals(expected, actual);

        expected = new ArrayList<>();
        actual = BF.bf(null, "Mars");
        assertEquals(expected, actual);
    }
}