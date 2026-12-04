package humaneval;

import humaneval.correct.ADD;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ADDTest {

    @Test
    void testAddPositiveNumbers() {
        assertEquals(5, ADD.add(2, 3));
        assertEquals(12, ADD.add(5, 7));
    }

    @Test
    void testAddNegativeNumbers() {
        assertEquals(-3, ADD.add(-2, -1));
        assertEquals(-10, ADD.add(-5, -5));
    }

    @Test
    void testAddZero() {
        assertEquals(3, ADD.add(3, 0));
        assertEquals(0, ADD.add(0, 0));
    }

    @Test
    void testAddBoundaryValues() {
        assertEquals(Integer.MAX_VALUE, ADD.add(Integer.MAX_VALUE, 0));
        assertEquals(Integer.MIN_VALUE, ADD.add(Integer.MIN_VALUE, 0));
    }

    @Test
    void testAddEdgeCases() {
        assertEquals(0, ADD.add(-1, 1));
        assertEquals(1, ADD.add(1, -1));
    }
}