```java
package humaneval;

import humaneval.correct.EAT;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EATTest {

    @Test
    public void testExample1() {
        int[] result = EAT.eat(5, 6, 10);
        assertArrayEquals(new int[] {11, 4}, result);
    }