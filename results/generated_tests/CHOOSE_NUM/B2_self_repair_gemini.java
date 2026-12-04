package humaneval;

import humaneval.correct.CHOOSE_NUM;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CHOOSE_NUMTest {

    @Test
    public void testNormalRangeEvenTop() {
        // Range [12, 15], 15 is odd, so 14 is the biggest even number
        assertEquals(14, CHOOSE_NUM.choose_num(12, 15));
    }

    @Test
    public void testNormalRangeEvenTopAlternative() {
        // Range [12, 16], 16 is even, so 16 should be returned
        assertEquals(16, CHOOSE_NUM.choose_num(12, 16));
    }

    @Test
    public void testInvalidRangeXGreaterThanY() {
        // x > y should return -1
        assertEquals(-1, CHOOSE_NUM.choose_num(13, 12));
    }

    @Test
    public void testEqualOddNumbers() {
        // x == y and both are odd (e.g., [13, 13]) should return -1
        assertEquals(-1, CHOOSE_NUM.choose_num(13, 13));
    }

    @Test
    public void testEqualEvenNumbers() {
        // x == y and both are even (e.g., [12, 12]) should return 12
        assertEquals(12, CHOOSE_NUM.choose_num(12, 12));
    }

    @Test
    public void testSingleOddRange() {
        // Range [13, 14], top is 14 (even), should return 14
        assertEquals(14, CHOOSE_NUM.choose_num(13, 14));
    }
}