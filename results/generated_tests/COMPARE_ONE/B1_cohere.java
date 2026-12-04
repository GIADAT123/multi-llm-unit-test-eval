package humaneval;

import humaneval.correct.COMPARE_ONE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class COMPARE_ONETest {

    @Test
    void testCompareOne_IntegerAndDouble() {
        Object result = COMPARE_ONE.compare_one(1, 2.5);
        assertEquals(2.5, result);
    }

    @Test
    void testCompareOne_StringAndDouble() {
        Object result = COMPARE_ONE.compare_one("2,3", 2.3);
        assertEquals("2,3", result);
    }

    @Test
    void testCompareOne_StringAndInteger() {
        Object result = COMPARE_ONE.compare_one("5,1", 6);
        assertEquals("6", result);
    }

    @Test
    void testCompareOne_EqualValues() {
        Object result = COMPARE_ONE.compare_one("1", 1);
        assertNull(result);
    }

    @Test
    void testCompareOne_NegativeNumbers() {
        Object result = COMPARE_ONE.compare_one(-2, -3);
        assertEquals(-2, result);
    }

    @Test
    void testCompareOne_BoundaryValues() {
        Object result = COMPARE_ONE.compare_one(Integer.MAX_VALUE, Double.MAX_VALUE);
        assertEquals(Double.MAX_VALUE, result);
    }

    @Test
    void testCompareOne_EdgeCase_EmptyString() {
        Object result = COMPARE_ONE.compare_one("", 0);
        assertEquals(0, result);
    }

    @Test
    void testCompareOne_EdgeCase_NullInput() {
        Object result = COMPARE_ONE.compare_one(null, null);
        assertNull(result);
    }
}