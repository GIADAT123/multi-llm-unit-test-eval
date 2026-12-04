package humaneval;

import humaneval.correct.GREATEST_COMMON_DIVISOR;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GREATEST_COMMON_DIVISORTest {

    @Test
    public void testStandardCases() {
        assertEquals(3, GREATEST_COMMON_DIVISOR.greatest_common_divisor(3, 9));
        assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(3, 5));
        assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(10, 15));
        assertEquals(7, GREATEST_COMMON_DIVISOR.greatest_common_divisor(49, 14));
    }

    @Test
    public void testCoprimeNumbers() {
        assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(17, 19));
        assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(8, 9));
    }

    @Test
    public void testOneNumberIsMultipleOfOther() {
        assertEquals(10, GREATEST_COMMON_DIVISOR.greatest_common_divisor(10, 100));
        assertEquals(4, GREATEST_COMMON_DIVISOR.greatest_common_divisor(24, 4));
    }

    @Test
    public void testWithZero() {
        assertEquals(5, GREATEST_COMMON_DIVISOR.greatest_common_divisor(5, 0));
        assertEquals(12, GREATEST_COMMON_DIVISOR.greatest_common_divisor(0, 12));
    }

    @Test
    public void testIdenticalNumbers() {
        assertEquals(7, GREATEST_COMMON_DIVISOR.greatest_common_divisor(7, 7));
        assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(1, 1));
    }

    @Test
    public void testLargeNumbers() {
        assertEquals(1024, GREATEST_COMMON_DIVISOR.greatest_common_divisor(1024 * 3, 1024 * 5));
        assertEquals(1, GREATEST_COMMON_DIVISOR.greatest_common_divisor(1000000, 999999));
    }
}