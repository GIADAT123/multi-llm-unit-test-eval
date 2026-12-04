package humaneval;

import humaneval.correct.ENCODE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ENCODETest {

    @Test
    public void testEncode() {
        assertEquals("TGST", ENCODE.encode("test"));
        assertEquals("tHKS KS C MGSSCGG", ENCODE.encode("This is a message"));
        assertEquals("C", ENCODE.encode("a"));
        assertEquals("Z", ENCODE.encode("y"));
        assertEquals("ZZ", ENCODE.encode("yy"));
        assertEquals("ZZZZ", ENCODE.encode("yyyy"));
        assertEquals("ZZZZZZZZ", ENCODE.encode("yyyyyyyy"));
        assertEquals("", ENCODE.encode(""));
        assertEquals("", ENCODE.encode(null));
    }
}