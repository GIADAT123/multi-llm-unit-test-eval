package humaneval;

import humaneval.correct.ALL_PREFIXES;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ALL_PREFIXESTest {

    @Test
    public void testNormalString() {
        List<String> expected = List.of("a", "ab", "abc");
        List<String> actual = ALL_PREFIXES.all_prefixes("abc");
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleCharacterString() {
        List<String> expected = List.of("x");
        List<String> actual = ALL_PREFIXES.all_prefixes("x");
        assertEquals(expected, actual);
    }

    @Test
    public void testEmptyString() {
        List<String> expected = List.of();
        List<String> actual = ALL_PREFIXES.all_prefixes("");
        assertEquals(expected, actual);
    }

    @Test
    public void testLongerStringWithSpaces() {
        List<String> expected = List.of("H", "He", "Hel", "Hell", "Hello", "Hello ", "Hello W", "Hello Wo", "Hello Wor", "Hello Worl", "Hello World");
        List<String> actual = ALL_PREFIXES.all_prefixes("Hello World");
        assertEquals(expected, actual);
    }
}