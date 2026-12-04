package humaneval;

import humaneval.correct.BF;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

public class BFTest {

    @Test
    public void testBF() {
        BF bf = new BF();

        // Normal cases
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Saturn", "Uranus"));
        ArrayList<String> actual = bf.bf("Jupiter", "Neptune");
        assertEquals(expected, actual);

        expected = new ArrayList<>(Arrays.asList("Venus"));
        actual = bf.bf("Earth", "Mercury");
        assertEquals(expected, actual);

        expected = new ArrayList<>(Arrays.asList("Venus", "Earth", "Mars", "Jupiter", "Saturn"));
        actual = bf.bf("Mercury", "Uranus");
        assertEquals(expected, actual);

        // Boundary values
        expected = new ArrayList<>(Arrays.asList("Venus", "Earth", "Mars"));
        actual = bf.bf("Mercury", "Jupiter");
        assertEquals(expected, actual);

        expected = new ArrayList<>(Arrays.asList("Earth", "Mars", "Jupiter", "Saturn", "Uranus"));
        actual = bf.bf("Venus", "Neptune");
        assertEquals(expected, actual);

        // Edge cases
        expected = new ArrayList<>();
        actual = bf.bf("Neptune", "Mercury");
        assertEquals(expected, actual);

        expected = new ArrayList<>();
        actual = bf.bf("Uranus", "Venus");
        assertEquals(expected, actual);

        // Empty/null inputs
        expected = new ArrayList<>();
        actual = bf.bf("", "");
        assertEquals(expected, actual);

        expected = new ArrayList<>();
        actual = bf.bf(null, null);
        assertEquals(expected, actual);

        // Negative numbers
        expected = new ArrayList<>();
        actual = bf.bf("Mercury", "Venus");
        assertEquals(expected, actual);

        expected = new ArrayList<>();
        actual = bf.bf("Earth", "Mars");
        assertEquals(expected, actual);
    }
}