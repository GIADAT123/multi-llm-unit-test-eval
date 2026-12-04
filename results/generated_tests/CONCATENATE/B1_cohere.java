package humaneval;

import humaneval.correct.CONCATENATE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CONCATENATETest {

    @Test
    public void testConcatenateNormalCase() {
        String[] input = {"Hello", "World"};
        String expected = "HelloWorld";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }

    @Test
    public void testConcatenateBoundaryValues() {
        String[] input = {"a", "b", "c", "d", "e"};
        String expected = "abcde";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }

    @Test
    public void testConcatenateEdgeCase() {
        String[] input = {"123", "456", "789"};
        String expected = "123456789";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }

    @Test
    public void testConcatenateEmptyInput() {
        String[] input = {};
        String expected = "";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }

    @Test
    public void testConcatenateNullInput() {
        String[] input = null;
        String expected = "";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }
}