package humaneval;

import humaneval.correct.GET_MAX_TRIPLES;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GET_MAX_TRIPLESTest {

    @Test
    public void testGetMaxTriples_NormalCase() {
        assertEquals(1, GET_MAX_TRIPLES.get_max_triples(5));
    }

    @Test
    public void testGetMaxTriples_BoundaryValue() {
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(3));
    }

    @Test
    public void testGetMaxTriples_EdgeCase() {
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(1));
    }

    @Test
    public void testGetMaxTriples_EmptyInput() {
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(0));
    }

    @Test
    public void testGetMaxTriples_NegativeInput() {
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(-5));
    }
}