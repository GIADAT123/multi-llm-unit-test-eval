package humaneval;

import humaneval.correct.ANTI_SHUFFLE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ANTI_SHUFFLETest {

    @Test
    public void testExample1() {
        assertEquals("Hi", ANTI_SHUFFLE.anti_shuffle("Hi"));
    }

    @Test
    public void testExample2() {
        assertEquals("ehllo", ANTI_SHUFFLE.anti_shuffle("hello"));
    }

    @Test
    public void testExample3() {
        assertEquals("Hello !!!Wdlor", ANTI_SHUFFLE.anti_shuffle("Hello World!!!"));
    }

    @Test
    public void testSingleCharacter() {
        assertEquals("a", ANTI_SHUFFLE.anti_shuffle("a"));
    }

    @Test
    public void testAlreadyOrderedWord() {
        assertEquals("abcde", ANTI_SHUFFLE.anti_shuffle("abcde"));
    }

    @Test
    public void testReverseOrderedWord() {
        assertEquals("abcde", ANTI_SHUFFLE.anti_shuffle("edcba"));
    }

    @Test
    public void testMultipleWordsPreserveOrderAndSpaces() {
        assertEquals("ehllo dlorW", ANTI_SHUFFLE.anti_shuffle("hello World"));
    }

    @Test
    public void testSpecialCharactersAndPunctuation() {
        assertEquals("!.,?", ANTI_SHUFFLE.anti_shuffle("?.!,"));
    }
}