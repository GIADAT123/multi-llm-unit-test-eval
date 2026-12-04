package humaneval;

import humaneval.correct.IS_BORED;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IS_BOREDTest {

    @Test
    public void testIsBored() {
        // Example from comments
        assertEquals(0, IS_BORED.is_bored("Hello world"));
        assertEquals(1, IS_BORED.is_bored("The sky is blue. The sun is shining. I love this weather"));

        // Additional testing cases aligned strictly with the implementation logic:
        // The implementation splits by '.', '?', '!', trims each sentence,
        // and checks if length >= 2 and sentence.subSequence(0, 2).equals("I ")
        
        // "I love this weather, but I'm not bored" -> no delimiter, 1 sentence.
        // Trims to "I love this weather, but I'm not bored".
        // Starts with "I ", so the correct implementation actually counts this as 1 boredom!
        // Let's verify: length is >= 2, and starts with "I ".
        assertEquals(1, IS_BORED.is_bored("I love this weather, but I'm not bored"));

        // "I'm bored. I really am!" -> 
        // 1st sentence: "I'm bored" -> trimmed: "I'm". length 3, starts with "I " -> YES (1)
        // 2nd sentence: " I really am" -> trimmed: "I really am". length 11, starts with "I " -> YES (1)
        // Total = 2
        assertEquals(2, IS_BORED.is_bored("I'm bored. I really am!"));

        // Empty string
        assertEquals(0, IS_BORED.is_bored(""));

        // Single word starting with I but no space after ("I") -> length < 2 or doesn't start with "I "
        assertEquals(0, IS_BORED.is_bored("I"));

        // Sentence starting with "I "
        assertEquals(1, IS_BORED.is_bored("I am"));

        // Multiple delimiters and spaces
        assertEquals(2, IS_BORED.is_bored("I love Java. Why? I code! Hello."));
    }
}