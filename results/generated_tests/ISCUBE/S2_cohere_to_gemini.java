package humaneval;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import humaneval.correct.ISCUBE;

public class ISCUBETest {

    @Test
    public void testIsCubePositive() {
        assertTrue(ISCUBE.iscube(1));
        assertTrue(ISCUBE.iscube(64));
        assertTrue(ISCUBE.iscube(0));
        assertTrue(ISCUBE.iscube(27));
        assertTrue(ISCUBE.iscube(1000));
    }

    @Test
    public void testIsCubeNegative() {
        assertTrue(ISCUBE.iscube(-1));
        assertTrue(ISCUBE.iscube(-27));
        assertTrue(ISCUBE.iscube(-64));
    }

    @Test
    public void testIsCubeNonCube() {
        assertFalse(ISCUBE.iscube(2));
        assertFalse(ISCUBE.iscube(180));
        assertFalse(ISCUBE.iscube(100));
        assertFalse(ISCUBE.iscube(5));
    }
}