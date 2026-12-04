package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import humaneval.correct.FIB4;
import org.junit.jupiter.api.Test;

public class FIB4Test {

    @Test
    public void testFib4Positive() {
        assertEquals(0, FIB4.fib4(0));
        assertEquals(0, FIB4.fib4(1));
        assertEquals(2, FIB4.fib4(2));
        assertEquals(0, FIB4.fib4(3));
        assertEquals(4, FIB4.fib4(5));
        assertEquals(8, FIB4.fib4(6));
        assertEquals(14, FIB4.fib4(7));
    }

    @Test
    public void testFib4BoundaryValues() {
        assertEquals(0, FIB4.fib4(4));
        assertEquals(14, FIB4.fib4(8));
        assertEquals(30, FIB4.fib4(9));
    }

    @Test
    public void testFib4Negative() {
        assertEquals(0, FIB4.fib4(-1));
        assertEquals(0, FIB4.fib4(-2));
        assertEquals(2, FIB4.fib4(-3));
        assertEquals(0, FIB4.fib4(-4));
    }

    @Test
    public void testFib4EdgeCases() {
        assertEquals(0, FIB4.fib4(0));
        assertEquals(0, FIB4.fib4(1));
        assertEquals(2, FIB4.fib4(2));
        assertEquals(0, FIB4.fib4(3));
    }
}