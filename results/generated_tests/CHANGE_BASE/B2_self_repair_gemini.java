package humaneval;

import humaneval.correct.CHANGE_BASE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CHANGE_BASETest {

    @Test
    public void testExample1() {
        assertEquals("22", CHANGE_BASE.change_base(8, 3));
    }

    @Test
    public void testExample2() {
        assertEquals("1000", CHANGE_BASE.change_base(8, 2));
    }

    @Test
    public void testExample3() {
        assertEquals("111", CHANGE_BASE.change_base(7, 2));
    }

    @Test
    public void testDifferentBases() {
        assertEquals("21", CHANGE_BASE.change_base(7, 3));
        assertEquals("12", CHANGE_BASE.change_base(5, 3));
        assertEquals("10", CHANGE_BASE.change_base(4, 4));
        assertEquals("5", CHANGE_BASE.change_base(5, 8));
    }

    @Test
    public void testSingleDigitResult() {
        assertEquals("3", CHANGE_BASE.change_base(3, 7));
        assertEquals("1", CHANGE_BASE.change_base(1, 2));
    }

    @Test
    public void testZeroInput() {
        // According to the while (x > 0) logic, x = 0 returns an empty string.
        assertEquals("", CHANGE_BASE.change_base(0, 2));
    }
}