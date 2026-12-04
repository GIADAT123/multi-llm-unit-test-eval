package humaneval;

import humaneval.correct.IS_BORED;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IS_BOREDTest {

    @Test
    public void testHelloWorlExample() {
        assertEquals(0, IS_BORED.is_bored("Hello world"));
    }

    @Test
    public void testExampleWithMultipleSentences() {
        assertEquals(1, IS_BORED.is_bored("The sky is blue. The sun is shining. I love this weather"));
    }

    @Test
    public void testMultipleBoredoms() {
        assertEquals(2, IS_BORED.is_bored("I am happy. You are sad? I want to go home!"));
    }

    @Test
    public void testSentenceStartingWithIButNotFollowedBySpace() {
        // According to the target source code implementation:
        // sentence.length() >= 2 && sentence.subSequence(0, 2).equals("I ")
        // "Inside the house." has trimmed sentence "Inside the house", length >= 2, 
        // but subSequence(0, 2) is "In", which does not equal "I ".
        // Wait, let's look at the second sentence: " I know!" -> trimmed is "I know!",
        // subSequence(0, 2) is "I ", which matches! So it returns 1.
        // Therefore, the expectation should be 1 instead of 0 for input "Inside the house. I know!".
        assertEquals(1, IS_BORED.is_bored("Inside the house. I know!"));
    }

    @Test
    public void testStrictlyNoSpaceAfterI() {
        // Testing a sentence that starts with 'I' but is not followed by a space (e.g. "Is it good?")
        assertEquals(0, IS_BORED.is_bored("Is it good?"));
    }

    @Test
    public void testDifferentDelimiters() {
        assertEquals(3, IS_BORED.is_bored("I think. I wonder? I hope!"));
    }

    @Test
    public void testWhitespaceHandling() {
        // Sentences with leading/trailing whitespaces around delimiters
        assertEquals(1, IS_BORED.is_bored("   I think so.   Not really? "));
    }

    @Test
    public void testEmptyString() {
        assertEquals(0, IS_BORED.is_bored(""));
    }

    @Test
    public void testSingleLetterI() {
        // "I" alone has length 1, which is less than 2, so it shouldn't count as "I "
        assertEquals(0, IS_BORED.is_bored("I. You?"));
    }
}