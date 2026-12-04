package humaneval;

import humaneval.correct.MODP;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MODPTest {

    @Test
    public void testDocstringExample1() {
        // modp(3, 5) -> 2^3 % 5 = 8 % 5 = 3
        assertEquals(3, MODP.modp(3, 5));
    }

    @Test
    public void testDocstringExample2() {
        // modp(1101, 101) -> 2^1101 % 101 = 2
        assertEquals(2, MODP.modp(1101, 101));
    }

    @Test
    public void testDocstringExample3() {
        // modp(0, 101) -> 2^0 % 101 = 1 % 101 = 1
        assertEquals(1, MODP.modp(0, 101));
    }

    @Test
    public void testDocstringExample4() {
        // modp(3, 11) -> 2^3 % 11 = 8 % 11 = 8
        assertEquals(8, MODP.modp(3, 11));
    }

    @Test
    public void testDocstringExample5() {
        // modp(100, 101) -> 2^100 % 101 = 1 (Fermat's Little Theorem)
        assertEquals(1, MODP.modp(100, 101));
    }

    @Test
    public void testZeroExponent() {
        // 2^0 % p should always be 1 (for p > 1)
        assertEquals(1, MODP.modp(0, 7));
    }

    @Test
    public void testModulusOne() {
        // Anything modulo 1 is 0
        assertEquals(0, MODP.modp(5, 1));
    }

    @Test
    public void testLargeExponent() {
        // Tests performance and numerical stability of the loop for larger n
        int result = MODP.modp(10, 1000);
        assertEquals(1024 % 1000, result);
    }
}