```java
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
    public void