package humaneval;

import humaneval.correct.ADD;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ADDTest {

    @Test
    public void testAddPositiveNumbers() {
        assertEquals(5, ADD.add(2, 3));
        assertEquals(12, ADD.add(5, 7));
    }

    @Test
    public void testAddNegativeNumbers() {
        assertEquals(-3, ADD.add(-2, -1));
        assertEquals(-10, ADD.add(-5, -5));
    }

    @Test
    public void testAddPositiveAndNegativeNumbers() {
        assertEquals(2, ADD.add(5, -3));
        assertEquals(-2, ADD.add(-5, 3));
    }

    @Test
    public void testAddZero() {
        assertEquals(3, ADD.add(0, 3));
        assertEquals(3, ADD.add(3, 0));
        assertEquals(0, ADD.add(0, 0));
    }

    @Test
    public void testAddBoundaryValues() {
        assertEquals(Integer.MAX_VALUE, ADD.add(Integer.MAX_VALUE, 0));
        assertEquals(Integer.MIN_VALUE, ADD.add(Integer.MIN_VALUE, 0));
    }
}