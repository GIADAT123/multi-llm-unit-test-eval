package humaneval;

import humaneval.correct.IS_BORED;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IS_BOREDTest {

    @Test
    public void testIsBored() {
        assertEquals(0, IS_BORED.is_bored("Hello world"));
        assertEquals(1, IS_BORED.is_bored("The sky is blue. I love this weather"));
        assertEquals(0, IS_BORED.is_bored("I love this weather, but I'm not bored"));
        assertEquals(2, IS_BORED.is_bored("I'm bored. I really am!"));
        assertEquals(0, IS_BORED.is_bored(""));
        assertEquals(0, IS_BORED.is_bored(null));
        assertEquals(1, IS_BORED.is_bored("I'm so bored!"));
        assertEquals(0, IS_BORED.is_bored("I'm not bored"));
        assertEquals(1, IS_BORED.is_bored("I'm bored."));
        assertEquals(0, IS_BORED.is_bored("I'm not bored!"));
    }
}