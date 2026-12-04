package humaneval;

import humaneval.correct.CHANGE_BASE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CHANGE_BASETest {

    @Test
    void testChangeBase() {
        assertEquals("22", CHANGE_BASE.change_base(8, 3));
        assertEquals("1000", CHANGE_BASE.change_base(8, 2));
        assertEquals("111", CHANGE_BASE.change_base(7, 2));
        assertEquals("100", CHANGE_BASE.change_base(4, 2));
        assertEquals("10", CHANGE_BASE.change_base(2, 2));
        assertEquals("1", CHANGE_BASE.change_base(1, 2));
        assertEquals("0", CHANGE_BASE.change_base(0, 2));
        assertEquals("10000", CHANGE_BASE.change_base(16, 2));
        assertEquals("1000000", CHANGE_BASE.change_base(256, 2));
        assertEquals("1000000000", CHANGE_BASE.change_base(1024, 2));
    }

    @Test
    void testBoundaryValues() {
        assertEquals("1", CHANGE_BASE.change_base(1, 10));
        assertEquals("9", CHANGE_BASE.change_base(9, 10));
        assertEquals("0", CHANGE_BASE.change_base(0, 10));
        assertEquals("10", CHANGE_BASE.change_base(10, 10));
        assertEquals("100", CHANGE_BASE.change_base(100, 10));
    }

    @Test
    void testEdgeCases() {
        assertEquals("10", CHANGE_BASE.change_base(-1, 2));
        assertEquals("100", CHANGE_BASE.change_base(-2, 2));
        assertEquals("1000", CHANGE_BASE.change_base(-8, 2));
        assertEquals("10000", CHANGE_BASE.change_base(-16, 2));
    }

    @Test
    void testEmptyOrNullInputs() {
        assertThrows(ArithmeticException.class, () -> CHANGE_BASE.change_base(8, 0));
        assertThrows(ArithmeticException.class, () -> CHANGE_BASE.change_base(8, -1));
        assertThrows(ArithmeticException.class, () -> CHANGE_BASE.change_base(0, 0));
        assertThrows(ArithmeticException.class, () -> CHANGE_BASE.change_base(0, -1));
    }
}