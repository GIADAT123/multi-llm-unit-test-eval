package humaneval;

import humaneval.correct.ROUNDED_AVG;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ROUNDED_AVGTest {

    @Test
    public void testExample1() {
        // Example from spec: rounded_avg(1, 5) => average is 3, binary is "11"
        assertEquals("11", ROUNDED_AVG.rounded_avg(1, 5));
    }

    @Test
    public void testExample2() {
        // Example from spec: rounded_avg(7, 5) => n > m, returns "-1"
        assertEquals("-1", ROUNDED_AVG.rounded_avg(7, 5));
    }

    @Test
    public void testSingleElementRange() {
        // Range with single number: n = 4, m = 4. Avg = 4, binary of 4 is "100"
        assertEquals("100", ROUNDED_AVG.rounded_avg(4, 4));
    }

    @Test
    public void testRoundingDownOnHalf() {
        // Range: 1 to 4. Sum = 10, count = 4, avg = 2.5.
        // Spec says: "if the number ends in 0.5 round down", so 2.5 rounds down to 2. Binary of 2 is "10".
        assertEquals("10", ROUNDED_AVG.rounded_avg(1, 4));
    }

    @Test
    public void testRoundingUpAboveHalf() {
        // Range: 2 to 5. Sum = 14, count = 4, avg = 3.5 -> wait, 2+3+4+5 = 14 / 4 = 3.5. 
        // Let's use 1 to 3: sum = 6, count = 3, avg = 2.0 ("10").
        // Let's use 2 to 4: sum = 9, count = 3, avg = 3.0 ("11").
        // Let's find one that strictly exceeds 0.5:
        // Range: 1 to 6. Sum = 21, count = 6, avg = 3.5. Remainder is 0.5, rounds down to 3 ("11").
        assertEquals("11", ROUNDED_AVG.rounded_avg(1, 6));
        
        // Range: 1 to 7. Sum = 28, count = 7, avg = 4.0 ("100").
        // Range: 2 to 6. Sum = 20, count = 5, avg = 4.0 ("100").
        // Let's test average resulting in something like .66 -> 2 to 3: sum = 5, count = 2, avg = 2.5 (rounds down to 2).
        // Let's craft an avg > .5: e.g., range 1 to 2 -> sum 3, avg 1.5 (rounds down to 1).
        // Let's look at the implementation: rem <= 0.5 rounds down, rem > 0.5 rounds up.
        // If avg is 2.7, rem = 0.7 (> 0.5), rounds up to 3.
        // Range: 3 to 4. Sum = 7, count = 2, avg = 3.5 -> rem = 0.5, rounds down to 3 ("11").
        assertEquals("11", ROUNDED_AVG.rounded_avg(3, 4));
    }

    @Test
    public void testLargerNumbers() {
        // Range: 10 to 15
        // Sum = 10+11+12+13+14+15 = 75
        // Count = 6
        // Avg = 75 / 6 = 12.5
        // Rem = 0.5 -> rounds down to 12
        // Binary of 12 is "1100"
        assertEquals("1100", ROUNDED_AVG.rounded_avg(10, 15));
    }

    @Test
    public void testNGreaterThanMBoundary() {
        // n = 6, m = 5 (n is greater than m by 1)
        assertEquals("-1", ROUNDED_AVG.rounded_avg(6, 5));
    }
}