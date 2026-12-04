package humaneval;

import humaneval.correct.BF;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class BFTest {

    @Test
    void returnsPlanetsBetweenNamesInIncreasingOrder() {
        assertEquals(Arrays.asList("Saturn", "Uranus"), BF.bf("Jupiter", "Neptune"));
        assertEquals(Arrays.asList("Venus"), BF.bf("Earth", "Mercury"));
        assertEquals(
                Arrays.asList("Venus", "Earth", "Mars", "Jupiter", "Saturn"),
                BF.bf("Mercury", "Uranus")
        );
    }

    @Test
    void returnsSamePlanetsBetweenNamesInEitherArgumentOrder() {
        assertEquals(BF.bf("Jupiter", "Neptune"), BF.bf("Neptune", "Jupiter"));
        assertEquals(BF.bf("Earth", "Mercury"), BF.bf("Mercury", "Earth"));
    }

    @Test
    void returnsEmptyListForAdjacentOrIdenticalPlanets() {
        assertEquals(Collections.emptyList(), BF.bf("Mercury", "Venus"));
        assertEquals(Collections.emptyList(), BF.bf("Venus", "Mercury"));
        assertEquals(Collections.emptyList(), BF.bf("Earth", "Earth"));
    }

    @Test
    void returnsPlanetsBetweenBoundaryPlanets() {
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
    void returnsEmptyListWhenEitherNameIsInvalid() {
        assertEquals(Collections.emptyList(), BF.bf("Pluto", "Earth"));
        assertEquals(Collections.emptyList(), BF.bf("Earth", "Pluto"));
        assertEquals(Collections.emptyList(), BF.bf("", "Earth"));
        assertEquals(Collections.emptyList(), BF.bf("Earth", ""));
        assertEquals(Collections.emptyList(), BF.bf("earth", "Mars"));
        assertEquals(Collections.emptyList(), BF.bf("Mars", "MARS"));
    }

    @Test
    void returnsEmptyListWhenEitherNameIsNull() {
        assertEquals(Collections.emptyList(), BF.bf(null, "Earth"));
        assertEquals(Collections.emptyList(), BF.bf("Earth", null));
        assertEquals(Collections.emptyList(), BF.bf(null, null));
    }

    @Test
    void returnsAnArrayList() {
        assertInstanceOf(ArrayList.class, BF.bf("Mercury", "Earth"));
    }
}