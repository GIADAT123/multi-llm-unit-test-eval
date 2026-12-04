```java
package humaneval;

import humaneval.correct.NEXT_SMALLEST;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NEXT_SMALLESTTest {

    @Test
    public void testStandardListOrdered() {
        int[] input = {1, 2, 3, 4, 5};
        assertEquals(2, NEXT_SMALLEST.next_smallest(input));