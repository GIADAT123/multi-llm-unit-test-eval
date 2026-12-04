package humaneval;

import humaneval.correct.WORDS_STRINGS;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class WORDS_STRINGSTest {

    @Test
    void testWordsString() {
        // Normal case with commas and spaces
        String input1 = "Hi, my name is John";
        String[] expected1 = {"Hi", "my", "name", "is", "John"};
        assertArrayEquals(expected1, WORDS_STRINGS.words_strings(input1).toArray());

        // Edge case with multiple consecutive spaces
        String input2 = "One, two,    three, four, five, six";
        String[] expected2 = {"One", "two", "three", "four", "five", "six"};
        assertArrayEquals(expected2, WORDS_STRINGS.words_strings(input2).toArray());

        // Boundary value with an empty string
        String input3 = "";
        String[] expected3 = {};
        assertArrayEquals(expected3, WORDS_STRINGS.words_strings(input3).toArray());

        // Edge case with only commas
        String input4 = ", , ,";
        String[] expected4 = {"", "", "", ""};
        assertArrayEquals(expected4, WORDS_STRINGS.words_strings(input4).toArray());

        // Boundary value with a single word
        String input5 = "Hello";
        String[] expected5 = {"Hello"};
        assertArrayEquals(expected5, WORDS_STRINGS.words_strings(input5).toArray());

        // Null input
        String input6 = null;
        String[] expected6 = {};
        assertArrayEquals(expected6, WORDS_STRINGS.words_strings(input6).toArray());
    }
}