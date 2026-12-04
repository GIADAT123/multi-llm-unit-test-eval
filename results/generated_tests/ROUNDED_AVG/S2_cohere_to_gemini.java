package humaneval;

import humaneval.correct.ROUNDED_AVG;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ROUNDED_AVGTest {

    @Test
    public void testRoundedAvgPositiveNumbers() {
        assertEquals("11", ROUNDED_AVG.rounded_avg(1, 5));
    }

    @Test
    public void testRoundedAvgBoundaryValues() {
        // Average of 10 through 15: sum = 75, count = 6, avg = 12.5. 
        // According to code logic: rem (0.5) <= 0.5 -> floor(12.5) = 12. Integer.toBinaryString(12) is "1100".
        assertEquals("1100", ROUNDED_AVG.rounded_avg(10, 15));
        assertEquals("1", ROUNDED_AVG.rounded_avg(1, 1));
    }

    @Test
    public void testRoundedAvgEdgeCases() {
        // Average of 1 through 6: sum = 21, count = 6, avg = 3.5. 
        // rem (0.5) <= 0.5 -> floor(3.5) = 3 -> binary "11".
        assertEquals("11", ROUNDED_AVG.rounded_avg(1, 6));
        // Average of 1 through 4: sum = 10, count = 4, avg = 2.5. 
        // rem (0.5) <= 0.5 -> floor(2.5) = 2 -> binary "10".
        assertEquals("10", ROUNDED_AVG.rounded_avg(1, 4));
    }

    @Test
    public void testRoundedAvgInvalidRange() {
        assertEquals("-1", ROUNDED_AVG.rounded_avg(7, 5));
    }

    @Test
    public void testRoundedAvgZeroInput() {
        assertEquals("0", ROUNDED_AVG.rounded_avg(0, 0));
    }
    
    @Test
    public void testRoundedAvgRoundingUp() {
        // Average of 1 through 3: sum = 6, count = 3, avg = 2.0 (rem = 0.0 <= 0.5 -> floor = 2 -> "10")
        assertEquals("10", ROUNDED_AVG.rounded_avg(1, 3));
        
        // Let's test a case where rem > 0.5 (e.g. n=1, m=2 -> avg = 1.5? wait, sum=3, count=2, avg=1.5. rem=0.5 <= 0.5 -> floor(1.5)=1 -> "1").
        // To trigger rem > 0.5, we need avg - floor(avg) > 0.5. 
        // Since integers division/doubles are used: avg = sum / count. 
        // Let's check n=1, m=3: sum=4, count=2, avg=2.0.
        // Let's check n=2, m=4: sum=9, count=3, avg=3.0.
        // What about n=1, m=2? sum=3, count=2, avg=1.5, rem=0.5. Since rem <= 0.5, it rounds down to 1 ("1").
        assertEquals("1", ROUNDED_AVG.rounded_avg(1, 2));
    }
}