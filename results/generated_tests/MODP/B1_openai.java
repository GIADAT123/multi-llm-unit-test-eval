package humaneval;

import humaneval.correct.MODP;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MODPTest {

    @Test
    void matchesDocumentedExamples() {
        assertEquals(3, MODP.modp(3, 5));
        assertEquals(2, MODP.modp(1101, 101));
        assertEquals(1, MODP.modp(0, 101));
        assertEquals(8, MODP.modp(3, 11));
        assertEquals(1, MODP.modp(100, 101));
    }

    @Test
    void handlesSmallExponents() {
        assertEquals(1, MODP.modp(0, 7));
        assertEquals(2, MODP.modp(1, 7));
        assertEquals(4, MODP.modp(2, 7));
        assertEquals(0, MODP.modp(0, 1));
    }

    @Test
    void handlesModuliLargerThanIntermediatePowers() {
        assertEquals(16, MODP.modp(4, 100));
        assertEquals(32, MODP.modp(5, 1000));
    }

    @Test
    void handlesNegativeExponentAsZeroIterations() {
        assertEquals(1, MODP.modp(-1, 7));
        assertEquals(1, MODP.modp(-10, 13));
    }

    @Test
    void handlesNegativeModulusAccordingToJavaRemainder() {
        assertEquals(1, MODP.modp(0, -7));
        assertEquals(-2, MODP.modp(1, -7));
        assertEquals(-4, MODP.modp(2, -7));
    }

    @Test
    void handlesZeroModulusForZeroExponent() {
        assertEquals(1, MODP.modp(0, 0));
    }

    @Test
    void handlesIntegerOverflowInMultiplication() {
        assertEquals(0, MODP.modp(31, Integer.MAX_VALUE));
    }
}