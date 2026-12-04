package humaneval;

import humaneval.correct.CONCATENATE;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CONCATENATETest {

    @Test
    void concatenatesMultipleStringsInOrder() {
        assertEquals("helloworld", CONCATENATE.concatenate(new String[]{"hello", "world"}));
    }

    @Test
    void concatenatesSingleString() {
        assertEquals("single", CONCATENATE.concatenate(new String[]{"single"}));
    }

    @Test
    void emptyArrayProducesEmptyString() {
        assertEquals("", CONCATENATE.concatenate(new String[]{}));
    }

    @Test
    void concatenatesEmptyStrings() {
        assertEquals("", CONCATENATE.concatenate(new String[]{"", "", ""}));
    }

    @Test
    void preservesWhitespaceAndPunctuation() {
        assertEquals(" hello, world! ", CONCATENATE.concatenate(new String[]{" hello", ", ", "world! "}));
    }

    @Test
    void concatenatesStringsContainingNegativeNumbers() {
        assertEquals("-12-3", CONCATENATE.concatenate(new String[]{"-1", "2", "-3"}));
    }

    @Test
    void nullArrayThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> CONCATENATE.concatenate(null));
    }

    @Test
    void nullElementIsAppendedAsLiteralNull() {
        assertEquals("anullb", CONCATENATE.concatenate(new String[]{"a", null, "b"}));
    }
}