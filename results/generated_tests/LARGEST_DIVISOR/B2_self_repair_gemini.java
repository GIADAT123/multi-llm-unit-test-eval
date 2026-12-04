package humaneval;

import humaneval.correct.LARGEST_DIVISOR;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LARGEST_DIVISORTest {

    @Test
    public void testPrimeNumber() {
        // 7 is a prime number, its largest divisor strictly less than 7 is 1
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(7));
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(13));
    }

    @Test
    public void testCompositeNumber() {
        // 15 is divisible by 5, 3, 1. The largest less than 15 is 5.
        assertEquals(5, LARGEST_DIVISOR.largest_divisor(15));
        
        // 10 is divisible by 5, 2, 1. The largest less than 10 is 5.
        assertEquals(5, LARGEST_DIVISOR.largest_divisor(10));
        
        // 4 is divisible by 2, 1. The largest less than 4 is 2.
        assertEquals(2, LARGEST_DIVISOR.largest_divisor(4));
    }

    @Test
    public void testEvenNumbers() {
        // For an even number n, n/2 is typically the largest divisor less than n
        assertEquals(50, LARGEST_DIVISOR.largest_divisor(100));
        // For 6, the divisors less than 6 are 3, 2, 1. The largest is 3.
        assertEquals(3, LARGEST_DIVISOR.largest_divisor(6));
    }

    @Test
    public void testBoundaryValueTwo() {
        // For n = 2, the loop checks i = 1, which returns 1.
        assertEquals(1, LARGEST_DIVISOR.largest_divisor(2));
    }
}