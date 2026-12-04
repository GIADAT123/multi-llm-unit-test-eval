package humaneval;

import humaneval.correct.GET_MAX_TRIPLES;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GET_MAX_TRIPLESTest {

    @Test
    public void testGetMaxTriples_NormalCase() {
        // Example: n = 5, array = [1, 3, 7, 13, 21], valid triple (1, 7, 13) -> 1
        assertEquals(1, GET_MAX_TRIPLES.get_max_triples(5));
    }

    @Test
    public void testGetMaxTriples_LargerCase() {
        // For n = 6, array = [1, 3, 7, 13, 21, 31]
        // Let's verify via calculation or larger valid input
        assertEquals(4, GET_MAX_TRIPLES.get_max_triples(6));
    }

    @Test
    public void testGetMaxTriples_BoundaryValueThree() {
        // n = 3, array = [1, 3, 7], sum = 11 (not div by 3) -> 0
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(3));
    }

    @Test
    public void testGetMaxTriples_EdgeCaseOne() {
        // Less than 3 elements cannot form a triple
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(1));
    }

    @Test
    public void testGetMaxTriples_EdgeCaseTwo() {
        // Less than 3 elements cannot form a triple
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(2));
    }

    @Test
    public void testGetMaxTriples_EmptyInput() {
        // n = 0 should result in 0 triples (and array of size 0)
        assertEquals(0, GET_MAX_TRIPLES.get_max_triples(0));
    }

    @Test
    public void testGetMaxTriples_NegativeInput() {
        // According to the implementation, a negative n causes a NegativeArraySizeException
        assertThrows(NegativeArraySizeException.class, () -> {
            GET_MAX_TRIPLES.get_max_triples(-5);
        });
    }
}