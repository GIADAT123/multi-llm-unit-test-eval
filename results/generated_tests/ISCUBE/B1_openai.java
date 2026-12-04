package humaneval;

import humaneval.correct.ISCUBE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ISCUBETest {

    @Test
    void returnsTrueForPerfectCubes() {
        assertTrue(ISCUBE.iscube(0));
        assertTrue(ISCUBE.iscube(1));
        assertTrue(ISCUBE.iscube(8));
        assertTrue(ISCUBE.iscube(27));
        assertTrue(ISCUBE.iscube(64));
        assertTrue(ISCUBE.iscube(1_000_000));
    }

    @Test
    void returnsTrueForNegativePerfectCubes() {
        assertTrue(ISCUBE.iscube(-1));
        assertTrue(ISCUBE.iscube(-8));
        assertTrue(ISCUBE.iscube(-27));
        assertTrue(ISCUBE.iscube(-64));
        assertTrue(ISCUBE.iscube(-1_000_000));
    }

    @Test
    void returnsFalseForNonCubes() {
        assertFalse(ISCUBE.iscube(2));
        assertFalse(ISCUBE.iscube(10));
        assertFalse(ISCUBE.iscube(26));
        assertFalse(ISCUBE.iscube(28));
        assertFalse(ISCUBE.iscube(180));
        assertFalse(ISCUBE.iscube(-2));
        assertFalse(ISCUBE.iscube(-10));
        assertFalse(ISCUBE.iscube(-180));
    }

    @Test
    void coversIntegerBoundaryValues() {
        assertFalse(ISCUBE.iscube(Integer.MAX_VALUE));
        assertFalse(ISCUBE.iscube(Integer.MIN_VALUE));
    }

    @Test
    void checksValuesAroundPerfectCubes() {
        assertFalse(ISCUBE.iscube(7));
        assertFalse(ISCUBE.iscube(9));
        assertFalse(ISCUBE.iscube(26));
        assertFalse(ISCUBE.iscube(28));
        assertFalse(ISCUBE.iscube(-7));
        assertFalse(ISCUBE.iscube(-9));
        assertFalse(ISCUBE.iscube(-26));
        assertFalse(ISCUBE.iscube(-28));
    }
}