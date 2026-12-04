package humaneval;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import humaneval.correct.COUNT_UPPER;

public class COUNT_UPPERTest {

    @Test
    public void testCountUpper() {
        assertEquals(1, COUNT_UPPER.count_upper("aBCdEf"));
        assertEquals(0, COUNT_UPPER.count_upper("abcdefg"));
        assertEquals(0, COUNT_UPPER.count_upper("dBBE"));
        assertEquals(0, COUNT_UPPER.count_upper(""));
        assertEquals(0, COUNT_UPPER.count_upper(null));
        assertEquals(2, COUNT_UPPER.count_upper("AABB"));
        assertEquals(1, COUNT_UPPER.count_upper("aAbBcCdDeE"));
        assertEquals(0, COUNT_UPPER.count_upper("1234567890"));
    }
}