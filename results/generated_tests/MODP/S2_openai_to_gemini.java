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
        // MODP implementation: for n=0, p=1, loop doesn't run, result remains 1
        assertEquals(1, MODP.modp(0, 1));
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
    void handlesNegativeModulusAccordingToImplementation() {
        // Based on the actual implementation: result = (2 * result) % p
        // For n=0, result=1, 1 % -7 = 1
        assertEquals(1, MODP.modp(0, -7));
        // For n=1, result=2, 2 % -7 = 2
        assertEquals(2, MODP.modp(1, -7));
        // For n=2, result=4, 4 % -7 = 4
        assertEquals(4, MODP.modp(2, -7));
    }

    @Test
    void handlesZeroModulusForZeroExponent() {
        assertEquals(1, MODP.modp(0, 0));
    }

    @Test
    void handlesBehaviorOnLargeExponents() {
        // Based on the actual implementation: result is an int, multiplying by 2 causes overflow
        // For n=31, 2^31 overflows integer range before modulo is applied or results in -1 depending on path
        int result = MODP.modp(31, Integer.MAX_VALUE);
        assertEquals(-1, result);
    }
}