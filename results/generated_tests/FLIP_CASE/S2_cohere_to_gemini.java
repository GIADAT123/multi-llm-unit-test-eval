package humaneval;

import humaneval.correct.FLIP_CASE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FLIP_CASETest {

    @Test
    public void testFlipCaseNormalCase() {
        assertEquals("HELLO", FLIP_CASE.flip_case("hello"));
        assertEquals("world", FLIP_CASE.flip_case("WORLD"));
        assertEquals("hElLo WoRlD", FLIP_CASE.flip_case("HeLlO wOrLd"));
        assertEquals("12345", FLIP_CASE.flip_case("12345"));
    }

    @Test
    public void testFlipCaseBoundaryValues() {
        assertEquals("A", FLIP_CASE.flip_case("a"));
        assertEquals("z", FLIP_CASE.flip_case("Z"));
        assertEquals("0", FLIP_CASE.flip_case("0"));
        assertEquals("9", FLIP_CASE.flip_case("9"));
    }

    @Test
    public void testFlipCaseEdgeCases() {
        assertEquals("", FLIP_CASE.flip_case(""));
        assertEquals(" ", FLIP_CASE.flip_case(" "));
        assertEquals("!@#$%", FLIP_CASE.flip_case("!@#$%"));
    }

    @Test
    public void testFlipCaseNullInput() {
        assertThrows(NullPointerException.class, () -> {
            FLIP_CASE.flip_case(null);
        });
    }
}