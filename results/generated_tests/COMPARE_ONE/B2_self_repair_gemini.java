package humaneval;

import humaneval.correct.COMPARE_ONE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class COMPARE_ONETest {

    @Test
    public void testCompareIntegerAndDouble() {
        Object result = COMPARE_ONE.compare_one(1, 2.5);
        assertEquals(2.5, result);
    }

    @Test
    public void testCompareIntegerAndStringCommaDecimal() {
        Object result = COMPARE_ONE.compare_one(1, "2,3");
        assertEquals("2,3", result);
    }

    @Test
    public void testCompareStringCommaDecimalAndStringInteger() {
        Object result = COMPARE_ONE.compare_one("5,1", "6");
        assertEquals("6", result);
    }

    @Test
    public void testCompareStringAndIntegerEqualValues() {
        Object result = COMPARE_ONE.compare_one("1", 1);
        assertNull(result);
    }

    @Test
    public void testCompareStringDotDecimalAndInteger() {
        Object result = COMPARE_ONE.compare_one("3.5", 2);
        assertEquals("3.5", result);
    }

    @Test
    public void testCompareEqualValuesSameType() {
        Object result = COMPARE_ONE.compare_one(5, 5);
        assertNull(result);
    }

    @Test
    public void testCompareEqualValuesDifferentTypes() {
        Object result = COMPARE_ONE.compare_one(2.0, 2);
        assertNull(result);
    }

    @Test
    public void testCompareNegativeNumbers() {
        Object result = COMPARE_ONE.compare_one(-1, -2.5);
        assertEquals(-1, result);
    }

    @Test
    public void testCompareNegativeStringsWithCommas() {
        Object result = COMPARE_ONE.compare_one("-1,5", "-2,0");
        assertEquals("-1,5", result);
    }

    @Test
    public void testCompareFirstGreaterStrictly() {
        // Specifically tests temp_a > temp_b returning `a` to target boundary conditions
        Object result = COMPARE_ONE.compare_one(3, 2);
        assertEquals(3, result);
    }
}