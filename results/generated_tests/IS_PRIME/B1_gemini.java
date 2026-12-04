package humaneval;

import humaneval.correct.IS_PRIME;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_PRIMETest {

    @Test
    public void testNegativeNumbers() {
        assertFalse(IS_PRIME.is_prime(-1));
        assertFalse(IS_PRIME.is_prime(-5));
        assertFalse(IS_PRIME.is_prime(Integer.MIN_VALUE));
    }

    @Test
    public void testBoundaryValuesLessThanTwo() {
        assertFalse(IS_PRIME.is_prime(0));
        assertFalse(IS_PRIME.is_prime(1));
    }

    @Test
    public void testSmallestPrimes() {
        assertTrue(IS_PRIME.is_prime(2));
        assertTrue(IS_PRIME.is_prime(3));
    }

    @Test
    public void testCompositeNumbers() {
        assertFalse(IS_PRIME.is_prime(4));
        assertFalse(IS_PRIME.is_prime(6));
        assertFalse(IS_PRIME.is_prime(8));
        assertFalse(IS_PRIME.is_prime(9));
        assertFalse(IS_PRIME.is_prime(15));
    }

    @Test
    public void testNormalPrimes() {
        assertTrue(IS_PRIME.is_prime(5));
        assertTrue(IS_PRIME.is_prime(7));
        assertTrue(IS_PRIME.is_prime(11));
        assertTrue(IS_PRIME.is_prime(13));
        assertTrue(IS_PRIME.is_prime(17));
        assertTrue(IS_PRIME.is_prime(19));
    }
}