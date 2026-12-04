package humaneval;

import humaneval.correct.CONCATENATE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    public void testConcatenateSingleElement() {
        String[] input = {"single"};
        String expected = "single";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }

    @Test
    public void testConcatenateWithEmptyStrings() {
        String[] input = {"", "a", "", "b", ""};
        String expected = "ab";
        assertEquals(expected, CONCATENATE.concatenate(input));
    }

    @Test
    public void testConcatenateNullInput() {
        String[] input = null;
        assertThrows(NullPointerException.class, () -> {
            CONCATENATE.concatenate(input);
        });
    }
}