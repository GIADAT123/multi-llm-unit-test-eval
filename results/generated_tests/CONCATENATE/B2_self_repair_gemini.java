package humaneval;

import humaneval.correct.CONCATENATE;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CONCATENATETest {

    @Test
    public void testNormalCase() {
        String[] input = {"Hello", " ", "World", "!"};
        String expected = "Hello World!";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }

    @Test
    public void testEmptyArray() {
        String[] input = {};
        String expected = "";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }

    @Test
    public void testArrayWithSingleElement() {
        String[] input = {"Single"};
        String expected = "Single";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }

    @Test
    public void testArrayWithEmptyStrings() {
        String[] input = {"a", "", "b", "", "c"};
        String expected = "abc";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }

    @Test
    public void testArrayWithNullElements() {
        // Depending on implementation, string concatenation with null uses "null" string representation,
        // or throws NullPointerException if handled differently. Let's verify standard Java '+' behavior.
        String[] input = {"A", null, "B"};
        String expected = "AnullB";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }
}