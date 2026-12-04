package humaneval;

import humaneval.correct.IS_BORED;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IS_BOREDTest {

    @Test
    void countsSentencesStartingWithI() {
        assertEquals(1, IS_BORED.is_bored(
                "The sky is blue. The sun is shining. I love this weather"));
        assertEquals(3, IS_BORED.is_bored("I think. I agree! I know?"));
    }

    @Test
    void returnsZeroWhenNoSentenceStartsWithI() {
        assertEquals(0, IS_BORED.is_bored("Hello world"));
        assertEquals(0, IS_BORED.is_bored("It is sunny. We are happy!"));
        assertEquals(0, IS_BORED.is_bored("The word I appears later."));
    }

    @Test
    void recognizesOnlyAnUppercaseIAtTheSentenceStart() {
        assertEquals(0, IS_BORED.is_bored("i am bored. Iam not counted."));
        assertEquals(1, IS_BORED.is_bored(" I am bored."));
        assertEquals(0, IS_BORED.is_bored("I"));
        // Tests specifically targeting boundary conditions of sentence length >= 2
        assertEquals(0, IS_BORED.is_bored("I.")); // length is 1 after trim, boundary mutation killer (< vs <= vs etc.)
        assertEquals(1, IS_BORED.is_bored("I x.")); // length is exactly 3, starts with "I "
    }

    @Test
    void handlesAllSentenceDelimitersAndAdjacentDelimiters() {
        assertEquals(3, IS_BORED.is_bored("I agree. I know? I understand!"));
        assertEquals(2, IS_BORED.is_bored("I agree?!I know..."));
    }

    @Test
    void trimsWhitespaceBeforeCheckingSentenceStart() {
        assertEquals(2, IS_BORED.is_bored("  I agree. \tI know!"));
        assertEquals(0, IS_BORED.is_bored(" . Iam here."));
    }

    @Test
    void handlesEmptyAndWhitespaceOnlyStrings() {
        assertEquals(0, IS_BORED.is_bored(""));
        assertEquals(0, IS_BORED.is_bored("   \t\n  "));
    }

    @Test
    void nullInputThrowsNullPointerException() {
        assertThrows(NullPointerException.class, () -> IS_BORED.is_bored(null));
    }
}