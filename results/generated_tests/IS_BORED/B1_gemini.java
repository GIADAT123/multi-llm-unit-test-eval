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
        // "Inside" starts with "I", but the second character is not a space
        assertEquals(0, IS_BORED.is_bored("Inside the house. I know!"));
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