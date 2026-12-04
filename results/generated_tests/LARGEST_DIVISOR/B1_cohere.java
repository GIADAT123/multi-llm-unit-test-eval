package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.LARGEST_DIVISOR;

public class LARGEST_DIVISORTest {

    @Test
    public void testLargestDivisor() {
        LARGEST_DIVISOR largestDivisor = new LARGEST_DIVISOR();
        
        // Normal cases
        assertEquals(4, largestDivisor.largest_divisor(8));
        assertEquals(3, largestDivisor.largest_divisor(9));
        assertEquals(1, largestDivisor.largest_divisor(1));
        
        // Boundary values
        assertEquals(1000, largestDivisor.largest_divisor(1000));
        assertEquals(1000000, largestDivisor.largest_divisor(1000000));
        
        // Edge cases
        assertEquals(1, largestDivisor.largest_divisor(2));
        assertEquals(1, largestDivisor.largest_divisor(3));
        assertEquals(1, largestDivisor.largest_divisor(4));
        
        // Negative numbers
        assertEquals(5, largestDivisor.largest_divisor(-5));
        assertEquals(1, largestDivisor.largest_divisor(-1));
        assertEquals(2, largestDivisor.largest_divisor(-2));
    }
}