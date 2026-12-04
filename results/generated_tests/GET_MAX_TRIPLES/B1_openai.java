package humaneval;

import humaneval.correct.GET_MAX_TRIPLES;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GET_MAX_TRIPLESTest {

    @Test
    void returnsZeroWhenThereAreFewerThanThreeElements() {
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(1));
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(2));
    }

    @Test
    void returnsExampleResult() {
        assertEquals(1, GET_MAX_TRIPLES.get_max_triples(5));
    }

    @Test
    void countsTriplesForSmallPositiveInputs() {
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(3));
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(4));
        assertEquals(4, GET_MAX_TRIPLES.get_max_triples(6));
    }

    @Test
    void countsTriplesByResidueClassesForLargerInputs() {
        assertEquals(20, GET_MAX_TRIPLES.get_max_triples(9));
        assertEquals(35, GET_MAX_TRIPLES.get_max_triples(10));
    }

    @Test
    void zeroLengthInputReturnsZero() {
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(0));
    }
}