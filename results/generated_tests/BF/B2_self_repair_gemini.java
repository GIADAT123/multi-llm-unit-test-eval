package humaneval;

import humaneval.correct.BF;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class BFTest {

    @Test
    public void testExampleJupiterNeptune() {
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Saturn", "Uranus"));
        ArrayList<String> actual = BF.bf("Jupiter", "Neptune");
        assertEquals(expected, actual);
    }

    @Test
    public void testExampleEarthMercury() {
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Venus"));
        ArrayList<String> actual = BF.bf("Earth", "Mercury");
        assertEquals(expected, actual);
    }

    @Test
    public void testExampleMercuryUranus() {
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Venus", "Earth", "Mars", "Jupiter", "Saturn"));
        ArrayList<String> actual = BF.bf("Mercury", "Uranus");
        assertEquals(expected, actual);
    }

    @Test
    public void testAdjacentPlanets() {
        // Between Earth and Mars there are no planets
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = BF.bf("Earth", "Mars");
        assertEquals(expected, actual);
    }

    @Test
    public void testSamePlanet() {
        // Same planet provided twice should return empty list
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = BF.bf("Earth", "Earth");
        assertEquals(expected, actual);
    }

    @Test
    public void testInvalidPlanetFirst() {
        // First planet is invalid
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = BF.bf("Pluto", "Earth");
        assertEquals(expected, actual);
    }

    @Test
    public void testInvalidPlanetSecond() {
        // Second planet is invalid
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = BF.bf("Earth", "Pluto");
        assertEquals(expected, actual);
    }

    @Test
    public void testBothInvalidPlanets() {
        // Both planets are invalid
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = BF.bf("Pluto", "Ceres");
        assertEquals(expected, actual);
    }

    @Test
    public void testCaseSensitivity() {
        // Planet names are case-sensitive according to the list ("Mercury", etc.)
        ArrayList<String> expected = new ArrayList<>();
        ArrayList<String> actual = BF.bf("mercury", "venus");
        assertEquals(expected, actual);
    }

    @Test
    public void testReverseOrderPlanets() {
        // Testing when planet2 appears before planet1 in the list to kill ConditionalsBoundaryMutator on index comparisons
        ArrayList<String> expected = new ArrayList<>(Arrays.asList("Venus", "Earth", "Mars", "Jupiter", "Saturn"));
        ArrayList<String> actual = BF.bf("Uranus", "Mercury");
        assertEquals(expected, actual);
    }
}