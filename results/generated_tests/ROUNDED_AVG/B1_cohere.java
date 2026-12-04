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
    public void testRoundedAvgNegativeNumbers() {
        assertEquals("11", ROUNDED_AVG.rounded_avg(-5, -1));
    }

    @Test
    public void testRoundedAvgBoundaryValues() {
        assertEquals("100", ROUNDED_AVG.rounded_avg(10, 15));
        assertEquals("1", ROUNDED_AVG.rounded_avg(1, 1));
    }

    @Test
    public void testRoundedAvgEdgeCases() {
        assertEquals("11", ROUNDED_AVG.rounded_avg(1, 6));
        assertEquals("10", ROUNDED_AVG.rounded_avg(1, 4));
    }

    @Test
    public void testRoundedAvgNegativeInput() {
        assertEquals("-1", ROUNDED_AVG.rounded_avg(7, 5));
    }

    @Test
    public void testRoundedAvgZeroInput() {
        assertEquals("0", ROUNDED_AVG.rounded_avg(0, 0));
    }
}