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
        
        // Boundary values (largest divisor strictly less than n)
        assertEquals(500, largestDivisor.largest_divisor(1000));
        assertEquals(500000, largestDivisor.largest_divisor(1000000));
        
        // Edge cases (prime numbers and small numbers)
        assertEquals(1, largestDivisor.largest_divisor(2));
        assertEquals(1, largestDivisor.largest_divisor(3));
        assertEquals(2, largestDivisor.largest_divisor(4)); // 4 % 2 == 0, so largest divisor is 2
        
        // Negative numbers
        assertEquals(5, largestDivisor.largest_divisor(-5));
        assertEquals(1, largestDivisor.largest_divisor(-1));
        assertEquals(2, largestDivisor.largest_divisor(-2));
    }
}